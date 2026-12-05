package cm.enspd.phishguard.runtime;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalInt;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Âge d'un domaine via RDAP (successeur de WHOIS), avec cache.
 * Un fichier local peut fixer des âges (tests, démo hors ligne).
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public class ServiceAgeDomaine {

    private static final Pattern ENREGISTREMENT = Pattern.compile(
            "\"eventAction\"\\s*:\\s*\"registration\"\\s*,\\s*\"eventDate\"\\s*:\\s*\"([^\"]+)\"");

    private final Map<String, OptionalInt> cache = new ConcurrentHashMap<>();
    private final boolean rdapActif;
    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(2)).build();

    public ServiceAgeDomaine() {
        this(false);
    }

    public ServiceAgeDomaine(boolean rdapActif) {
        this.rdapActif = rdapActif;
    }

    /** Charge un fichier « domaine jours » (une entrée par ligne, # pour les commentaires). */
    public ServiceAgeDomaine chargerAgesConnus(Path fichier) throws IOException {
        if (!Files.exists(fichier)) return this;
        for (String ligne : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
            String l = ligne.trim();
            if (l.isEmpty() || l.startsWith("#")) continue;
            String[] p = l.split("\\s+");
            if (p.length == 2) {
                cache.put(p[0].toLowerCase(Locale.ROOT), OptionalInt.of(Integer.parseInt(p[1])));
            }
        }
        return this;
    }

    public OptionalInt ageEnJours(String domaine) {
        return cache.computeIfAbsent(domaine.toLowerCase(Locale.ROOT), this::interrogerRdap);
    }

    private OptionalInt interrogerRdap(String domaine) {
        if (!rdapActif) return OptionalInt.empty();
        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://rdap.org/domain/" + domaine))
                    .timeout(Duration.ofSeconds(3)).GET().build();
            HttpResponse<String> rep = http.send(req, HttpResponse.BodyHandlers.ofString());
            if (rep.statusCode() != 200) return OptionalInt.empty();
            Matcher m = ENREGISTREMENT.matcher(rep.body());
            if (!m.find()) return OptionalInt.empty();
            long jours = ChronoUnit.DAYS.between(OffsetDateTime.parse(m.group(1)), OffsetDateTime.now());
            return OptionalInt.of((int) jours);
        } catch (IOException | RuntimeException e) {
            return OptionalInt.empty();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return OptionalInt.empty();
        }
    }
}
