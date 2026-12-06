# Guide pas à pas : exécuter la chaîne IDM PhishGuard dans Eclipse

De la récupération du dépôt jusqu'à la plateforme qui tourne avec le code généré.

```
.phg (DSL Xtext) ──Phg2Xmi──► politique-cameroun.xmi (PIM, OCL)
      ──ATL──► moteur.xmi (PSM) ──Acceleo──► phishguard-engine/src-gen ──► Demo / ServeurAnalyse
```

Chaque étape se termine par un **point de contrôle**. Ne passe à l'étape suivante que s'il est vert ;
sinon, note le message d'erreur **exact** (vue *Problems* ou *Console*) et envoie-le.

Durée estimée : 1 h 30 à 2 h la première fois.

---

## Étape 0 — Vérifier l'installation d'Eclipse

Il faut **Eclipse Modeling Tools** avec les composants suivants.

| Composant | Comment vérifier qu'il est installé |
|---|---|
| EMF + Ecore Tools | *File > New > Other…* → dossier **Eclipse Modeling Framework** présent |
| OCL (Pivot) | clic droit sur un `.ecore` → *Open With* → **OCLinEcore Editor** présent |
| Xtext | *File > New > Other…* → dossier **Xtext** → *Xtext Project* |
| ATL | *File > New > Other…* → dossier **ATL** → *ATL Project* |
| **Acceleo 3** | *File > New > Other…* → dossier **Acceleo Model to Text** → *Acceleo Project* |

> Attention : le gabarit est écrit en **Acceleo 3** (`[module …]`, `[template …]`). Acceleo 4 (syntaxe AQL)
> ne le comprendra pas. Si le dossier *Acceleo Model to Text* est absent, installer Acceleo 3 :
> *Help > Install New Software…* → site `https://download.eclipse.org/acceleo/updates/releases/3.7/`.

Pour installer un composant manquant : *Help > Install Modeling Components* (ou *Install New Software…*).

**OCL est indispensable** (le projet modèle dépend de `org.eclipse.ocl.pivot`) : s'il manque,
`META-INF` du projet modèle est en erreur (« bundle cannot be resolved »). Installation :
*Help > Install New Software…* → *Work with* : le site de la version d'Eclipse
(`https://download.eclipse.org/releases/20xx-xx`) → filtre `OCL` → cocher
**OCL Examples and Editors SDK** → *Finish* → redémarrer Eclipse → *Project > Clean… > Clean all projects*.

Java : un JDK 17 ou 21 doit être déclaré dans *Window > Preferences > Java > Installed JREs*.

**Point de contrôle 0** : les cinq lignes du tableau sont présentes.

---

## Étape 1 — Récupérer le dépôt (branche `develop`)

Dans un terminal (Git Bash sous Windows), **hors** du dossier workspace d'Eclipse :

```bash
git clone https://github.com/nganjie/PhishGuard.git
```

```bash
cd PhishGuard && git checkout develop
```

Lancer Eclipse sur un **workspace vide** (ex. `workspace-phishguard`), différent du dossier du dépôt.

> Règle importante pour toute la suite : les projets restent **dans le dépôt** (jamais copiés dans le
> workspace). Les chemins relatifs entre projets (`../cm.enspd.phishguard.transfo/…`) et la génération Xtext
> en dépendent : tous les projets doivent être **frères** dans `PhishGuard/phishguard-idm/`.

**Point de contrôle 1** : `git branch` affiche `* develop`.

---

## Étape 2 — Importer les projets existants

1. *File > Import… > General > Existing Projects into Workspace* → *Next*.
2. *Select root directory* : `…/PhishGuard/phishguard-idm`.
3. Cocher les 4 projets proposés :
   `cm.enspd.phishguard.model`, `cm.enspd.phishguard.transfo`, `cm.enspd.phishguard.gen`, `phishguard-engine`.
4. **Décocher « Copy projects into workspace »**. *Finish*.

Le dossier `cm.enspd.phishguard.dsl` n'est pas proposé : c'est normal, il sera créé à l'étape 4.

Des erreurs sont normales à ce stade dans `cm.enspd.phishguard.model` (son `src-gen` est vide) et dans
`cm.enspd.phishguard.gen`.

**Point de contrôle 2** : les 4 projets apparaissent dans le *Package Explorer*.

---

## Étape 3 — Métamodèle PIM : code EMF et contraintes OCL

### 3.1 Vérifier les contraintes OCL

1. Ouvrir `cm.enspd.phishguard.model/model/phishguard.ecore` avec *Open With > OCLinEcore Editor*.
2. Les 11 contraintes apparaissent en texte (`invariant seuilsCoherents: …`). **Aucune croix rouge** ne doit
   apparaître (une erreur de syntaxe OCL serait soulignée).
3. Fermer **sans enregistrer** (l'éditeur OCLinEcore peut reformater le fichier).

### 3.2 Générer le code EMF

1. Clic droit sur `model/phishguard.genmodel` → *Open With* → **EMF Generator**
   (pas l'éditeur XML/texte : il faut voir une **arborescence**, pas des balises).
2. Clic droit sur la racine **Phishguard** (première ligne de l'arbre) → *Generate Model Code*.
3. Le dossier `src-gen` se remplit : paquetages `cm.enspd.phishguard`, `.impl`, `.util`
   (dont `PhishguardValidator.java`, qui appelle les contraintes OCL).

**Point de contrôle 3** : le projet `cm.enspd.phishguard.model` n'a plus aucune erreur (vue *Problems*).

---

## Étape 4 — DSL Xtext

### 4.1 Mettre de côté les fichiers de référence

Dans l'explorateur de fichiers (pas dans Eclipse), renommer le dossier
`PhishGuard/phishguard-idm/cm.enspd.phishguard.dsl` en `dsl-reference`.
Il contient `PhishGuardDsl.xtext`, `GeneratePhishGuardDsl.mwe2` et `Phg2Xmi.java`, qu'on va réutiliser.

### 4.2 Créer le projet Xtext dans le dépôt

*File > New > Project… > Xtext > Xtext Project* → *Next* :

| Champ | Valeur |
|---|---|
| Project name | `cm.enspd.phishguard.dsl` |
| Language name | `cm.enspd.phishguard.dsl.PhishGuardDsl` |
| Language extensions | `phg` |
| Use default location | **décoché** |
| Location | `…/PhishGuard/phishguard-idm` (le dossier **parent**) |

*Next* (page *Advanced*) :
- *Eclipse Plugin* : coché ; *Generic IDE Support* : coché ;
- *Testing Support* : décoché (plus simple) ; *Web*, *Language Server*, *Maven/Gradle* : non ;
- *Preferred Build System* : **None** ; *Source Layout* : **Plain**.

*Finish*. Eclipse crée `cm.enspd.phishguard.dsl`, `cm.enspd.phishguard.dsl.ide` et
`cm.enspd.phishguard.dsl.ui`, à côté des autres projets.

### 4.3 Remettre la grammaire et `Phg2Xmi`

Copier depuis `dsl-reference/src/cm/enspd/phishguard/dsl/` vers
`cm.enspd.phishguard.dsl/src/cm/enspd/phishguard/dsl/` :
- `PhishGuardDsl.xtext` (**remplacer** celui de l'assistant) ;
- `Phg2Xmi.java`.

**Ne pas** copier `GeneratePhishGuardDsl.mwe2` : on garde celui de l'assistant (voir 4.4).
Dans Eclipse : *F5* sur le projet pour rafraîchir.

### 4.4 Brancher le métamodèle importé dans le MWE2

Ouvrir le `GeneratePhishGuardDsl.mwe2` **créé par l'assistant**. Dans le bloc
`language = StandardLanguage { … }`, ajouter **une seule ligne** :

```
referencedResource = "platform:/resource/cm.enspd.phishguard.model/model/phishguard.genmodel"
```

Exemple du résultat attendu :

```
language = StandardLanguage {
    name = "cm.enspd.phishguard.dsl.PhishGuardDsl"
    fileExtensions = "phg"
    referencedResource = "platform:/resource/cm.enspd.phishguard.model/model/phishguard.genmodel"
    serializer = { generateStub = false }
    validator = { }
}
```

### 4.5 Dépendances du projet DSL

Ouvrir `cm.enspd.phishguard.dsl/META-INF/MANIFEST.MF` → onglet *Dependencies* → *Required Plug-ins* →
*Add…* et ajouter :
- `cm.enspd.phishguard.model`
- `org.eclipse.ocl.pivot`
- `org.eclipse.ocl.xtext.essentialocl`

Enregistrer.

### 4.6 Générer l'infrastructure Xtext

Clic droit sur `GeneratePhishGuardDsl.mwe2` → *Run As > MWE2 Workflow*. Suivre la *Console*.
- Si la console demande de télécharger l'ANTLR generator (`(y/n)`), taper `y` puis Entrée.
- Fin attendue : `Done.` sans `ERROR`.

Ensuite : *Project > Clean… > Clean all projects*.

### 4.7 Supprimer la référence

Quand tout compile, supprimer le dossier `dsl-reference` (il est déjà dans Git, rien n'est perdu).

**Point de contrôle 4** : les 3 projets `cm.enspd.phishguard.dsl*` n'ont aucune erreur (des warnings sont
acceptables).

> Erreurs fréquentes :
> - `Couldn't resolve reference to EPackage 'http://enspd.cm/phishguard'` → la ligne `referencedResource`
>   manque, ou le projet modèle n'est pas frère du projet DSL (étape 1).
> - `Phg2Xmi` : `OCLDelegateDomain cannot be resolved` → dépendances de 4.5 manquantes.

---

## Étape 5 — Tester l'éditeur DSL (Eclipse d'exécution)

1. Clic droit sur `cm.enspd.phishguard.dsl.ui` → *Run As > Eclipse Application*.
   Une seconde fenêtre Eclipse s'ouvre (l'« Eclipse d'exécution »).
2. Dans cette fenêtre : *File > New > Project… > General > Project* → nom `essai-dsl`.
3. Y glisser une copie de `phishguard-idm/exemples/politique-cameroun.phg`. L'ouvrir ; si Eclipse propose de
   « convertir en projet Xtext », répondre **Yes**.
4. Vérifier :
   - coloration des mots-clés (`politique`, `regle`, `si`, `alors`…) ;
   - complétion avec *Ctrl+Espace* après `imite ` → propose `MTN`, `Orange`, `Afriland` ;
   - **OCL en direct** : remplacer `score 60` par `score 150` dans `ImitationMobileMoney` → erreur
     *« The 'scoreValide' constraint is violated »*. Essayer aussi `action bloquer` avec `niveau faible`
     → `blocageReserveAuxMenacesGraves`. Puis annuler les modifications (*Ctrl+Z*).
5. Faire des captures d'écran (utiles pour le rapport), puis fermer l'Eclipse d'exécution.

**Point de contrôle 5** : coloration, complétion et erreurs OCL fonctionnent.

---

## Étape 6 — Du texte `.phg` au modèle XMI (`Phg2Xmi`)

1. Clic droit sur `Phg2Xmi.java` (projet `cm.enspd.phishguard.dsl`) → *Run As > Run Configurations…*.
2. *Java Application* → nouvelle configuration `Phg2Xmi`, onglet *Arguments*, *Program arguments* :

```
${workspace_loc:cm.enspd.phishguard.dsl}/../exemples/politique-cameroun.phg ${workspace_loc:cm.enspd.phishguard.transfo}/models/politique-cameroun.xmi
```

3. *Run*. Console attendue : `Modèle valide (syntaxe + OCL), écrit : …/politique-cameroun.xmi`.
4. *F5* sur `cm.enspd.phishguard.transfo` : le XMI est mis à jour (sa mise en forme peut différer de
   l'ancien : listes en éléments au lieu d'attributs, c'est équivalent).

**Test de refus** (à montrer en soutenance) : copier le `.phg`, mettre `score 150`, lancer `Phg2Xmi` sur la
copie → `Contrainte violée : … scoreValide …` et aucun XMI écrit.

**Point de contrôle 6** : le XMI est produit, et un `.phg` invalide est refusé.

> Si la console affiche `Unable to find delegate` ou une `ClassNotFoundException` sur une classe OCL,
> envoyer la trace complète : c'est la partie que je n'ai pas pu tester hors d'Eclipse.

---

## Étape 7 — Transformation ATL (PIM → PSM)

1. Le projet `cm.enspd.phishguard.transfo` doit compiler `Politique2Moteur.atl` en `Politique2Moteur.asm`
   automatiquement (builder ATL). Aucune erreur dans *Problems*.
2. Clic droit sur `Politique2Moteur.launch` → *Run As > Politique2Moteur*.
   (Sinon : *Run > Run Configurations… > ATL Transformation > Politique2Moteur*.)
   La configuration contient déjà les chemins : IN = `models/politique-cameroun.xmi`,
   OUT = `models/moteur.xmi`, métamodèles PG et MT.
3. *F5* sur le projet : `models/moteur.xmi` apparaît.
4. Comparer avec la sortie attendue : sélectionner `moteur.xmi` **et** `moteur-attendu.xmi` →
   clic droit → *Compare With > Each Other*.
   À vérifier (l'ordre ou la mise en forme des attributs peuvent différer, le contenu non) :
   - 5 `referentiels` : `DOMAINES_MTN`, `DOMAINES_ORANGE`, `DOMAINES_AFRILAND`, `MOTS_MOTSSENSIBLES`,
     `EXTENSIONS_EXTENSIONABUSEE_1` ;
   - 8 `classes`, avec `niveau="CRITIQUE"`, `action="BLOQUER"`, etc. (en majuscules) ;
   - `arguments="SourceListe.PHISHTANK"` dans `ListeNoireConnue`.

**Point de contrôle 7** : `moteur.xmi` a le même contenu que `moteur-attendu.xmi`.

---

## Étape 8 — Générateur Acceleo (PSM → Java)

### 8.1 Compilation du gabarit

1. Ouvrir `cm.enspd.phishguard.gen/src/cm/enspd/phishguard/gen/main/generate.mtl`. Aucune erreur ne doit
   être signalée.
2. Le builder Acceleo crée **`Generate.java`** à côté de `generate.mtl` (module marqué `@main`).
   S'il n'apparaît pas : *Project > Clean…* sur ce projet.

> Si la ligne `[module generate('http://enspd.cm/phishguard/moteur')]` est en erreur (métamodèle introuvable) :
> copier `moteur.ecore` dans le projet `cm.enspd.phishguard.gen` (ex. dossier `model/`), refaire un *Clean*,
> et envoyer le message si l'erreur persiste.

### 8.2 Enregistrer le métamodèle PSM

`moteur.ecore` n'a pas de code EMF généré : le générateur doit le charger lui-même.
Dans `Generate.java`, trouver la méthode `registerPackages` :

1. Dans son commentaire Javadoc, remplacer `@generated` par `@generated NOT`
   (sinon Acceleo écrasera la modification).
2. Ajouter **à la fin** de la méthode :

```java
MetamodeleMoteur.enregistrer(resourceSet);
```

### 8.3 Lancer la génération

1. Clic droit sur `Generate.java` → *Run As > Run Configurations… > Acceleo Application* → nouvelle
   configuration :

| Champ | Valeur |
|---|---|
| Project | `cm.enspd.phishguard.gen` |
| Main class | `cm.enspd.phishguard.gen.main.Generate` |
| Model | `/cm.enspd.phishguard.transfo/models/moteur.xmi` |
| Target | `/phishguard-engine/src-gen` |
| Runner | `Java Application` |

2. *Run*.
3. *F5* sur `phishguard-engine`.
4. Vérifier avec Git que le code généré est **identique** à celui du dépôt :

```bash
git status phishguard-idm/phishguard-engine/src-gen
```

Aucune modification attendue (ou seulement des espaces/fins de ligne). Pour voir le détail :

```bash
git diff --stat phishguard-idm/phishguard-engine/src-gen
```

> `Métamodèle PSM introuvable` → le répertoire de travail du lancement n'est pas le projet `gen`.
> Onglet *Arguments* → *VM arguments* :
> `-Dphishguard.moteur.ecore=${workspace_loc:cm.enspd.phishguard.transfo}/metamodels/moteur.ecore`

**Point de contrôle 8** : `src-gen` est régénéré, identique au dépôt, et `phishguard-engine` compile.

---

## Étape 9 — Lancer la plateforme

1. `phishguard-engine` → `src/cm/enspd/phishguard/app/Demo.java` → *Run As > Java Application*.
   Console : 9 URL analysées, par ex. `mtn-momo-bonus.xyz -> DANGEREUX score 100 BLOQUER`.
2. `ServeurAnalyse.java` → *Run As > Java Application* (port 8080 par défaut), puis ouvrir
   `http://localhost:8080` dans un navigateur ; tester une URL et un message collé.
   Arrêter avec le carré rouge de la *Console*.

**Point de contrôle 9** : la démo affiche les verdicts et la page web répond.

---

## Étape 10 — Démonstration complète : ajouter une règle sans écrire de Java

C'est la preuve que **le même modèle traverse toute la chaîne**.

1. Dans `exemples/politique-cameroun.phg`, ajouter avant la dernière accolade :

```
    regle PaiementUrgent {
        description "Faux paiement urgent dans un lien"
        si toutes {
            url_contient MotsSensibles
            extension_parmi [".xyz", ".top"]
            sans_https
        }
        alors score 40 niveau elevee action alerter
    }
```

2. Étape 6 (`Phg2Xmi`) → étape 7 (ATL) → étape 8.3 (Acceleo).
3. *F5* : une nouvelle classe `PaiementUrgentRegle.java` apparaît dans `src-gen`, et
   `ProtectionCamerounMoteur` contient `enregistrer(new PaiementUrgentRegle());`.
4. Relancer `Demo` : `PaiementUrgent` peut se déclencher (ex. sur une URL `http://…xyz/…login`).
5. **Annuler** cette règle de démonstration avant de committer (ou la garder si tu veux qu'elle fasse
   partie de la politique : dans ce cas, mettre aussi à jour `moteur-attendu.xmi` et la documentation).

**Point de contrôle 10** : la nouvelle règle est générée et active sans une ligne de Java écrite à la main.

---

## Étape 11 — Enregistrer le travail dans Git

Les nouveaux projets Xtext et le code EMF généré doivent rejoindre le dépôt.

```bash
git status
```

Vérifier que n'apparaissent **pas** : `bin/`, `xtend-gen/`, `.metadata/`, `moteur.xmi` (ignorés par
`.gitignore`). Puis :

```bash
git add phishguard-idm
```

```bash
git commit -m "feat(idm): projets Xtext générés et code EMF du métamodèle"
```

```bash
git push origin develop
```

**Point de contrôle 11** : `git status` est propre et le push sur `develop` a réussi.

---

## Récapitulatif des livrables vérifiés

| Étape du cours | Preuve obtenue |
|---|---|
| Ecore + OCL | code EMF généré, 11 contraintes actives (éditeur, `Phg2Xmi`) |
| Xtext | éditeur avec coloration, complétion, erreurs OCL |
| ATL | `moteur.xmi` identique à `moteur-attendu.xmi` |
| Acceleo | `src-gen` régénéré, identique, compilable |
| Cohérence de la chaîne | règle ajoutée dans le `.phg` → classe Java active |
