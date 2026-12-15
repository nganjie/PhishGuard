---
title: "PhishGuard — Documentation utilisateur"
subtitle: "Guide d'installation et guide de l'analyste"
author: "NGANJIE NZATSI Thede Reinel — ENSPD, Génie Logiciel niveau 5"
date: "Décembre 2026"
lang: fr
---

# Présentation

PhishGuard analyse un lien, ou un message entier (SMS, WhatsApp), et rend un verdict **SÛR**, **SUSPECT** ou **DANGEREUX** avec un score sur 100 et la raison de chaque alerte. Les règles de détection sont écrites dans un langage dédié (DSL) puis transformées en moteur par la chaîne de modèles (Ecore, Xtext, ATL, Acceleo).

La plateforme a trois types d'utilisateurs :

| Acteur | Compte | Ce qu'il fait |
|---|---|---|
| Utilisateur final | aucun | Vérifie un lien ou un message. |
| Analyste sécurité | oui | Rédige des règles dans l'éditeur, les soumet, suit leur statut. |
| Développeur intégrateur | oui | Relit les propositions, exécute la chaîne dans Eclipse, dépose, teste et active les versions de politique. |

Ce document contient deux parties : le **guide d'installation** (partie 1) et le **guide de l'analyste** (partie 2). Une annexe résume le rôle du développeur.

# Partie 1 — Guide d'installation

## 1.1 Prérequis

- **Docker Desktop** (Windows, macOS) ou Docker Engine avec Compose (Linux).
- **PostgreSQL 16 ou plus récent**, installé sur la machine. La plateforme n'utilise pas de conteneur de base de données : elle rejoint le PostgreSQL de la machine.
- **Git**, pour récupérer le code.
- Pour exécuter la chaîne IDM (développeur seulement) : **Eclipse Modeling Tools** avec Xtext, ATL, Acceleo 3 et OCL, et un **JDK 21**. La procédure complète est dans `phishguard-idm/docs/GUIDE_ECLIPSE.md`.

## 1.2 Récupérer le projet

```
git clone https://github.com/nganjie/PhishGuard.git
cd PhishGuard
git checkout develop
```

## 1.3 Créer la base de données

Dans `psql` (ou pgAdmin), connecté avec un compte administrateur :

```
CREATE USER phishguard WITH PASSWORD 'choisir-un-mot-de-passe';
CREATE DATABASE phishguard OWNER phishguard;
```

Les tables sont créées automatiquement au premier démarrage (migrations Flyway).

## 1.4 Configurer l'application

Copier le fichier d'exemple en `.env`, à la racine du projet :

```
copy .env.exemple .env        (Windows)
cp .env.exemple .env          (Linux, macOS)
```

Puis remplir `.env` :

| Variable | Valeur |
|---|---|
| `PHISHGUARD_DB_URL` | Laisser `jdbc:postgresql://host.docker.internal:5432/phishguard` ; changer le port si PostgreSQL n'écoute pas sur 5432. |
| `PHISHGUARD_DB_UTILISATEUR` / `PHISHGUARD_DB_MOT_DE_PASSE` | L'utilisateur et le mot de passe créés à l'étape 1.3. |
| `PHISHGUARD_JWT_SECRET` | Une clé aléatoire d'au moins 32 caractères. |
| `PHISHGUARD_DEV_EMAIL` / `PHISHGUARD_DEV_MOT_DE_PASSE` | Le compte développeur créé au premier démarrage (mot de passe de 10 caractères au moins). |
| `PHISHGUARD_ANALYSTE_EMAIL` / `PHISHGUARD_ANALYSTE_MOT_DE_PASSE` | Le compte analyste, même règle. |
| `PHISHGUARD_RDAP` | `true` pour interroger l'âge des domaines inconnus (Internet requis), sinon `false`. |

Un mot de passe vide ou trop court : le compte n'est pas créé, et le journal l'indique. Le fichier `.env` contient des secrets : il n'est jamais versionné.

## 1.5 Démarrer

```
docker compose up -d --build
```

La première construction télécharge les dépendances et prend quelques minutes. Pour suivre le démarrage :

```
docker compose logs -f backend
```

Le serveur est prêt quand le journal affiche « Politique ProtectionCameroun version 1 en service (8 règles) » puis « Started PhishGuardApplication ».

Ouvrir ensuite **http://localhost:8080/**. La documentation de l'API est sur http://localhost:8080/swagger-ui.html.

Pour arrêter : `docker compose down`. Après une mise à jour du code (`git pull`), relancer avec `--build`.

## 1.6 Démarrer sans Docker

Avec un JDK 21 et Maven, à la racine du projet, définir les mêmes variables d'environnement (en remplaçant `host.docker.internal` par `localhost`), puis :

```
mvn -q -DskipTests package
java -jar phishguard-backend/target/phishguard-backend-1.0.0-SNAPSHOT.jar
```

## 1.7 Problèmes fréquents

| Symptôme | Cause et solution |
|---|---|
| `database "phishguard" does not exist` | La base n'est pas créée : refaire l'étape 1.3. |
| `password authentication failed` | Utilisateur ou mot de passe faux dans `.env`. |
| `Connection refused` vers la base | PostgreSQL arrêté, ou il n'accepte pas les connexions venant de Docker : vérifier `listen_addresses` dans `postgresql.conf` et ajouter le réseau Docker dans `pg_hba.conf`. |
| Un compte ne se crée pas | Mot de passe de moins de 10 caractères dans `.env`. |
| Le port 8080 est occupé | Arrêter l'autre programme, ou changer `"8080:8080"` en `"8081:8080"` dans `docker-compose.yml`. |
| La page affiche une ancienne version | Relancer avec `docker compose up -d --build`, puis recharger avec Ctrl+F5. |

## 1.8 Lancer les tests

Les tests ont besoin d'une base PostgreSQL de test vide :

```
CREATE DATABASE phishguard_test OWNER phishguard;
```

Puis, à la racine, avec les variables `PHISHGUARD_TEST_DB_URL` et `PHISHGUARD_TEST_DB_MOT_DE_PASSE` définies :

```
mvn verify
```

Le détail des tests est dans `livrables/Jeu_de_tests_PhishGuard.md`.

# Partie 2 — Guide de l'analyste

## 2.1 Vérifier un lien ou un message (sans compte)

La page d'accueil **Vérifier** est ouverte à tous.

1. Coller un lien dans « Un lien » et cliquer sur **Analyser**, ou coller un message entier dans « Un message » : PhishGuard en extrait les liens et analyse chacun. Les adresses e-mail sont ignorées.
2. Pour chaque lien, la page affiche le **verdict** (SÛR, SUSPECT ou DANGEREUX), le **score sur 100**, la **décision** (autoriser, journaliser, alerter, bloquer) et la liste des **règles déclenchées** avec leur raison en français.

![Vérification d'un lien et d'un message](captures/1-verifier.png){width=100%}

Le score est la somme des scores des règles déclenchées, plafonnée à 100. Le verdict est SUSPECT à partir de 40 et DANGEREUX à partir de 70.

## 2.2 Se connecter

Cliquer sur **Connexion** en haut à droite, saisir l'e-mail et le mot de passe fournis par l'administrateur. Après 5 échecs, le compte est bloqué pendant 15 minutes. La session dure 8 heures ; **Déconnexion** la termine.

À la connexion, si l'une de vos propositions a changé de statut depuis votre dernière visite (validée, refusée, déployée), un **bandeau** vous l'annonce.

## 2.3 Rédiger une règle

Ouvrir **Mes propositions**, puis **Nouvelle proposition**. L'éditeur contient un modèle de règle à adapter.

Une règle a la forme suivante :

```
regle PaiementUrgent {
    description "Faux paiement urgent sur un domaine bon marché"
    si toutes {
        url_contient MotsSensibles
        extension_parmi [".xyz", ".top"]
        sans_https
    }
    alors score 40 niveau elevee action alerter
}
```

- **Conditions disponibles** : `imite MTN distance 2` (domaine proche d'une marque), `domaine_recent 30 jours`, `extension_parmi [".xyz", ".top"]`, `url_contient MotsSensibles`, `sans_https`, `hote_ip`, `url_longueur > 75`, `lien_raccourci`, `liste_noire phishtank` (ou `openphish`, `urlhaus`, `interne`).
- `si toutes { ... }` : toutes les conditions doivent être vraies ; `si au_moins_une { ... }` : une seule suffit.
- Le **score** va de 1 à 100. **Niveaux** : `faible`, `moyenne`, `elevee`, `critique`. **Actions** : `journaliser`, `alerter`, `bloquer`.
- Vous pouvez utiliser les marques et listes de mots de la politique en service (par exemple `MTN`, `Orange`, `Afriland`, `MotsSensibles`) ou déclarer les vôtres avec `marque` et `mots` dans la proposition.

L'éditeur vous aide pendant la frappe :

- **Coloration** des mots-clés, valeurs et chaînes.
- **Complétion** avec Ctrl+Espace : modèles de règle et de conditions, marques et listes connues.
- **Vérification** : les erreurs de syntaxe et les violations des contraintes du modèle (par exemple un score hors de 1 à 100, ou un niveau inconnu) sont soulignées en rouge. La liste sous l'éditeur donne la ligne, la colonne et un message en français ; un clic place le curseur sur l'erreur.

![Erreur signalée dans l'éditeur](captures/2-editeur-erreur.png){width=100%}

![Complétion dans l'éditeur](captures/3-completion.png){width=100%}

Une règle qui porte le nom d'une règle existante est signalée par un avertissement : elle la remplacera si elle est déployée.

## 2.4 Enregistrer et soumettre

- **Enregistrer le brouillon** : la proposition est gardée, vous pouvez y revenir et la modifier.
- **Soumettre au développeur** : possible seulement si le texte ne contient aucune erreur. Une fois soumise, la proposition n'est plus modifiable.

Donnez un **titre** clair et, si besoin, une justification (exemples de liens observés, campagne en cours).

## 2.5 Suivre ses propositions

La page **Mes propositions** liste vos propositions avec leur statut :

| Statut | Signification |
|---|---|
| BROUILLON | Enregistrée, pas encore soumise. |
| SOUMISE | En attente de relecture par un développeur. |
| EN_REVUE | Un développeur la relit. |
| VALIDEE | Acceptée ; elle sera intégrée à une prochaine version de la politique. |
| REFUSEE | Refusée ; le **motif** du refus est affiché. |
| DEPLOYEE | En service dans la version de politique indiquée. |
| RETIREE | Retirée du service. |

Une proposition refusée peut servir de base à une nouvelle proposition corrigée.

## 2.6 Tableau de bord

Le **Tableau de bord** affiche :

- les **alertes en direct** : chaque analyse SUSPECTE ou DANGEREUSE apparaît en moins de deux secondes, sans recharger la page ;
- les **chiffres** depuis la veille (analyses, suspects, dangereux) ;
- l'**historique** des analyses, filtrable par verdict et par période.

![Tableau de bord avec alertes en direct](captures/5-tableau.png){width=100%}

## 2.7 Politique et listes noires (consultation)

- **Politique** : la version en service, son texte DSL et l'historique des versions.
- **Listes noires** : les domaines et URL connus comme malveillants.

L'analyste consulte ces pages ; seul le développeur les modifie.

# Annexe — Rôle du développeur

Le développeur fait passer une proposition validée en production. Le parcours complet, étape par étape, est décrit dans `phishguard-idm/docs/PARCOURS_REGLE.md` ; la chaîne Eclipse dans `phishguard-idm/docs/GUIDE_ECLIPSE.md`. En résumé :

1. **Revue** : prendre la proposition en revue, puis la valider ou la refuser avec un motif. Un auteur ne peut pas valider sa propre proposition.
2. **Chaîne IDM dans Eclipse** : copier le DSL de la proposition dans la politique, vérifier le modèle (OCL), lancer ATL puis Acceleo, qui produisent le code Java et la politique JSON ; contrôler la parité Java / JSON.
3. **Politique** : déposer la nouvelle version (JSON et DSL), puis cliquer sur **Tester** : le rapport donne le taux de détection, les faux positifs et les faux négatifs sur le jeu d'URL de référence. Une version **conforme** ne laisse passer aucune URL de phishing et ne bloque aucun site légitime.
4. **Activer** la version : le moteur est remplacé à chaud, sans redémarrage. En cas de problème, réactiver la version précédente.
5. Marquer la proposition **déployée** en indiquant la version ; l'analyste en est averti.

![Revue d'une proposition par le développeur](captures/4-revue.png){width=100%}

![Rapport du mode test d'une version](captures/rapport.png){width=80%}
