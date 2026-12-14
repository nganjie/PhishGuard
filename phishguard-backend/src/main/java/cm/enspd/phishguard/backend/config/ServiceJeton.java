package cm.enspd.phishguard.backend.config;

import cm.enspd.phishguard.backend.utilisateur.Utilisateur;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;

/** Émet et vérifie les jetons JWT (HMAC-SHA256, sans état côté serveur). */
@Component
public class ServiceJeton {

    public static final String EMETTEUR = "phishguard";
    public static final String CLAIM_ROLE = "role";

    private static final Logger LOG = LoggerFactory.getLogger(ServiceJeton.class);

    private final SecretKey cle;
    private final Duration duree;
    private final JwtEncoder encodeur;
    private final JwtDecoder decodeur;

    public ServiceJeton(ProprietesPhishGuard proprietes) {
        this.cle = construireCle(proprietes.jwt().secret());
        this.duree = proprietes.jwt().duree();
        this.encodeur = new NimbusJwtEncoder(new ImmutableSecret<>(cle));
        this.decodeur = NimbusJwtDecoder.withSecretKey(cle).macAlgorithm(MacAlgorithm.HS256).build();
    }

    public record Jeton(String valeur, Instant expireLe) { }

    public Jeton emettre(Utilisateur u) {
        Instant maintenant = Instant.now();
        Instant expiration = maintenant.plus(duree);
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(EMETTEUR)
                .subject(u.getId().toString())
                .issuedAt(maintenant)
                .expiresAt(expiration)
                .claim("email", u.getEmail())
                .claim("nom", u.getNom())
                .claim(CLAIM_ROLE, u.getRole().name())
                .build();
        JwsHeader entete = JwsHeader.with(MacAlgorithm.HS256).build();
        String valeur = encodeur.encode(JwtEncoderParameters.from(entete, claims)).getTokenValue();
        return new Jeton(valeur, expiration);
    }

    public JwtDecoder decodeur() {
        return decodeur;
    }

    private static SecretKey construireCle(String secret) {
        byte[] octets;
        if (secret == null || secret.isBlank()) {
            octets = new byte[32];
            new SecureRandom().nextBytes(octets);
            LOG.warn("PHISHGUARD_JWT_SECRET absent : clé aléatoire générée, les jetons seront invalides après redémarrage.");
        } else {
            octets = secret.getBytes(StandardCharsets.UTF_8);
            if (octets.length < 32) {
                throw new IllegalStateException("PHISHGUARD_JWT_SECRET doit contenir au moins 32 caractères.");
            }
        }
        return new SecretKeySpec(octets, "HmacSHA256");
    }
}
