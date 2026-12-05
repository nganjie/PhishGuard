package cm.enspd.phishguard.app;

import cm.enspd.phishguard.runtime.ExtracteurUrls;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ResultatAnalyse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;

/**
 * API temps réel de la plateforme (JDK seul, aucune dépendance) :
 *   GET  /api/analyse?url=...   -> verdict JSON (appelé par l'extension avant d'ouvrir une page)
 *   POST /api/message           -> corps = texte d'un SMS/WhatsApp/mail ; analyse tous ses liens
 *   GET  /api/flux              -> Server-Sent Events : chaque analyse est poussée au tableau de bord
 *   GET  /                      -> page de vérification + alertes en direct (web/index.html)
 * CODE ÉCRIT À LA MAIN.
 */
public final class ServeurAnalyse {

    private static final List<OutputStream> abonnes = new CopyOnWriteArrayList<>();

    public static void main(String[] args) throws Exception {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        boolean rdap = Boolean.parseBoolean(System.getProperty("phishguard.rdap", "false"));
        MoteurDetection moteur = Plateforme.demarrer(Path.of("listes"), rdap);

        HttpServer serveur = HttpServer.create(new InetSocketAddress(port), 0);
        serveur.setExecutor(Executors.newCachedThreadPool());

        serveur.createContext("/api/analyse", ex -> {
            if (preflight(ex)) return;
            String url = parametre(ex.getRequestURI().getRawQuery(), "url");
            if (url == null || url.isBlank()) {
                repondre(ex, 400, "{\"erreur\":\"parametre url manquant\"}");
                return;
            }
            try {
                ResultatAnalyse r = moteur.analyser(url);
                diffuser(r.toJson());
                repondre(ex, 200, r.toJson());
            } catch (IllegalArgumentException e) {
                repondre(ex, 400, "{\"erreur\":\"URL invalide\"}");
            }
        });

        serveur.createContext("/api/message", ex -> {
            if (preflight(ex)) return;
            String texte;
            try (InputStream in = ex.getRequestBody()) {
                texte = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
            StringBuilder sb = new StringBuilder("{\"liens\":[");
            boolean premier = true;
            for (String lien : ExtracteurUrls.extraire(texte)) {
                try {
                    ResultatAnalyse r = moteur.analyser(lien);
                    diffuser(r.toJson());
                    if (!premier) sb.append(',');
                    sb.append(r.toJson());
                    premier = false;
                } catch (IllegalArgumentException ignore) {
                    // lien mal formé : ignoré
                }
            }
            repondre(ex, 200, sb.append("]}").toString());
        });

        serveur.createContext("/api/flux", ex -> {
            ex.getResponseHeaders().add("Content-Type", "text/event-stream; charset=utf-8");
            ex.getResponseHeaders().add("Cache-Control", "no-cache");
            ex.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            ex.sendResponseHeaders(200, 0);
            OutputStream os = ex.getResponseBody();
            os.write(": connecte\n\n".getBytes(StandardCharsets.UTF_8));
            os.flush();
            abonnes.add(os); // la connexion reste ouverte
        });

        serveur.createContext("/", ex -> {
            Path page = Path.of("web", "index.html");
            if (!Files.exists(page)) {
                repondre(ex, 404, "{\"erreur\":\"web/index.html absent\"}");
                return;
            }
            byte[] contenu = Files.readAllBytes(page);
            ex.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
            ex.sendResponseHeaders(200, contenu.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(contenu);
            }
        });

        serveur.start();
        System.out.printf("PhishGuard - politique %s (%d règles) sur http://localhost:%d%n",
                moteur.politique(), moteur.regles().size(), port);
    }

    private static void diffuser(String json) {
        byte[] evt = ("data: " + json + "\n\n").getBytes(StandardCharsets.UTF_8);
        for (OutputStream os : abonnes) {
            try {
                os.write(evt);
                os.flush();
            } catch (IOException e) {
                abonnes.remove(os); // client déconnecté
            }
        }
    }

    private static boolean preflight(HttpExchange ex) throws IOException {
        ex.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        ex.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        ex.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
        if ("OPTIONS".equalsIgnoreCase(ex.getRequestMethod())) {
            ex.sendResponseHeaders(204, -1);
            ex.close();
            return true;
        }
        return false;
    }

    private static String parametre(String requete, String nom) {
        if (requete == null) return null;
        for (String paire : requete.split("&")) {
            int i = paire.indexOf('=');
            if (i > 0 && paire.substring(0, i).equals(nom)) {
                return URLDecoder.decode(paire.substring(i + 1), StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private static void repondre(HttpExchange ex, int code, String json) throws IOException {
        byte[] b = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(code, b.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(b);
        }
    }
}
