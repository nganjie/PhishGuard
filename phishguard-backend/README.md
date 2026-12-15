# phishguard-backend

API REST Spring Boot 3 (Java 21) de PhishGuard. Elle embarque le moteur `phishguard-engine` comme bibliothèque
et sert la politique de détection générée par la chaîne IDM.

## Principe

1. Dans Eclipse, la chaîne IDM produit `src-gen/politiques/<Politique>.json` (gabarit Acceleo `politiqueJson.mtl`).
2. Le développeur **dépose** ce JSON avec le texte DSL : `POST /api/v1/politiques/versions`.
   Le JSON est validé par `ChargeurPolitique` (format, seuils, référentiels, vérifications connues) ; une politique
   invalide est refusée (400) et le moteur en service n'est pas touché.
3. Il **active** la version : `POST /api/v1/politiques/versions/{id}/activer`. Le moteur est remplacé
   atomiquement (`MoteurActif`, `AtomicReference`), **sans redémarrage** : une analyse en cours finit avec l'ancienne
   version, les suivantes utilisent la nouvelle. Activer une version antérieure = **retour arrière**.
4. Au premier démarrage, la politique embarquée (`ProtectionCameroun.json` + `politique-cameroun.phg`) devient la version 1.

## Interface web

Servie par le backend lui-même sur `http://localhost:8080/` (HTML, CSS et JavaScript sans framework, dans
`src/main/resources/static`). L'éditeur **Monaco** est embarqué par la dépendance Maven `org.webjars.npm:monaco-editor` :
aucune ressource n'est chargée depuis Internet, ce qui respecte la politique CSP `default-src 'self'`.

| Page | Accès | Rôle |
|---|---|---|
| Vérifier | public | analyser un lien ou un message entier ; verdict, score, règles et raisons (F-01 à F-03) |
| Tableau de bord | connecté | alertes en direct par SSE (F-04), historique filtrable par verdict et date (F-13) |
| Mes propositions | analyste | éditeur Monaco du DSL : coloration, complétion (Ctrl+Espace), erreurs soulignées en direct avec ligne et colonne ; brouillon, soumission, statut et motif du refus (F-06, F-07, F-12, F-15) |
| Revue | développeur | file des propositions : prendre en revue, valider, refuser avec motif, marquer déployée, retirer (F-08) |
| Politique | connecté | politique en service et son DSL ; dépôt d'une version, activation et retour arrière pour le développeur (F-10, F-11) ; bouton « Tester » par version : rapport des faux positifs et faux négatifs (F-16) |
| Listes noires | connecté | consultation ; ajout par le développeur (F-14) |

À sa connexion, l'analyste voit un bandeau s'il y a eu des décisions sur ses propositions depuis sa dernière visite (F-17).

## API (cahier des charges, section 3.7)

| Méthode | Chemin | Accès |
|---|---|---|
| POST | `/api/v1/auth/login` | public — JWT ; 5 échecs = compte bloqué 15 min |
| GET | `/api/v1/analyse?url=` | public — 60 requêtes/min par IP (429 au-delà) |
| POST | `/api/v1/analyse/message` | public — `{"texte": …}` ou texte brut ; le message n'est pas stocké |
| GET | `/api/v1/alertes/flux` | ANALYSTE, DEVELOPPEUR — SSE ; jeton en en-tête ou `?access_token=` |
| GET | `/api/v1/analyses?verdict=&du=&au=&page=&size=` | ANALYSTE, DEVELOPPEUR — historique paginé |
| GET | `/api/v1/politiques/active` | ANALYSTE, DEVELOPPEUR |
| GET | `/api/v1/politiques/versions` | ANALYSTE, DEVELOPPEUR |
| POST | `/api/v1/politiques/versions` | DEVELOPPEUR — multipart `politique` (JSON) + `dsl` |
| POST | `/api/v1/politiques/versions/{id}/activer` | DEVELOPPEUR — 404 inconnue, 409 déjà active |
| POST | `/api/v1/politiques/versions/{id}/test` | ANALYSTE, DEVELOPPEUR — mode test (F-16) sur le jeu de référence, ou sur un jeu étiqueté envoyé en texte brut ; le moteur en service n'est pas touché |
| GET / POST | `/api/v1/listes-noires` | lecture ANALYSTE, DEVELOPPEUR ; ajout DEVELOPPEUR (409 si doublon) |
| POST | `/api/v1/propositions` | ANALYSTE — `{titre, texteDsl, soumettre}` ; soumission refusée (400 `DSL_INVALIDE`, erreurs dans `details`) si le texte est faux |
| PUT | `/api/v1/propositions/{id}` | ANALYSTE auteur — modifier son brouillon (409 s'il est déjà soumis) |
| GET | `/api/v1/propositions?statut=&page=&taille=` | l'analyste voit les siennes, le développeur toutes |
| GET | `/api/v1/propositions/{id}` | statut, relecteur, motif du refus (404 si ce n'est pas la sienne) |
| POST | `/api/v1/propositions/syntaxe` | ANALYSTE, DEVELOPPEUR — vérifie un texte (JSON `{texteDsl}` ou texte brut) : syntaxe + contraintes OCL, ligne et colonne |
| POST | `/api/v1/propositions/{id}/syntaxe` | vérifie le texte enregistré d'une proposition |
| PATCH | `/api/v1/propositions/{id}/statut` | DEVELOPPEUR — `{statut, motif, versionId}` : EN_REVUE, VALIDEE (pas par l'auteur), REFUSEE (motif obligatoire), DEPLOYEE (la version doit contenir les règles), RETIREE ; 409 si la transition est interdite |

Erreurs : `{"code", "message", "details"}`. Documentation interactive : `/swagger-ui.html`.
Les propositions de règles (`/api/v1/propositions`) arrivent dans le lot suivant ; la table existe déjà.

Une proposition contient une ou plusieurs règles (avec, au besoin, leurs propres `marque` et `mots`), sans
l'en-tête `politique`. Elle est vérifiée dans le contexte de la politique active : ses marques et listes de mots
sont utilisables, et une règle de même nom est signalée par un avertissement (elle la remplacera).

Le **jeu d'URL de référence** est `phishguard-idm/phishguard-engine/jeux/urls-reference.txt`, embarqué dans le jar.
Chaque ligne porte son étiquette : `PHISHING url` (doit obtenir au moins SUSPECT) ou `LEGITIME url` (devrait rester SÛR,
ne doit jamais être bloquée). Une version est **conforme** quand il n'y a aucun faux négatif et aucun site légitime bloqué ;
les faux positifs sont signalés sans rendre la version non conforme.

## Configuration (variables d'environnement)

| Variable | Rôle |
|---|---|
| `PHISHGUARD_DB_URL`, `PHISHGUARD_DB_UTILISATEUR`, `PHISHGUARD_DB_MOT_DE_PASSE` | PostgreSQL 16 (schéma créé par Flyway) |
| `PHISHGUARD_JWT_SECRET` | clé HS256, 32 caractères minimum (vide : clé aléatoire, jetons perdus au redémarrage) |
| `PHISHGUARD_DEV_EMAIL` / `_MOT_DE_PASSE`, `PHISHGUARD_ANALYSTE_EMAIL` / `_MOT_DE_PASSE` | comptes créés au premier démarrage |
| `PHISHGUARD_LISTES` | dossier des listes noires (`phishtank.txt`, `interne.txt`…) et `ages-domaines.txt` |
| `PHISHGUARD_ORIGINES`, `PHISHGUARD_RDAP`, `PHISHGUARD_RETENTION_JOURS` | CORS, RDAP, conservation des analyses (180 jours) |

## Base de données

Le backend utilise un PostgreSQL déjà installé (16 conseillé) ; aucun conteneur de base n'est créé.
Une seule fois, avec psql ou pgAdmin connecté en superutilisateur (`postgres`) :

```sql
CREATE USER phishguard PASSWORD 'mot-de-passe-de-ton-choix';
CREATE DATABASE phishguard OWNER phishguard;
```

Les tables sont créées par Flyway au premier démarrage du backend. Le même mot de passe va dans
`PHISHGUARD_DB_MOT_DE_PASSE` (fichier `.env`).

Pour les tests d'intégration sur ce même serveur, créer aussi une base vide `phishguard_test`
(`CREATE DATABASE phishguard_test OWNER phishguard;`) et définir `PHISHGUARD_TEST_DB_URL`
(`jdbc:postgresql://localhost:5432/phishguard_test`) et `PHISHGUARD_TEST_DB_MOT_DE_PASSE`.

## Lancer sans Docker

Avec un PostgreSQL local et une base `phishguard` :

```bash
mvn -B -DskipTests install
```

```bash
java -jar phishguard-backend/target/phishguard-backend.jar
```

(variables ci-dessus définies au préalable).

## Lancer avec Docker

Seul le backend est conteneurisé ; il joint le PostgreSQL de la machine par `host.docker.internal`
(voir `docker-compose.yml` et `.env.exemple` à la racine).
Si le journal du backend affiche `no pg_hba.conf entry for host …`, PostgreSQL refuse l'adresse du conteneur :
ajouter dans `pg_hba.conf` une ligne `host phishguard phishguard <adresse indiquée>/32 scram-sha-256`,
puis recharger PostgreSQL (`SELECT pg_reload_conf();`).
