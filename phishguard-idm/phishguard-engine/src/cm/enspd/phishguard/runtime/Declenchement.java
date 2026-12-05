package cm.enspd.phishguard.runtime;

import java.util.List;

/** Une règle qui s'est déclenchée sur une URL, avec les raisons lisibles. */
public record Declenchement(String regle, String description, int score,
                            Niveau niveau, ActionRegle action, List<String> raisons) { }
