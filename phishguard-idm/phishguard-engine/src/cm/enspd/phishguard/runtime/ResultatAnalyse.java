package cm.enspd.phishguard.runtime;

import java.util.List;

/**
 * Résultat renvoyé à l'extension, à la page de vérification et au tableau de bord.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public record ResultatAnalyse(String url, String hote, int score, Verdict verdict,
                              String decision, List<Declenchement> declenchements,
                              double dureeMs) {

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append('{')
          .append("\"url\":").append(q(url)).append(',')
          .append("\"hote\":").append(q(hote)).append(',')
          .append("\"score\":").append(score).append(',')
          .append("\"verdict\":").append(q(verdict.name())).append(',')
          .append("\"decision\":").append(q(decision)).append(',')
          .append("\"dureeMs\":").append(String.format(java.util.Locale.ROOT, "%.2f", dureeMs)).append(',')
          .append("\"regles\":[");
        for (int i = 0; i < declenchements.size(); i++) {
            Declenchement d = declenchements.get(i);
            if (i > 0) sb.append(',');
            sb.append('{')
              .append("\"regle\":").append(q(d.regle())).append(',')
              .append("\"description\":").append(q(d.description())).append(',')
              .append("\"score\":").append(d.score()).append(',')
              .append("\"niveau\":").append(q(d.niveau().name())).append(',')
              .append("\"action\":").append(q(d.action().name())).append(',')
              .append("\"raisons\":[");
            for (int j = 0; j < d.raisons().size(); j++) {
                if (j > 0) sb.append(',');
                sb.append(q(d.raisons().get(j)));
            }
            sb.append("]}");
        }
        return sb.append("]}").toString();
    }

    static String q(String s) {
        if (s == null) return "null";
        StringBuilder sb = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
                }
            }
        }
        return sb.append('"').toString();
    }
}
