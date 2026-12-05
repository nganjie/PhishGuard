# PhishGuard — mini-projet Ingénierie des Modèles (ENSPD, GLO 5)

Thème : **cybersécurité en temps réel** — plateforme de détection des URL de phishing.
Chaîne IDM complète : **Ecore + OCL → DSL Xtext → transformation ATL → générateur Acceleo → plateforme Java**.

```
exemples/politique-cameroun.phg      (texte écrit par l'analyste, DSL Xtext)
        │  parsé par l'éditeur Xtext → modèle conforme à phishguard.ecore (+ OCL)
        ▼
cm.enspd.phishguard.transfo/models/politique-cameroun.xmi   (PIM)
        │  ATL Politique2Moteur
        ▼
cm.enspd.phishguard.transfo/models/moteur.xmi               (PSM)
        │  Acceleo generate.mtl
        ▼
phishguard-engine/src-gen/…  +  phishguard-engine/src/… (code manuel)  →  API temps réel
```

## Contenu

| Dossier | Rôle | Étape du cours |
|---|---|---|
| `cm.enspd.phishguard.model` | Métamodèle PIM `phishguard.ecore` + 11 contraintes OCL + `.genmodel` | Ch. 3 |
| `cm.enspd.phishguard.dsl` | Grammaire `PhishGuardDsl.xtext` (importe le métamodèle), workflow MWE2, convertisseur `Phg2Xmi` | Ch. 4 |
| `exemples/politique-cameroun.phg` | Texte conforme au DSL (8 règles, 3 marques) | Ch. 4 |
| `cm.enspd.phishguard.transfo` | PSM `moteur.ecore`, `Politique2Moteur.atl` (13 règles, 9 helpers), configuration de lancement | Ch. 5 |
| `cm.enspd.phishguard.gen` | Module Acceleo `generate.mtl` (4 templates, 2 queries, 2 zones protégées) | Ch. 6 |
| `phishguard-engine` | Plateforme : `src/` écrit à la main, `src-gen/` généré, API HTTP, page web | Ch. 6-7 |

`models/moteur-attendu.xmi` et `phishguard-engine/src-gen/` contiennent la sortie attendue de la chaîne
pour l'exemple fourni : la plateforme compile et tourne même avant d'avoir relancé ATL et Acceleo.

## Mise en route dans Eclipse (Eclipse Modeling Tools + Xtext, ATL, Acceleo 3)

1. **Métamodèle** — `File > Import > Existing Projects into Workspace` : `cm.enspd.phishguard.model`.
   Ouvrir `phishguard.genmodel` → clic droit sur la racine → *Generate Model Code*.
   Vérifier les contraintes : ouvrir `models/politique-cameroun.xmi` avec l'éditeur réflexif → *Validate*.
2. **DSL** — `File > New > Xtext Project` : nom `cm.enspd.phishguard.dsl`, langage
   `cm.enspd.phishguard.dsl.PhishGuardDsl`, extension `phg`. Remplacer le `.xtext` et le `.mwe2` créés par
   ceux de ce dossier, copier `Phg2Xmi.java`, ajouter `cm.enspd.phishguard.model` dans
   *Require-Bundle* du MANIFEST du projet DSL. Clic droit sur le `.mwe2` → *Run As > MWE2 Workflow*.
3. **Tester le DSL** — *Run As > Eclipse Application*. Dans l'Eclipse lancé, créer un projet,
   y copier `politique-cameroun.phg` : coloration, complétion et erreurs OCL apparaissent.
   Produire le XMI : lancer `Phg2Xmi politique-cameroun.phg politique-cameroun.xmi`
   (ou utiliser directement le `.phg` comme entrée ATL dans l'Eclipse lancé).
4. **ATL** — importer `cm.enspd.phishguard.transfo`, ouvrir `Politique2Moteur.launch` (*Run*) :
   produit `models/moteur.xmi`, à comparer avec `moteur-attendu.xmi`.
5. **Acceleo** — importer `cm.enspd.phishguard.gen` (ou créer un *Acceleo Project* du même nom et y
   copier `generate.mtl`). *Run As > Acceleo Application* : modèle `models/moteur.xmi`,
   dossier cible `/phishguard-engine/src-gen`.
6. **Plateforme** — importer `phishguard-engine` (projet Java, `src` + `src-gen`), ou en ligne de commande :

```sh
cd phishguard-engine
./build.sh
java -cp bin cm.enspd.phishguard.app.Demo                  # démo console
java -cp bin cm.enspd.phishguard.app.ServeurAnalyse 8080   # API + page http://localhost:8080
```

API : `GET /api/analyse?url=…`, `POST /api/message` (texte d'un SMS/WhatsApp), `GET /api/flux` (alertes en direct, SSE).
Âge réel des domaines par RDAP : ajouter `-Dphishguard.rdap=true`.

## Ajouter une règle (démo de soutenance)

1. Ajouter une `regle` dans `politique-cameroun.phg` (l'éditeur Xtext valide la syntaxe et l'OCL).
2. Relancer ATL puis Acceleo : une nouvelle classe `…Regle.java` apparaît dans `src-gen/` et le moteur l'enregistre.
3. `./build.sh` puis relancer le serveur : la règle est active. Aucune ligne de Java écrite à la main.
