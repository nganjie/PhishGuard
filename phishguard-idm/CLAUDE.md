# PhishGuard — consignes pour Claude Code

## Contexte
Mini-projet du cours **Ingénierie des Modèles** (ENSPD, Génie Logiciel niveau 5).
Thème imposé : « cybersécurité en temps réel ». Étudiant : NGANJIE NZATSI Thede Reinel, **seul** sur le projet.
**Rendu : 11/12/2026.** Langue de travail : **français** (documents, noms métier, messages, commentaires).

PhishGuard est une plateforme de détection des **URL de phishing en temps réel**, pilotée par les modèles :
l'analyste décrit les règles dans un DSL, la chaîne IDM génère le moteur, la plateforme rend un verdict
SÛR / SUSPECT / DANGEREUX avec sa raison.

Documents de référence dans `docs/` :
- `Cahier_des_charges_PhishGuard.docx` : **source de vérité** (exigences F-01 à F-20, API, données, UML, planning).
- `Rapport_MiniProjet_IDM_PhishGuard.docx` : rapport technique de la chaîne IDM.
- `Demarche_Processus_PhishGuard.docx` : démarche et choix.

## Exigence du cours (section 7.4, à ne jamais casser)
Chaîne complète, **le même modèle traverse toutes les étapes sans être réécrit** :
1. Métamodèle Ecore + contraintes OCL — `cm.enspd.phishguard.model/model/phishguard.ecore` (11 contraintes)
2. DSL Xtext qui **importe** ce métamodèle — `cm.enspd.phishguard.dsl/.../PhishGuardDsl.xtext`
3. Transformation ATL PIM → PSM — `cm.enspd.phishguard.transfo/transformations/Politique2Moteur.atl` (cible : `metamodels/moteur.ecore`)
4. Générateur Acceleo 3 — `cm.enspd.phishguard.gen/.../generate.mtl` (code Java **compilable**, zones protégées)
Barème : Ecore+OCL 4, Xtext 4, ATL 4, Acceleo 4, cohérence de la chaîne 2, rapport 2.

## État actuel
- Fait : métamodèles, OCL, grammaire Xtext, exemple `exemples/politique-cameroun.phg`, ATL, template Acceleo Java,
  moteur Java (`phishguard-engine/src` = code manuel, `src-gen` = code généré attendu), API HTTP JDK (`ServeurAnalyse`),
  page web `web/index.html`. `./build.sh` compile, `Demo` et `ServeurAnalyse` fonctionnent.
- La chaîne complète a été exécutée dans Eclipse par l'étudiant (projets Xtext, code EMF et `Generate.java` dans Git) ;
  procédure et dépannage : `docs/GUIDE_ECLIPSE.md`. Le gabarit JSON reste à exécuter une première fois dans Eclipse.

## Décisions prises (ne pas remettre en cause sans demander)
- Périmètre : **URL uniquement**. Un message collé (SMS, WhatsApp) est accepté : on en extrait les liens.
  Exclus : lecture auto des SMS, appli mobile, IA, arnaques sans lien.
- Acteurs : **Utilisateur final** (sans compte), **Analyste sécurité** (rédige et soumet des règles DSL, n'exécute rien),
  **Développeur intégrateur** (relit, valide/refuse avec motif, exécute la chaîne dans Eclipse, déploie).
  Systèmes externes : listes noires (PhishTank, OpenPhish, URLhaus), RDAP.
- Cycle d'une proposition : BROUILLON → SOUMISE → EN_REVUE → VALIDEE → DEPLOYEE → RETIREE ; EN_REVUE → REFUSEE (motif obligatoire).
- La chaîne IDM reste **dans Eclipse** (pas dans le serveur). Acceleo aura **deux gabarits** : Java (compilé) et
  **JSON** (politique rechargée **à chaud**, sans redémarrage, remplacement atomique des règles).
- Décision du moteur : score = somme des règles déclenchées (max 100) ; SUSPECT ≥ 40, DANGEREUX ≥ 70 ;
  BLOQUER seulement si verdict DANGEREUX **et** une règle demande le blocage.
- Stack cible : **Java 21 + Spring Boot 3**, **PostgreSQL 16**, Spring Security + JWT, SSE pour les alertes,
  page web simple + éditeur **Monaco**, Docker Compose + Nginx. Pas d'Angular, pas de .NET (perspective seulement).

## Priorités (MoSCoW, en français dans tous les documents)
- **Indispensable** (pour le 11/12) : F-01 à F-12 — analyse URL/message, raisons, alertes SSE, authentification,
  éditeur et soumission de propositions, circuit de validation, génération Java + JSON, dépôt et activation d'une
  version **à chaud**, retour à une version antérieure, suivi du statut.
- **Souhaitable** : historique filtré, listes noires + RDAP, vérification de syntaxe dans l'éditeur, mode test, notifications.
- **Facultatif** : extension navigateur (Manifest V3), signalement par l'utilisateur.

## Prochaines tâches (ordre conseillé)
1. FAIT : gabarit Acceleo `politiqueJson.mtl` (`genPolitiqueJson`, appelé par `generate.mtl`) → `src-gen/politiques/*.json` ;
   `runtime/ChargeurPolitique` (+ `LecteurJson`, `PolitiqueInvalideException`) ; test `app/TestParite` sur
   `jeux/urls-reference.txt` ; `-Dphishguard.politique=<json>` fait tourner la plateforme sur le JSON.
2. Créer le backend Spring Boot (Maven) qui embarque le moteur actuel comme bibliothèque :
   endpoints `/api/v1/...` décrits en section 3.7 du cahier des charges ; JPA + PostgreSQL (modèle en Annexe D).
3. Rechargement à chaud : `AtomicReference<MoteurDetection>`, versions stockées (table VERSION_POLITIQUE), activation/retour arrière.
4. Propositions de règles + circuit de validation + éditeur Monaco (coloration du DSL).
5. Docker Compose (backend + PostgreSQL), tests (JUnit 5, Testcontainers), jeu d'URL de référence.

## Conventions
- Vocabulaire métier **en français** (cohérent avec le DSL et les métamodèles) ; conventions Java standard.
- Ne jamais modifier `src-gen/` à la main, sauf dans les zones `// Start of user code … // End of user code`.
- Ne pas casser la compilation de `phishguard-engine` ni la conformité des modèles aux `.ecore`.
- Tests d'URL : utiliser des domaines fictifs ou des listes publiques, jamais de copie de vraie page.
- Commits : Conventional Commits (`feat(dsl): …`) ; branches `main`, `develop`, `feature/*`.
