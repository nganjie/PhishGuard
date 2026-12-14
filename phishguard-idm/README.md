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
        │  Acceleo generate.mtl (Java) + politiqueJson.mtl (JSON)
        ▼
phishguard-engine/src-gen/…  +  phishguard-engine/src/… (code manuel)  →  API temps réel
        └─ src-gen/politiques/*.json  ──ChargeurPolitique──►  même moteur, rechargeable à chaud
```

## Contenu

| Dossier | Rôle | Étape du cours |
|---|---|---|
| `cm.enspd.phishguard.model` | Métamodèle PIM `phishguard.ecore` + 11 contraintes OCL + `.genmodel` | Ch. 3 |
| `cm.enspd.phishguard.dsl` | Grammaire `PhishGuardDsl.xtext` (importe le métamodèle), workflow MWE2, convertisseur `Phg2Xmi` | Ch. 4 |
| `exemples/politique-cameroun.phg` | Texte conforme au DSL (8 règles, 3 marques) | Ch. 4 |
| `cm.enspd.phishguard.transfo` | PSM `moteur.ecore`, `Politique2Moteur.atl` (13 règles, 12 helpers), configuration de lancement | Ch. 5 |
| `cm.enspd.phishguard.gen` | Modules Acceleo `generate.mtl` (Java : 4 templates, 2 queries, 2 zones protégées) et `politiqueJson.mtl` (politique JSON) | Ch. 6 |
| `phishguard-engine` | Plateforme : `src/` écrit à la main, `src-gen/` généré, API HTTP, page web | Ch. 6-7 |

`models/moteur-attendu.xmi` et `phishguard-engine/src-gen/` contiennent la sortie attendue de la chaîne
pour l'exemple fourni : la plateforme compile et tourne même avant d'avoir relancé ATL et Acceleo.

## Mise en route dans Eclipse (Eclipse Modeling Tools + Xtext, ATL, Acceleo 3)

> Procédure détaillée avec points de contrôle, dépannage et démonstration de soutenance :
> [`docs/GUIDE_ECLIPSE.md`](docs/GUIDE_ECLIPSE.md).

Les projets Xtext, le code EMF et le lanceur Acceleo sont déjà dans le dépôt : il suffit d'importer les
7 projets de ce dossier (*Existing Projects into Workspace*, **sans** les copier dans le workspace).

Java : **JDK 17** associé aux environnements JavaSE-11 et JavaSE-17 (compilation), **JDK 21** choisi dans
chaque configuration de lancement (MWE2, Eclipse Application, Phg2Xmi, ATL, Acceleo).

1. **Métamodèle** — `phishguard.genmodel` → *Open With > EMF Generator* → *Generate Model Code*
   (seulement si `phishguard.ecore` change).
2. **DSL** — `GeneratePhishGuardDsl.mwe2` importe le métamodèle (`referencedResource`) ; à relancer
   seulement si la grammaire change. Le MANIFEST du DSL déclare Guava (en premier), `jakarta.inject`,
   le projet modèle et OCL.
3. **Tester le DSL** — *Run As > Eclipse Application* : coloration, complétion et erreurs OCL sur un `.phg`.
   `Phg2Xmi` (*Java Application*, arguments entre guillemets) produit `politique-cameroun.xmi` ; il
   enregistre lui-même le métamodèle et les délégués OCL Pivot, et refuse un `.phg` qui viole une
   contrainte (code de sortie 3).
4. **ATL** — `Politique2Moteur.launch` produit `models/moteur.xmi`, à comparer avec `moteur-attendu.xmi`.
5. **Acceleo** — `cm.enspd.phishguard.gen/model/moteur.ecore` est une copie du PSM (Acceleo 3 ne résout
   que les métamodèles de son projet : la recopier si le PSM change). `Generate.java` enregistre le PSM
   (`registerPackages` en `@generated NOT`). *Acceleo Application* : modèle
   `/cm.enspd.phishguard.transfo/models/moteur.xmi`, cible `/phishguard-engine/src-gen`.
6. **Plateforme** — importer `phishguard-engine` (projet Java, `src` + `src-gen`), ou en ligne de commande :

```sh
cd phishguard-engine
./build.sh
java -cp bin cm.enspd.phishguard.app.Demo                  # démo console
java -cp bin cm.enspd.phishguard.app.ServeurAnalyse 8080   # API + page http://localhost:8080
java -cp bin cm.enspd.phishguard.app.TestParite             # verdicts Java == verdicts JSON
java -Dphishguard.politique=src-gen/politiques/ProtectionCameroun.json -cp bin cm.enspd.phishguard.app.Demo
```

API : `GET /api/analyse?url=…`, `POST /api/message` (texte d'un SMS/WhatsApp), `GET /api/flux` (alertes en direct, SSE).
Âge réel des domaines par RDAP : ajouter `-Dphishguard.rdap=true`.

## Ajouter une règle (démo de soutenance)

1. Ajouter une `regle` dans `politique-cameroun.phg` (l'éditeur Xtext valide la syntaxe et l'OCL).
2. Relancer ATL puis Acceleo : une nouvelle classe `…Regle.java` apparaît dans `src-gen/` et le moteur l'enregistre.
3. `./build.sh` puis relancer le serveur : la règle est active. Aucune ligne de Java écrite à la main.
