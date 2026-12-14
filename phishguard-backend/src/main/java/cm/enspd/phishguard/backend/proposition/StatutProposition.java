package cm.enspd.phishguard.backend.proposition;

import java.util.Map;
import java.util.Set;

/**
 * Cycle de vie d'une proposition de règle (cahier des charges, annexe G) :
 * BROUILLON → SOUMISE → EN_REVUE → VALIDEE → DEPLOYEE → RETIREE ; EN_REVUE → REFUSEE (motif obligatoire).
 * BROUILLON → SOUMISE est fait par l'analyste auteur, les autres transitions par un développeur.
 */
public enum StatutProposition {
    BROUILLON, SOUMISE, EN_REVUE, VALIDEE, DEPLOYEE, RETIREE, REFUSEE;

    private static final Map<StatutProposition, Set<StatutProposition>> PAR_DEVELOPPEUR = Map.of(
            SOUMISE, Set.of(EN_REVUE),
            EN_REVUE, Set.of(VALIDEE, REFUSEE),
            VALIDEE, Set.of(DEPLOYEE),
            DEPLOYEE, Set.of(RETIREE));

    public boolean peutPasserParDeveloppeurA(StatutProposition cible) {
        return PAR_DEVELOPPEUR.getOrDefault(this, Set.of()).contains(cible);
    }
}
