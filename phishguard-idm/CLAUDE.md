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
  procédure et dépannage : `docs/GUIDE_ECLIPSE.md`. Le gabarit JSON a été exécuté dans Eclipse (parité Java/JSON OK).
- Build Maven à la racine (`pom.xml` agrégateur) : `phishguard-idm/phishguard-engine` (+ tests JUnit) et `phishguard-backend`.
- Backend Spring Boot (`../phishguard-backend`, lot 1) : analyse URL/message, SSE, historique, JWT + blocage, RBAC,
  limite 60/min, versions de politique JSON + activation à chaud + retour arrière, listes noires, audit, purge 180 j,
  Flyway (table `"analyse"` entre guillemets : mot réservé PostgreSQL). Docker : `docker-compose.yml` (backend seul, joint le PostgreSQL
  installé sur le PC de l'étudiant via `host.docker.internal` : pas de conteneur de base, choix de l'étudiant) + `.env.exemple`.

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
2. FAIT (lot 1) : backend Spring Boot, endpoints de la section 3.7 ; JPA + PostgreSQL.
3. FAIT : rechargement à chaud (`MoteurActif`), versions en base, activation / retour arrière.
4. FAIT : propositions de règles + circuit de validation (F-06/07/08/12) et vérification de syntaxe (F-15) :
   `phishguard-engine/src/cm/enspd/phishguard/verification/VerificateurDsl` (analyseur du DSL + contraintes OCL, sans Xtext),
   package backend `proposition`, migration V2 (verrouillage optimiste).
   FAIT : interface web (`phishguard-backend/src/main/resources/static`, JS sans framework, modules ES), Monaco par WebJar
   (dépendances npm exclues), langue `phishguard` dans `js/dsl.js` ; testée de bout en bout avec Playwright.
   FAIT : mode test F-16 — `phishguard-engine/src/cm/enspd/phishguard/evaluation` (JeuReference, EvaluateurPolitique),
   jeu étiqueté `jeux/urls-reference.txt` (« PHISHING url » / « LEGITIME url »), endpoint `/versions/{id}/test`, bouton dans la page Politique.
   Faux positif connu : orange-recettes-cuisine.com (SUSPECT, attendu SÛR).
5. Docker Compose (backend seul, PostgreSQL de la machine) : FAIT (non testé faute de Docker dans l'environnement de Claude) ; Nginx inutile tant que le backend sert lui-même les pages.

## Conventions
- Vocabulaire métier **en français** (cohérent avec le DSL et les métamodèles) ; conventions Java standard.
- Ne jamais modifier `src-gen/` à la main, sauf dans les zones `// Start of user code … // End of user code`.
- Ne pas casser la compilation de `phishguard-engine` ni la conformité des modèles aux `.ecore`.
- Tests d'URL : utiliser des domaines fictifs ou des listes publiques, jamais de copie de vraie page.
- Livrables du cahier des charges : `../livrables/` (PDF + index README), régénérés depuis les .md et les .docx de `docs/`.
- Commits : Conventional Commits (`feat(dsl): …`) ; branches `main`, `develop`, `feature/*`.
