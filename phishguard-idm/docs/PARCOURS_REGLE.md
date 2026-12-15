# Parcours d'une règle : de la proposition de l'analyste à la mise en service

Ce document suit **une seule règle**, de bout en bout, à travers les deux mondes de PhishGuard :

- la **plateforme web** (Docker, `http://localhost:8080`) : proposition, revue, test, activation ;
- l'**atelier IDM** (Eclipse) : validation OCL, transformation ATL, génération Acceleo.

À la fin, la nouvelle règle analyse les liens en production, sans redémarrage du serveur et sans une ligne de
Java écrite à la main.

```
 ANALYSTE (web)            DÉVELOPPEUR (web)          DÉVELOPPEUR (Eclipse)              DÉVELOPPEUR (web)
 ──────────────            ─────────────────          ─────────────────────              ─────────────────
 1 rédiger  ──►  SOUMISE ─► 2 prendre en revue        4 coller dans le .phg              6 déposer v2
   + vérifier               3 valider ou refuser ──►    Phg2Xmi (syntaxe + OCL)          7 TESTER v2 (F-16)
                              │                         ATL (PIM → PSM)                  8 activer v2 (à chaud)
                              └─ refus motivé           Acceleo (Java + JSON)            9 marquer DÉPLOYÉE
                                 ──► analyste           5 TestParite (Java == JSON)     10 vérifier en direct
                                                                                        11 l'analyste est notifié
```

Statuts de la proposition : `BROUILLON → SOUMISE → EN_REVUE → VALIDEE → DEPLOYEE → RETIREE`,
et `EN_REVUE → REFUSEE` (motif obligatoire).

---

## Préparation

| Élément | Valeur |
|---|---|
| Plateforme | `docker compose up -d --build` à la racine du dépôt, puis `http://localhost:8080` |
| Comptes | ceux du fichier `.env` : `PHISHGUARD_ANALYSTE_EMAIL` et `PHISHGUARD_DEV_EMAIL` |
| Navigateurs | une fenêtre normale pour le développeur, une fenêtre de **navigation privée** pour l'analyste (deux sessions en même temps) |
| Eclipse | workspace de l'atelier, étapes 1 à 8 du [GUIDE_ECLIPSE.md](GUIDE_ECLIPSE.md) déjà réussies une fois |
| Point de départ | page **Politique** : version 1 active, 8 règles, bouton *Tester* → **Conforme** |

La règle suivie dans ce document :

```
regle PaiementUrgent {
    description "Faux paiement urgent sur un domaine jetable"
    si toutes {
        url_contient MotsSensibles
        extension_parmi [".xyz", ".top"]
        sans_https
    }
    alors score 40 niveau elevee action alerter
}
```

Elle signale un lien non chiffré, sur une extension jetable, qui contient un mot sensible
(`login`, `verify`, `pin`…). Exemple visé : `http://paiement-rapide.xyz/login`.

---

## Étape 1 — L'analyste rédige et soumet la règle (F-06, F-07, F-15)

*Fenêtre privée, compte analyste → menu **Mes propositions**.*

1. Cliquer sur **Nouvelle proposition**. L'éditeur Monaco contient un modèle de règle.
2. Titre : `Faux paiement urgent`. Remplacer le texte par la règle ci-dessus.
   - **Ctrl+Espace** propose les mots-clés, des modèles de conditions et les marques ou listes de la politique
     active (`MTN`, `Orange`, `Afriland`, `MotsSensibles`…).
   - Une proposition contient seulement des `regle` ; elle peut aussi déclarer ses propres `marque` et `mots`,
     placés **avant** les règles. Pas d'en-tête `politique`.
3. **Vérification en direct.** Le texte est vérifié par le serveur pendant la frappe : syntaxe du DSL et
   11 contraintes OCL.
   - Pour le montrer, remplacer `elevee` par `haute` : le mot est souligné en rouge et la liste affiche
     *« Ligne 9, colonne 27 : Valeur incorrecte pour le niveau… »*. Un clic sur l'erreur place le curseur dessus.
   - Autres essais : `score 150` (contrainte `scoreValide`), `action bloquer` avec `niveau moyenne`
     (`blocageReserveAuxMenacesGraves`), `distance 5` (`distanceRaisonnable`).
   - Remettre `elevee` : la liste affiche *« Syntaxe correcte — règle(s) : PaiementUrgent »*.
4. **Enregistrer le brouillon** (facultatif : un brouillon peut contenir des erreurs, il reste modifiable).
5. **Soumettre au développeur.** Une soumission avec erreur est refusée (message rouge, la proposition reste
   en brouillon).

**Contrôle** : statut **Soumise**. La proposition n'est plus modifiable par l'analyste.

---

## Étape 2 — Le développeur la prend en revue (F-07, F-08)

*Fenêtre normale, compte développeur → menu **Revue**, filtre « À prendre en revue ».*

1. Cliquer sur `Faux paiement urgent`. Le texte s'affiche en lecture seule, **vérifié à nouveau contre la
   politique active** (ligne verte, ou les erreurs si la politique a changé entre-temps).
2. **Prendre en revue** → statut **En revue** ; le développeur devient le relecteur.

## Étape 3 — Décision : valider ou refuser

- **Refuser…** : un motif est obligatoire (refus sans motif rejeté). Exemple : *« Trop de faux positifs sur les
  sites .top légitimes »*. Statut **Refusée** ; le parcours s'arrête là. L'analyste voit le motif dans *Mes
  propositions* et le bandeau de notification à sa connexion suivante. Pour corriger, il crée une **nouvelle**
  proposition (une proposition refusée n'est plus modifiable).
- **Valider** → statut **Validée**. Règle de sécurité : l'auteur d'une proposition ne peut pas la valider
  lui-même.

Pour la suite, **valider**.

---

## Étape 4 — Intégrer la règle à la politique (Eclipse)

C'est ici que la règle entre dans la chaîne IDM. La plateforme ne génère pas de code : c'est le rôle de
l'atelier.

1. Dans la page **Revue**, cliquer sur **Copier le DSL**.
2. Dans Eclipse, ouvrir `phishguard-idm/exemples/politique-cameroun.phg` et coller la règle **avant la
   dernière accolade** `}` du fichier (à l'intérieur du bloc `politique ProtectionCameroun { … }`).
   Si la proposition déclare des `marque` ou des `mots`, les placer avec les autres déclarations, **avant la
   première règle**. Enregistrer (UTF-8).
3. **Phg2Xmi** (▾ → *Phg2Xmi*, guide étape 6) : le texte devient un modèle conforme au métamodèle PIM.
   Attendu dans la console : `Modèle valide (syntaxe + OCL), écrit : …/models/politique-cameroun.xmi`.
   Une contrainte OCL violée arrête la chaîne ici, sans écrire de fichier.
4. **Politique2Moteur** (▾ → *Politique2Moteur*, guide étape 7) : transformation ATL PIM → PSM.
   *F5* : `models/moteur.xmi` est mis à jour (il compte maintenant 9 classes de règles).
5. **Acceleo** (▾ → configuration Acceleo, guide étape 8) : un seul lancement produit les deux sorties.
   *F5* sur `phishguard-engine`, puis constater :
   - Java : `src-gen/cm/enspd/phishguard/generated/PaiementUrgentRegle.java` (nouvelle classe) et
     `ProtectionCamerounMoteur.java` qui l'enregistre (9 règles) ;
   - JSON : `src-gen/politiques/ProtectionCameroun.json` contient `"identifiant": "PaiementUrgent"`.

## Étape 5 — Test de parité Java / JSON (Eclipse)

`TestParite.java` → *Run As > Java Application* (guide 8.4). Attendu :

```
20 URL comparées, 9 règles sur 9 déclenchées au moins une fois.
PARITÉ OK : verdicts Java == verdicts JSON.
```

La ligne de `http://paiement-rapide.xyz/login` montre maintenant un score plus élevé : `PaiementUrgent`
s'y ajoute. Si une ligne affiche `KO`, les deux générations divergent : ne pas déposer le JSON.

---

## Étape 6 — Déposer la nouvelle version (F-10)

*Compte développeur → menu **Politique**, carte « Déposer une version ».*

| Champ | Fichier |
|---|---|
| Politique JSON | `phishguard-idm\phishguard-engine\src-gen\politiques\ProtectionCameroun.json` |
| Texte DSL | `phishguard-idm\exemples\politique-cameroun.phg` |

**Déposer** : le serveur charge et valide entièrement le JSON (un JSON invalide est refusé, et le moteur en
service n'est jamais touché). La version 2 apparaît dans le tableau des versions, **inactive** (9 règles).

## Étape 7 — Tester la version avant de l'activer (F-16)

Bouton **Tester** sur la ligne de la **version 2**. La version est évaluée sur le jeu d'URL de référence
(`phishguard-engine/jeux/urls-reference.txt`, 20 URL étiquetées `PHISHING` ou `LEGITIME`) **sans changer le
moteur en service**.

Lire le rapport :

| Indicateur | Attendu pour activer |
|---|---|
| Badge | **Conforme** : aucun faux négatif et aucun site légitime bloqué (critère du cahier des charges) |
| Taux de détection | 100 % (8 / 8 URL de phishing au moins SUSPECT) |
| Faux négatifs | 0 |
| Légitimes bloquées | 0 |
| Faux positifs | signalés, sans rendre la version non conforme (aujourd'hui : `orange-recettes-cuisine.com`) |

Pour comparer, cliquer aussi sur *Tester* pour la version 1 : la nouvelle règle ne doit dégrader aucun
indicateur.

Pour essayer la règle sur des URL précises, ouvrir *« Tester sur un jeu d'URL personnalisé »* :

```
PHISHING http://paiement-rapide.xyz/login
PHISHING http://bonus-momo.top/verify
LEGITIME https://boutique.xyz/catalogue
```

**Si la version est non conforme** : ne pas l'activer. Corriger la règle (retour à l'étape 4), déposer une
version 3, la tester à nouveau.

## Étape 8 — Activer la version : mise en service à chaud (F-10)

Bouton **Activer** sur la version 2. Le moteur est remplacé **sans redémarrage** : les analyses en cours se
terminent sur l'ancien moteur, les suivantes utilisent le nouveau.

**Contrôle** : la carte du haut affiche `ProtectionCameroun — version 2`, 9 règles dont `PaiementUrgent` ;
le texte DSL de la version en service contient la règle. La version active est enregistrée en base : elle
reste en service après un redémarrage du conteneur.

## Étape 9 — Clore la proposition

*Menu **Revue**, filtre « Validées (à déployer) » → la proposition → **Marquer déployée…**, choisir
**v2**.*

Le serveur vérifie que la version choisie **contient bien** les règles de la proposition (sinon : refus avec
la liste des règles manquantes). Statut **Déployée**, la proposition est rattachée à la version 2.

## Étape 10 — Vérifier en production (F-01, F-03, F-04)

1. Développeur : ouvrir le **Tableau de bord** (indicateur « en direct » vert, *Politique en service : v2*).
2. Dans un autre onglet, page **Vérifier** (sans compte) : analyser `http://paiement-rapide.xyz/login`.
   - Le résultat liste `PaiementUrgent` parmi les règles déclenchées, avec sa raison en français ;
   - l'alerte apparaît dans le tableau de bord en moins de 2 secondes, sans recharger la page ;
   - l'analyse entre dans l'historique, filtrable par verdict et par date.

## Étape 11 — L'analyste est informé (F-12, F-17)

Fenêtre privée : se déconnecter puis se reconnecter avec le compte analyste. Un bandeau annonce
*« Du nouveau sur vos propositions : « Faux paiement urgent » déployée »*. Dans **Mes propositions**, le
statut est **Déployée**, avec les dates de soumission et de décision.

**La règle est opérationnelle.**

---

## En cas de problème après la mise en service : retour arrière (F-11)

1. **Politique** → **Revenir à cette version** sur la version 1 : retour effectif en quelques secondes,
   toujours sans redémarrage.
2. **Revue** → la proposition (filtre « Déployées ») → **Retirer** : statut **Retirée**.

Toutes les actions (dépôt, activation, retour arrière, décisions sur les propositions, ajouts en liste noire)
sont tracées dans le journal d'audit (table `journal_audit`).

## Conserver ou annuler le travail dans le dépôt

- **Garder la règle** : committer sur `develop` le `.phg`, le XMI et `src-gen` régénérés (guide étape 11).
  La politique livrée dans l'image Docker contiendra alors aussi la règle.
- **Simple démonstration** : restaurer l'état du dépôt (guide étape 10.1 : `git restore …` puis supprimer
  `PaiementUrgentRegle.java`). La version 2 reste en base : réactiver la version 1 dans la page Politique
  si besoin.

---

## Récapitulatif : qui fait quoi, et quelle exigence est démontrée

| # | Qui | Où | Action | Exigence |
|---|---|---|---|---|
| 1 | Analyste | Web — Mes propositions | Rédiger, vérifier en direct, soumettre | F-06, F-07, F-15 |
| 2 | Développeur | Web — Revue | Prendre en revue | F-07 |
| 3 | Développeur | Web — Revue | Valider, ou refuser avec motif | F-08 |
| 4 | Développeur | Eclipse | `.phg` → Phg2Xmi (OCL) → ATL → Acceleo (Java + JSON) | F-09 |
| 5 | Développeur | Eclipse | TestParite : Java == JSON | non-régression |
| 6 | Développeur | Web — Politique | Déposer la version (JSON + DSL) | F-10 |
| 7 | Développeur | Web — Politique | Tester : faux positifs, faux négatifs, conformité | F-16 |
| 8 | Développeur | Web — Politique | Activer à chaud | F-10 |
| 9 | Développeur | Web — Revue | Marquer déployée (version vérifiée) | F-08 |
| 10 | Tous | Web — Vérifier, Tableau de bord | Analyse, raisons, alerte en direct, historique | F-01, F-03, F-04, F-13 |
| 11 | Analyste | Web | Statut, motif, notification | F-12, F-17 |
| — | Développeur | Web — Politique, Revue | Retour arrière, retrait | F-11 |
