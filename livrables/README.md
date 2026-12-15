# PhishGuard — Livrables

Mini-projet « Ingénierie des Modèles », ENSPD, Génie Logiciel niveau 5.
Étudiant : NGANJIE NZATSI Thede Reinel. Enseignant : M. Aymeric Tadie.

Ce dossier rassemble les livrables définis dans la section 4 du cahier des charges.

| # | Livrable | Contenu | Où le trouver |
|---|---|---|---|
| 1 | Cahier des charges | Exigences F-01 à F-20, diagrammes UML, planning | [Cahier_des_charges_PhishGuard.pdf](Cahier_des_charges_PhishGuard.pdf) (source Word : `phishguard-idm/docs/`) |
| 2 | Chaîne IDM | Projets Eclipse : métamodèle Ecore + 11 contraintes OCL, DSL Xtext, transformation ATL, générateur Acceleo (Java + JSON) | `phishguard-idm/` ; procédure : `phishguard-idm/docs/GUIDE_ECLIPSE.md` |
| 3 | Application | Serveur Spring Boot, interface web (éditeur Monaco), scripts Docker | `phishguard-backend/`, `docker-compose.yml`, `.env.exemple` |
| 4 | Jeu de tests | 68 tests JUnit, tests des modèles, jeu d'URL de référence étiqueté, parcours de l'interface | [Jeu_de_tests_PhishGuard.pdf](Jeu_de_tests_PhishGuard.pdf) ; code : `phishguard-idm/phishguard-engine/test`, `phishguard-backend/src/test`, `phishguard-idm/phishguard-engine/jeux/urls-reference.txt` |
| 5 | Rapport et démarche | Rapport technique de la chaîne IDM et de la plateforme ; note de démarche | [Rapport_MiniProjet_IDM_PhishGuard.pdf](Rapport_MiniProjet_IDM_PhishGuard.pdf), [Demarche_Processus_PhishGuard.pdf](Demarche_Processus_PhishGuard.pdf) (sources Word : `phishguard-idm/docs/`) |
| 6 | Documentation utilisateur | Guide d'installation et guide de l'analyste | [Documentation_Utilisateur_PhishGuard.pdf](Documentation_Utilisateur_PhishGuard.pdf) |

Documents complémentaires :

- [PhishGuard_Presentation.pptx](PhishGuard_Presentation.pptx) (et sa version PDF) : support de la soutenance, 19 diapositives avec notes de présentation.
- `phishguard-idm/docs/PARCOURS_REGLE.md` : le parcours complet d'une règle, de la proposition de l'analyste à sa mise en service.
- `captures/` : captures d'écran de l'interface utilisées dans la documentation.

## Démonstration rapide

```
copy .env.exemple .env
docker compose up -d --build
```

Puis ouvrir http://localhost:8080/ (détails : documentation utilisateur, partie 1).
