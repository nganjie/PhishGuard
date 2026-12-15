---
title: "PhishGuard — Jeu de tests"
subtitle: "Tests unitaires, tests des modèles, tests d'intégration et jeu d'URL de référence"
author: "NGANJIE NZATSI Thede Reinel — ENSPD, Génie Logiciel niveau 5"
date: "Décembre 2026"
lang: fr
---

# Vue d'ensemble

| Niveau | Où | Comment le lancer | Résultat |
|---|---|---|---|
| Tests des modèles (OCL, chaîne) | Eclipse, `phishguard-idm` | Validation EMF, `Phg2Xmi`, ATL, Acceleo, `TestParite` | 11 contraintes respectées ; parité Java / JSON OK |
| Tests unitaires du moteur | `phishguard-idm/phishguard-engine/test` | `mvn verify` | 53 tests réussis |
| Tests d'intégration du serveur | `phishguard-backend/src/test` | `mvn verify` (base PostgreSQL de test) | 15 tests réussis |
| Jeu d'URL de référence | `phishguard-idm/phishguard-engine/jeux/urls-reference.txt` | Bouton **Tester** (page Politique) ou `TestParite` | 100 % de détection, version conforme |
| Parcours de l'interface | navigateur (Playwright) | parcours scripté | toutes les étapes OK, aucune erreur JavaScript |

Au total : **68 tests JUnit automatisés, tous réussis.**

# 1. Tests des modèles

Ils vérifient que le même modèle traverse la chaîne sans être réécrit.

- **Contraintes OCL** : la politique d'exemple `exemples/politique-cameroun.phg` est analysée par le DSL puis validée contre les 11 contraintes du métamodèle (`Phg2Xmi` : « Modèle valide (syntaxe + OCL) »).
- **Contre-exemple** : une copie volontairement fausse (seuils inversés, blocage d'une règle de gravité faible) est rejetée par les contraintes `seuilsCoherents` et `blocageReserveAuxMenacesGraves`.
- **Transformation ATL** : le modèle cible contient 5 référentiels, 8 classes de règle et 14 vérifications, conformes à `moteur.ecore`.
- **Génération Acceleo** : le code Java généré compile ; la politique JSON générée est chargée sans erreur.
- **Parité Java / JSON** (`app/TestParite`) : les 20 URL de référence donnent exactement le même verdict, le même score et la même décision avec le code Java généré et avec la politique JSON. « 20 URL comparées, 8 règles sur 8 déclenchées au moins une fois. PARITÉ OK. »

# 2. Tests unitaires du moteur (53)

| Classe de test | Tests | Ce qui est vérifié |
|---|---|---|
| `ChargeurPolitiqueTest` | 26 | Chargement de la politique JSON, rejet des fichiers invalides, verdicts identiques au moteur Java sur toutes les URL de référence. |
| `VerificateurDslTest` | 19 | Analyse du DSL et contrôle des contraintes OCL hors d'Eclipse : erreurs de syntaxe avec ligne et colonne, score hors limites, seuils incohérents, référence inconnue, règle en double, avertissement de remplacement. |
| `ExtracteurUrlsTest` | 4 | Extraction des liens d'un message (SMS, WhatsApp), adresses e-mail ignorées, doublons. |
| `EvaluateurPolitiqueTest` | 4 | Mode test : calcul des faux positifs, faux négatifs, sites légitimes bloqués, conformité. |

# 3. Tests d'intégration du serveur (15)

Ils démarrent l'application Spring Boot complète sur une vraie base PostgreSQL.

| Classe de test | Tests | Ce qui est vérifié |
|---|---|---|
| `ApiIntegrationTest` | 6 | Analyse publique avec raisons et historique ; message collé (adresses e-mail ignorées) ; contrôle d'accès par rôle ; rechargement à chaud et retour arrière ; liste noire appliquée immédiatement ; blocage du compte après 5 échecs. |
| `PropositionIntegrationTest` | 3 | Vérification de syntaxe avec ligne et colonne ; cycle complet jusqu'au retrait (soumission invalide refusée, étape sautée refusée, déploiement refusé sans version qui contient la règle) ; motif de refus obligatoire et visible par l'auteur seulement. |
| `MoteurActifTest` | 2 | Remplacement atomique du moteur (rechargement à chaud) et retour à une version antérieure. |
| `LimiteurDebitTest` | 2 | Limite de 60 analyses par minute et par adresse. |
| `ModeTestIntegrationTest` | 1 | Endpoint de test d'une version sur le jeu de référence. |
| `InterfaceWebIntegrationTest` | 1 | Les pages, les scripts et l'éditeur Monaco sont servis sans compte, avec la politique de sécurité du contenu (CSP). |

# 4. Jeu d'URL de référence

Fichier `phishguard-idm/phishguard-engine/jeux/urls-reference.txt` : 20 URL étiquetées, **8 de phishing** et **12 légitimes**. Les domaines sont fictifs ou publics ; aucune vraie page n'est copiée.

Critère d'acceptation : toutes les URL de phishing au moins SUSPECT, et aucun site légitime bloqué.

| Étiquette | URL | Verdict | Score | Décision |
|---|---|---|---|---|
| LÉGITIME | https://www.mtn.cm/momo | SÛR | 0 | autoriser |
| LÉGITIME | https://mtn.com/ | SÛR | 0 | autoriser |
| LÉGITIME | https://orange.cm/fr/orange-money | SÛR | 0 | autoriser |
| LÉGITIME | https://www.google.com/search?q=enspd | SÛR | 0 | autoriser |
| LÉGITIME | https://afrilandfirstbank.com/particuliers | SÛR | 0 | autoriser |
| PHISHING | https://mtn-momo-bonus.xyz/login | DANGEREUX | 100 | bloquer |
| PHISHING | https://0range-money.top/verify-pin | DANGEREUX | 100 | bloquer |
| PHISHING | https://afrilandfirstbnk.com/compte/update | DANGEREUX | 85 | bloquer |
| PHISHING | https://mtn-cm.com/recharge | SUSPECT | 60 | alerter |
| LÉGITIME | https://orange-recettes-cuisine.com/jus | SUSPECT | 60 | alerter (faux positif) |
| PHISHING | http://phishing-test-enspd.com/pay | DANGEREUX | 100 | bloquer |
| PHISHING | https://cadeau-gratuit.click/gagnant | SUSPECT | 45 | alerter |
| LÉGITIME | https://promo-noel.buzz/actualites | SÛR | 0 | autoriser |
| PHISHING | http://192.168.10.5/secure/login.php | SUSPECT | 65 | alerter |
| LÉGITIME | https://10.0.0.8/accueil | SÛR | 35 | journaliser |
| LÉGITIME | http://banque-exemple.cm/password/reset | SÛR | 30 | journaliser |
| LÉGITIME | http://journal-exemple.cm/sport | SÛR | 0 | autoriser |
| LÉGITIME | https://bit.ly/3xYzAbC | SÛR | 15 | journaliser |
| LÉGITIME | https://exemple-fictif.cm/chemin/tres/long/… | SÛR | 15 | journaliser |
| PHISHING | http://paiement-rapide.xyz/login | DANGEREUX | 75 | alerter |

**Rapport du mode test sur la version 1 :** conforme ; 8 URL de phishing détectées sur 8 (100 %) ; 0 faux négatif ; 0 site légitime bloqué ; 1 faux positif connu (`orange-recettes-cuisine.com`, imitation de la marque Orange signalée sans blocage). Ce faux positif est la piste d'amélioration suivante : affiner la règle d'imitation, puis vérifier la nouvelle version avec le même jeu avant de l'activer.

# 5. Parcours de l'interface

Parcours scripté dans un vrai navigateur (Playwright, Chromium), sans aucune erreur dans la console :

1. Vérification publique d'un lien (DANGEREUX) et d'un message (adresse e-mail ignorée).
2. Analyste : erreur soulignée dans l'éditeur (ligne 9, colonne 27), soumission refusée, puis acceptée après correction ; complétion par Ctrl+Espace.
3. Développeur : prise en revue puis validation.
4. Alerte reçue en direct sur le tableau de bord.
5. Ajout d'une entrée en liste noire.
6. Bandeau de notification de l'analyste à la reconnexion.
7. Affichage correct sur téléphone.

# Relancer les tests

```
mvn verify
```

À la racine du projet, avec une base PostgreSQL de test vide et les variables `PHISHGUARD_TEST_DB_URL` et `PHISHGUARD_TEST_DB_MOT_DE_PASSE` définies. La parité Java / JSON se lance dans Eclipse (`TestParite`, voir `phishguard-idm/docs/GUIDE_ECLIPSE.md`, section 8.4).
