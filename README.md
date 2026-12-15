# PhishGuard

Plateforme de détection des URL de phishing en temps réel, pilotée par les modèles
(mini-projet Ingénierie des Modèles — ENSPD, GLO 5).

| Dossier | Contenu |
|---|---|
| [`phishguard-idm/`](phishguard-idm/README.md) | Chaîne IDM (Ecore + OCL, Xtext, ATL, Acceleo) exécutée dans Eclipse, et moteur de détection `phishguard-engine` |
| [`phishguard-backend/`](phishguard-backend/README.md) | API Spring Boot : analyse, alertes en direct, versions de politique rechargées à chaud, PostgreSQL |
| [`deploiement/`](deploiement/DEPLOIEMENT.md) | Déploiement sur un serveur : PostgreSQL en conteneur, backend, HTTPS par Caddy |
| [`livrables/`](livrables/README.md) | Livrables du cahier des charges en PDF : cahier des charges, rapport, démarche, documentation utilisateur, jeu de tests |

Parcours complet d'une règle, de la proposition de l'analyste à sa mise en service :
[`phishguard-idm/docs/PARCOURS_REGLE.md`](phishguard-idm/docs/PARCOURS_REGLE.md).

## Construire et tester

Java 21 et Maven 3.9 :

```bash
mvn -B verify
```

Les tests d'intégration du backend tournent sur un vrai PostgreSQL 16 : celui de `PHISHGUARD_TEST_DB_URL`
s'il est défini, sinon un conteneur Testcontainers si Docker est disponible, sinon ils sont ignorés.

## Lancer avec Docker

Le backend tourne en conteneur et utilise le **PostgreSQL déjà installé sur la machine**
(créer l'utilisateur et la base : voir [phishguard-backend/README.md](phishguard-backend/README.md#base-de-données)).

```bash
copy .env.exemple .env
```

(`cp` sous Linux/macOS). Remplir `.env` (connexion à la base, clé JWT, mots de passe des comptes), puis :

```bash
docker compose up -d --build
```

Interface web : http://localhost:8080/ (vérification publique ; connexion analyste ou développeur pour le reste).
API et documentation : http://localhost:8080/swagger-ui.html

## Branches

- `main` : versions livrées
- `develop` : intégration du travail en cours
- `feature/*` : fonctionnalités, fusionnées dans `develop`
