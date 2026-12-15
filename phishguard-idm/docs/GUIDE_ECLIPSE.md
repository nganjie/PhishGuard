# Guide pas à pas : exécuter la chaîne IDM PhishGuard dans Eclipse

De la récupération du dépôt jusqu'à la plateforme qui tourne avec le code généré.

```
.phg (DSL Xtext) ──Phg2Xmi──► politique-cameroun.xmi (PIM, OCL)
      ──ATL──► moteur.xmi (PSM) ──Acceleo──► phishguard-engine/src-gen ──► Demo / ServeurAnalyse
```

Chaque étape se termine par un **point de contrôle**. Ne passe à l'étape suivante que s'il est vert ;
sinon, note le message d'erreur **exact** (vue *Problems* ou *Console*) et cherche-le dans
l'[annexe B — Dépannage](#annexe-b--dépannage).

> **État du dépôt.** La chaîne a été exécutée de bout en bout dans Eclipse : les projets Xtext
> (`cm.enspd.phishguard.dsl`, `.dsl.ide`, `.dsl.ui`), le code EMF du métamodèle, le lanceur Acceleo
> `Generate.java` et la copie `cm.enspd.phishguard.gen/model/moteur.ecore` sont **déjà dans Git**.
> Sur une nouvelle machine, il suffit donc d'installer Eclipse, d'importer les projets et de lancer la chaîne.
> La création initiale des projets Xtext est conservée en [annexe A](#annexe-a--recréer-les-projets-xtext-depuis-zéro).

Durée : environ 45 min sur une machine neuve (installation comprise), 5 min pour rejouer la chaîne ensuite
(voir l'[annexe C](#annexe-c--démonstration-en-5-minutes-soutenance)).

---

## Les trois règles à retenir

1. **Java : JDK 17 pour compiler, JDK 21 pour lancer.** Les environnements d'exécution JavaSE-11 et
   JavaSE-17 sont associés au JDK 17 ; **chaque configuration de lancement** (MWE2, Eclipse Application,
   Phg2Xmi, ATL, Acceleo, Demo, ServeurAnalyse) utilise le **JDK 21** (onglet *JRE*, ou *Main > Runtime JRE*).
   Certains composants récents d'Eclipse (MWE2, Xtext) sont compilés pour Java 21 et refusent de tourner
   sous Java 11.
2. **Les projets restent dans le dépôt**, frères dans `PhishGuard/phishguard-idm/`, jamais copiés dans le
   workspace : les chemins relatifs entre projets en dépendent.
3. **Toujours choisir la configuration à lancer** avec la flèche ▾ à côté du bouton vert ▶ : le bouton
   seul relance la *dernière* configuration utilisée (souvent l'Eclipse d'exécution).

---

## Étape 0 — Installer Eclipse et Java

### 0.1 Composants Eclipse

Il faut **Eclipse Modeling Tools** avec les composants suivants.

| Composant | Comment vérifier qu'il est installé |
|---|---|
| EMF + Ecore Tools | *File > New > Other…* → dossier **Eclipse Modeling Framework** présent |
| OCL (Pivot) | clic droit sur un `.ecore` → *Open With* → **OCLinEcore Editor** présent |
| Xtext | *File > New > Other…* → dossier **Xtext** → *Xtext Project* |
| ATL | *File > New > Other…* → dossier **ATL** → *ATL Project* |
| **Acceleo 3** | *File > New > Other…* → dossier **Acceleo Model to Text** → *Acceleo Project* |

> Le gabarit est écrit en **Acceleo 3** (`[module …]`, `[template …]`). Acceleo 4 (syntaxe AQL) ne le
> comprendra pas. Site d'installation d'Acceleo 3 :
> `https://download.eclipse.org/acceleo/updates/releases/3.7/`.

**Installer OCL depuis le site de la même version qu'Eclipse**, jamais depuis un ancien site OCL :
1. Noter la version d'Eclipse : *Help > About Eclipse IDE* (ex. `2023-06`).
2. *Help > Install New Software…* → *Work with* : `https://download.eclipse.org/releases/2023-06`
   (remplacer par ta version) → cocher *Show only the latest versions* → filtre `OCL` →
   **OCL Examples and Editors SDK** → *Finish* → redémarrer.
3. Si un ancien site OCL a été ajouté à la main, le désactiver : *Window > Preferences > Install/Update >
   Available Software Sites*.

> Mélanger les versions provoque par exemple : `requires 'java.package; org.apache.commons.lang 0.0.0' but
> it could not be found` (OCL 6.17 de 2022 dans un Eclipse plus récent).

### 0.2 Java : deux JDK

1. Installer **Temurin JDK 17** et **JDK 21** (adoptium.net → *Other platforms and versions* → Windows, x64,
   **JDK**, `.msi`).
2. *Window > Preferences > Java > Installed JREs* → *Add… > Standard VM* → *Directory…* → dossier du JDK
   (ex. `C:\Program Files\Eclipse Adoptium\jdk-17…`, **pas** son sous-dossier `bin`). Ajouter les deux JDK.
   Cocher le **JDK 17** comme JDK par défaut.
3. *Installed JREs > Execution Environments* :
   - **JavaSE-17** → cocher `jdk-17` ;
   - **JavaSE-11** → cocher **`jdk-17`** (pas un JDK 11, trop ancien pour faire tourner Eclipse).

> Un Eclipse de 2023 ne connaît pas encore JavaSE-21 dans cette liste : c'est pour cela qu'on associe les
> environnements au JDK 17 et qu'on choisit le JDK 21 directement dans les configurations de lancement.

**Point de contrôle 0** : les cinq composants sont présents, et JavaSE-11 comme JavaSE-17 affichent `jdk-17`.

---

## Étape 1 — Récupérer le dépôt (branche `develop`)

Dans Git Bash (ou l'invite de commandes), **hors** du dossier workspace d'Eclipse :

```bash
git clone https://github.com/nganjie/PhishGuard.git
```

```bash
cd PhishGuard
```

```bash
git checkout develop
```

Vérifier que les commits seront à ton nom (une seule fois par machine) :

```bash
git config user.name "NGANJIE NZATSI Thede Reinel"
```

Lancer Eclipse sur un **workspace vide** (ex. `E:\Eclipse workspace idm`), différent du dossier du dépôt.

**Point de contrôle 1** : `git branch` affiche `* develop`.

---

## Étape 2 — Importer les projets

1. *File > Import… > General > Existing Projects into Workspace* → *Next*.
2. *Select root directory* : `…\PhishGuard\phishguard-idm`.
3. Cocher les **7 projets** :
   `cm.enspd.phishguard.model`, `cm.enspd.phishguard.dsl`, `cm.enspd.phishguard.dsl.ide`,
   `cm.enspd.phishguard.dsl.ui`, `cm.enspd.phishguard.transfo`, `cm.enspd.phishguard.gen`,
   `phishguard-engine`.
4. **Décocher « Copy projects into workspace »**. *Finish*.
5. *Project > Clean… > Clean all projects*, attendre la fin de la compilation.

**Point de contrôle 2** : aucune erreur Java dans la vue *Problems*. Les seules erreurs tolérées sont
celles de l'éditeur `PhishGuardDsl.xtext` (voir l'encadré de l'étape 4).

---

## Étape 3 — Métamodèle PIM : contraintes OCL et code EMF

### 3.1 Vérifier les contraintes OCL

1. Ouvrir `cm.enspd.phishguard.model/model/phishguard.ecore` avec *Open With > OCLinEcore Editor*.
2. Les 11 contraintes apparaissent en texte (`invariant seuilsCoherents: …`), **sans croix rouge**.
3. Fermer **sans enregistrer** (l'éditeur OCLinEcore peut reformater le fichier).

### 3.2 (Re)générer le code EMF

Le code EMF est déjà dans `src-gen`. Le régénérer seulement si `phishguard.ecore` a changé :
1. Clic droit sur `model/phishguard.genmodel` → *Open With* → **EMF Generator**
   (il faut voir une **arborescence**, pas des balises XML).
2. Clic droit sur la racine **Phishguard** → *Generate Model Code*.
3. `src-gen` contient les paquetages `cm.enspd.phishguard`, `.impl` et `.util`
   (dont `PhishguardValidator.java`, qui appelle les contraintes OCL).

**Point de contrôle 3** : le projet `cm.enspd.phishguard.model` n'a aucune erreur.

---

## Étape 4 — DSL Xtext

L'infrastructure Xtext est déjà générée. Relancer le workflow **seulement si la grammaire
`PhishGuardDsl.xtext` a changé** :

1. *Run > Run Configurations… > Mwe2 Launch* → `Generate PhishGuardDsl (phg) Language Infrastructure`
   (fournie dans `cm.enspd.phishguard.dsl/.launch/`).
2. Onglet **JRE** → *Alternate JRE* → **jdk-21**. *Apply*, *Run*.
3. Si la console demande de télécharger le générateur ANTLR (`(y/n)`), taper `y` puis Entrée
   (le `.jar` téléchargé est ignoré par Git).
4. Fin attendue : `Done.` sans `ERROR`. Puis *Project > Clean… > Clean all projects*.

Points clés de la configuration (déjà en place dans le dépôt) :
- dans `GeneratePhishGuardDsl.mwe2`, la ligne qui importe le métamodèle au lieu d'en créer un :
  `referencedResource = "platform:/resource/cm.enspd.phishguard.model/model/phishguard.genmodel"` ;
- dans le `MANIFEST.MF` du projet DSL : `com.google.guava;bundle-version="31.0.0"` **en premier**,
  `cm.enspd.phishguard.model`, `org.eclipse.ocl.pivot`, `org.eclipse.ocl.xtext.essentialocl` et
  `jakarta.inject.jakarta.inject-api`.

> **Erreurs résiduelles dans l'éditeur `PhishGuardDsl.xtext`** (`Couldn't resolve reference to EPackage
> 'http://enspd.cm/phishguard'`, `Couldn't resolve reference to EClassifier …`) : elles ne bloquent rien,
> la génération, `Phg2Xmi` et l'éditeur DSL fonctionnent. Essayer *File > Restart* puis *Clean all*.
> Si elles persistent, **ne pas modifier la grammaire ni le MWE2** pour les faire disparaître.

**Point de contrôle 4** : les 3 projets `cm.enspd.phishguard.dsl*` n'ont aucune erreur Java.

---

## Étape 5 — Tester l'éditeur DSL (Eclipse d'exécution)

1. *Run > Run Configurations… > Eclipse Application* → `Launch Runtime Eclipse`
   (ou clic droit sur `cm.enspd.phishguard.dsl.ui` → *Run As > Eclipse Application*).
2. Onglet **Main** → *Java Runtime Environment* → *Runtime JRE* → **jdk-21** ;
   onglet **Plug-ins** → *Launch with* : « all workspace and enabled target plug-ins ». *Run*.
3. Une **seconde fenêtre** s'ouvre ; son titre contient `runtime-EclipseApplication`. Elle a son propre
   workspace, vide : elle ne voit pas les fichiers du dépôt.
4. Dans cette fenêtre : *File > New > Project… > General > Project* → nom `essai-dsl`.
5. Glisser `phishguard-idm\exemples\politique-cameroun.phg` depuis l'explorateur Windows sur `essai-dsl`
   → choisir **Copy files** (le fichier du dépôt n'est ainsi jamais modifié).
6. Double-cliquer sur le fichier. Si Eclipse propose de « convertir en projet Xtext », répondre **Yes**.
   S'il s'ouvre sans couleurs : clic droit → *Open With > PhishGuardDsl Editor*.
7. Vérifier :
   - coloration des mots-clés (`politique`, `regle`, `si`, `alors`…) ;
   - complétion avec *Ctrl+Espace* après `imite ` → `MTN`, `Orange`, `Afriland` ;
   - **OCL en direct** : `score 60` → `score 150` dans `ImitationMobileMoney` → erreur
     *« The 'scoreValide' constraint is violated »* ; `action bloquer` avec `niveau faible` →
     `blocageReserveAuxMenacesGraves`. Annuler ensuite (*Ctrl+Z*, *Ctrl+S*).
8. Captures d'écran, puis fermer la seconde fenêtre (*File > Exit*).

> Une fenêtre *« Editors available on the Marketplace »* pour `*.phg` signifie que tu es dans le premier
> Eclipse, ou que les plug-ins du DSL n'ont pas pu se charger (souvent : lancé avec Java 11) → *Cancel*,
> puis vérifier le point 2.

**Point de contrôle 5** : coloration, complétion et erreurs OCL fonctionnent.

---

## Étape 6 — Du texte `.phg` au modèle XMI (`Phg2Xmi`)

`Phg2Xmi` est un **programme Java** (*Java Application*), pas une *Eclipse Application* : il n'ouvre
aucune fenêtre, son résultat s'affiche dans la *Console* du premier Eclipse.

### 6.1 Créer la configuration

1. Ouvrir `cm.enspd.phishguard.dsl/src/cm/enspd/phishguard/dsl/Phg2Xmi.java`, clic droit **dans le code**
   → *Run As > Java Application*. La console affiche `Usage : Phg2Xmi <entree.phg> <sortie.xmi>` :
   c'est normal, il manque les arguments.
2. *Run > Run Configurations… > Java Application > Phg2Xmi* :
   - onglet **Arguments**, zone **Program arguments** (pas *VM arguments*), sur une ligne,
     **avec les guillemets** (le chemin du dépôt peut contenir des espaces, ex. `E:\projet pro`) :

     ```
     "${workspace_loc:cm.enspd.phishguard.dsl}/../exemples/politique-cameroun.phg" "${workspace_loc:cm.enspd.phishguard.transfo}/models/politique-cameroun.xmi"
     ```

   - onglet **JRE** → **jdk-21** ;
   - onglet **Common** → *Encoding* → *Other* → **UTF-8** (sinon les accents s'affichent `Mod�le`).
3. *Apply*, *Run*.

### 6.2 Résultat attendu

Les lignes `WARNING: Using incubator modules` et `SLF4J(W): No SLF4J providers…` sont de simples
avertissements. La ligne qui compte :

```
Modèle valide (syntaxe + OCL), écrit : …/models/politique-cameroun.xmi
```

*F5* sur `cm.enspd.phishguard.transfo` : le XMI est mis à jour (sa mise en forme peut différer de la
version du dépôt ; le contenu est équivalent).

### 6.3 Test de refus (à montrer en soutenance)

1. Copier `politique-cameroun.phg` en `politique-invalide.phg` (même dossier) et y mettre `score 150`.
2. Dupliquer la configuration (`Phg2Xmi-invalide`) en remplaçant les deux noms de fichiers.
3. *Run* → `Contrainte violée : … scoreValide …`, et **aucun** fichier `politique-invalide.xmi` écrit.

**Point de contrôle 6** : le XMI est produit, et un `.phg` invalide est refusé.

---

## Étape 7 — Transformation ATL (PIM → PSM)

1. `Politique2Moteur.atl` doit être compilé en `Politique2Moteur.asm` (builder ATL ; le `.asm` est ignoré
   par Git). Sinon : *Project > Clean…* sur `cm.enspd.phishguard.transfo`.
2. ▾ → **Politique2Moteur** (ou clic droit sur `Politique2Moteur.launch` → *Run As > Politique2Moteur*).
   La configuration contient déjà : IN = `models/politique-cameroun.xmi`, OUT = `models/moteur.xmi`,
   PG = `phishguard.ecore`, MT = `metamodels/moteur.ecore`. Si un onglet *JRE* existe : **jdk-21**.
3. *F5* : `models/moteur.xmi` apparaît (fichier de travail, ignoré par Git).
4. Sélectionner `moteur.xmi` **et** `moteur-attendu.xmi` → clic droit → *Compare With > Each Other*.
   Le contenu doit être identique :
   - 5 `referentiels` : `DOMAINES_MTN`, `DOMAINES_ORANGE`, `DOMAINES_AFRILAND`, `MOTS_MOTSSENSIBLES`,
     `EXTENSIONS_EXTENSIONABUSEE_1` ;
   - 8 `classes`, avec `niveau="CRITIQUE"`, `action="BLOQUER"`, etc. (en majuscules) ;
   - `arguments="SourceListe.PHISHTANK"` dans `ListeNoireConnue`.

**Point de contrôle 7** : `moteur.xmi` a le même contenu que `moteur-attendu.xmi`.

---

## Étape 8 — Générateur Acceleo (PSM → Java)

### 8.1 Ce qui est déjà en place

- `cm.enspd.phishguard.gen/model/moteur.ecore` : copie du PSM. Acceleo 3 ne résout un métamodèle du
  workspace que **dans son propre projet** ; sans cette copie, `generate.mtl` affiche *« The metamodel
  couldn't be resolved »* suivi de dizaines d'erreurs `Invalid Type` et `Unrecognized variable`.
  **Si `transfo/metamodels/moteur.ecore` change, recopier le fichier ici.**
- `Generate.java` : méthode `registerPackages` marquée `@generated NOT`, terminée par
  `MetamodeleMoteur.enregistrer(resourceSet);` (le PSM n'a pas de code EMF, il est chargé dynamiquement).
- `META-INF/MANIFEST.MF` : contient `com.google.guava` (sinon : `NoClassDefFoundError:
  com/google/common/base/Predicate` au lancement).

Ouvrir `generate.mtl` : aucune erreur ne doit apparaître.

### 8.2 Lancer la génération

*Run > Run Configurations… > Acceleo Application* → configuration (à créer la première fois) :

| Champ | Valeur |
|---|---|
| Project | `cm.enspd.phishguard.gen` |
| Main class | `cm.enspd.phishguard.gen.main.Generate` |
| Model | `/cm.enspd.phishguard.transfo/models/moteur.xmi` |
| Target | `/phishguard-engine/src-gen` |
| Runner | `Java Application` |
| Onglet *JRE* | **jdk-21** |
| Onglet *Common* | *Encoding* **UTF-8** |

*Run*, puis *F5* sur `phishguard-engine`.

Le même lancement exécute **deux gabarits** sur le même modèle :
- `generate.mtl` → le code Java (`src-gen/cm/enspd/phishguard/generated/`) ;
- `politiqueJson.mtl` (importé par `generate.mtl`) → la politique JSON
  `src-gen/politiques/ProtectionCameroun.json`, que le serveur peut recharger à chaud.

### 8.3 Vérifier

1. Dans l'explorateur Windows, les 10 fichiers de `src-gen\cm\enspd\phishguard\generated\` et le fichier
   `src-gen\politiques\ProtectionCameroun.json` ont la date et l'heure du lancement.
2. Le code régénéré est identique à celui du dépôt :

   ```bash
   git status phishguard-idm/phishguard-engine/src-gen
   ```

   Attendu : aucune modification. Si des fichiers apparaissent, vérifier qu'il ne s'agit que de fins de
   ligne (`git diff -w --stat phishguard-idm/phishguard-engine/src-gen` n'affiche alors rien).
   Pour le JSON, seule la mise en page peut différer (espaces, retours à la ligne) : c'est sans effet,
   le test de parité (8.4) lit le contenu, pas la mise en forme.

### 8.4 Test de parité Java / JSON

Les deux sorties d'Acceleo doivent produire **exactement** les mêmes verdicts.
`phishguard-engine` → `src/cm/enspd/phishguard/app/TestParite.java` → *Run As > Java Application*
(JRE **jdk-21**, *Encoding* UTF-8). Il compare le moteur Java généré et le moteur construit depuis le JSON
par `ChargeurPolitique`, sur le jeu `jeux/urls-reference.txt` (domaines fictifs ; chaque ligne commence par
son étiquette `PHISHING` ou `LEGITIME`, utilisée par le mode test de la plateforme). Fin attendue :

```
20 URL comparées, 8 règles sur 8 déclenchées au moins une fois.
PARITÉ OK : verdicts Java == verdicts JSON.
```

Une ligne `KO` signale une URL dont les verdicts diffèrent (le détail suit) ; le code de sortie vaut alors 1.

**Point de contrôle 8** : `src-gen` (Java + JSON) est régénéré, `phishguard-engine` compile et `TestParite`
affiche `PARITÉ OK`.

---

## Étape 9 — Lancer la plateforme

1. `phishguard-engine` → `src/cm/enspd/phishguard/app/Demo.java` → clic droit dans le code →
   *Run As > Java Application* (JRE **jdk-21**, *Encoding* UTF-8).
   Console : la politique `ProtectionCameroun` (8 règles) puis 9 URL analysées, par ex.
   `https://mtn-momo-bonus.xyz/login -> DANGEREUX score 100 BLOQUER`.
2. `ServeurAnalyse.java` → *Run As > Java Application*. Console :
   `PhishGuard - politique ProtectionCameroun (8 règles) sur http://localhost:8080`.
   Ouvrir `http://localhost:8080`, tester une URL fictive et un message collé contenant un lien.
   Pour faire tourner la plateforme sur la **politique JSON** au lieu du code Java : onglet *Arguments* →
   *VM arguments* : `-Dphishguard.politique=src-gen/politiques/ProtectionCameroun.json`.
3. **Arrêter le serveur avant de le relancer** : carré rouge de la *Console*. Sinon le second lancement
   échoue avec `java.net.BindException: Address already in use: bind` (voir l'annexe B).

**Point de contrôle 9** : la démo affiche les verdicts et la page web répond.

---

## Étape 10 — Démonstration complète : ajouter une règle sans écrire de Java

C'est la preuve que **le même modèle traverse toute la chaîne**.

1. Dans `exemples/politique-cameroun.phg`, ajouter avant la **dernière** accolade, puis enregistrer en UTF-8 :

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

   En soutenance, taper d'abord cette règle dans l'éditeur de l'étape 5 (coloration, complétion, OCL),
   puis la reporter dans le fichier du dépôt.
2. ▾ → **Phg2Xmi**, puis ▾ → **Politique2Moteur**, puis ▾ → la configuration **Acceleo**. *F5*.
3. Constater :
   - une nouvelle classe `PaiementUrgentRegle.java` dans `src-gen` ;
   - `ProtectionCamerounMoteur` contient `enregistrer(new PaiementUrgentRegle());` (9 règles) ;
   - `Referentiels` contient `EXTENSIONS_PAIEMENTURGENT_2` ;
   - `politiques/ProtectionCameroun.json` contient la règle `PaiementUrgent` (même modèle, second gabarit).
4. Relancer `ServeurAnalyse` (la console annonce **9 règles**) et tester `http://paiement-rapide.xyz/login` :
   `PaiementUrgent` figure parmi les règles déclenchées. Arrêter le serveur.

### 10.1 Revenir à la politique d'origine (obligatoire avant de committer)

Acceleo écrit et met à jour des fichiers mais **n'en supprime jamais**. Le plus simple est de restaurer
l'état du dépôt avec Git :

```bash
git restore phishguard-idm/exemples/politique-cameroun.phg phishguard-idm/cm.enspd.phishguard.transfo/models/politique-cameroun.xmi phishguard-idm/phishguard-engine/src-gen
```

Puis supprimer la classe ajoutée. Dans l'invite de commandes Windows :

```bash
del phishguard-idm\phishguard-engine\src-gen\cm\enspd\phishguard\generated\PaiementUrgentRegle.java
```

(dans Git Bash : `rm` avec des `/` à la place de `del` et des `\`). *F5* dans Eclipse.

**Point de contrôle 10** : la règle est générée et active sans une ligne de Java écrite à la main, puis
`git status` ne montre plus aucune trace de `PaiementUrgent`.

---

## Étape 11 — Enregistrer le travail dans Git

1. Vérifier l'identité : `git config user.name` doit afficher ton nom.
2. `git status`, puis contrôler la liste **avant** d'ajouter quoi que ce soit.

| À committer | À ne jamais committer |
|---|---|
| sources (`.xtext`, `.atl`, `.mtl`, `.ecore`, `.phg`, `.java`) | `bin/`, `xtend-gen/`, `.metadata/` (ignorés) |
| `src-gen/` des projets modèle, DSL et moteur | `models/moteur.xmi`, `*.asm` (ignorés) |
| `.project`, `.classpath`, `META-INF/`, `build.properties`, `.launch` | `.antlr-generator-*.jar` (ignoré) |
| captures dans `docs/captures/` | copies temporaires (`*.phg.txt`, `dsl-reference/`…) |

> Avant de committer un `.launch` modifié par Eclipse, vérifier qu'il ne contient aucun chemin propre à
> la machine : `findstr /n /i /c:"E:" chemin\du\fichier.launch` ne doit rien afficher.

3. Ajouter, committer, pousser (sur `develop` uniquement) :

   ```bash
   git add phishguard-idm
   ```

   ```bash
   git commit -m "feat(idm): …"
   ```

   ```bash
   git push origin develop
   ```

**Point de contrôle 11** : `git status` est propre et `git log -1 --format="%h %an | %s"` montre ton nom.

---

## Annexe A — Recréer les projets Xtext depuis zéro

À utiliser seulement si les projets `cm.enspd.phishguard.dsl*` sont perdus ou si une nouvelle version
d'Xtext les rend incompatibles.

1. Renommer `phishguard-idm/cm.enspd.phishguard.dsl` en `dsl-reference` (explorateur Windows), et supprimer
   les projets `.dsl.ide` et `.dsl.ui` du workspace.
2. *File > New > Project… > Xtext > Xtext Project* :

   | Champ | Valeur |
   |---|---|
   | Project name | `cm.enspd.phishguard.dsl` |
   | Language name | `cm.enspd.phishguard.dsl.PhishGuardDsl` |
   | Language extensions | `phg` |
   | Use default location | **décoché** |
   | Location | `…\PhishGuard\phishguard-idm` (le dossier **parent**) |

   Page suivante : *Eclipse Plugin* et *Generic IDE Support* cochés ; *Testing Support* décoché ;
   *Preferred Build System* **None** ; *Source Layout* **Plain**. *Finish*.
3. Copier depuis `dsl-reference/src/cm/enspd/phishguard/dsl/` : `PhishGuardDsl.xtext` (remplace celui de
   l'assistant) et `Phg2Xmi.java`. Garder le `.mwe2` de l'assistant et y ajouter, dans
   `language = StandardLanguage { … }` :

   ```
   referencedResource = "platform:/resource/cm.enspd.phishguard.model/model/phishguard.genmodel"
   ```

4. `MANIFEST.MF` du projet DSL, onglet texte, `Require-Bundle` : ajouter
   `com.google.guava;bundle-version="31.0.0"` **en premier**, puis `cm.enspd.phishguard.model`,
   `org.eclipse.ocl.pivot`, `org.eclipse.ocl.xtext.essentialocl`, `jakarta.inject.jakarta.inject-api`
   (virgule en fin de ligne, espace en début de ligne suivante). Si `org.eclipse.ocl.pivot` n'apparaît pas
   dans *Add…*, il est déjà fourni par le projet modèle (réexport) : ne pas prendre `.pivot.ui` ni `.pivot.uml`.
5. Lancer le MWE2 avec **jdk-21** (étape 4), *Clean all*, puis supprimer `dsl-reference`.

---

## Annexe B — Dépannage

| Message | Cause | Solution |
|---|---|---|
| `requires 'java.package; org.apache.commons.lang'` à l'installation d'OCL | Version d'OCL trop ancienne pour cet Eclipse | Installer OCL depuis le site de la version d'Eclipse (0.1) |
| Le `.genmodel` s'ouvre en XML | Mauvais éditeur | *Open With > EMF Generator* |
| `Build path specifies execution environment JavaSE-11/17. There are no compatible JREs` | Aucun JDK associé aux environnements | 0.2 : déclarer le JDK 17 et l'associer à JavaSE-11 et JavaSE-17 |
| `UnsupportedClassVersionError … class file version 65.0 … up to 55.0` | Lancement sous Java 11 | Configuration → onglet *JRE* → **jdk-21** |
| Log OSGi `osgi.ee … version=17` puis `Unable to acquire application service` | Eclipse d'exécution lancé sous Java 11 | *Main > Runtime JRE* → **jdk-21** |
| MWE2 : `NoClassDefFoundError: jakarta/inject/Provider` | Bundle manquant | `jakarta.inject.jakarta.inject-api` dans le MANIFEST du DSL |
| MWE2 : `NoSuchMethodError … ImmutableMap$Builder.buildOrThrow()` | Ancienne version de Guava choisie | `com.google.guava;bundle-version="31.0.0"` en premier dans le MANIFEST du DSL |
| *Errors exist in required projects* avant le MWE2 | Le DSL n'est pas encore généré | *Proceed* : c'est normal avant la première génération |
| *Workspace Cannot Be Locked* | Une Eclipse d'exécution tourne déjà (souvent relancée par ▶) | *Cancel*, fermer la seconde fenêtre ou terminer les `javaw.exe` restants ; en dernier recours supprimer `runtime-EclipseApplication\.metadata\.lock` |
| *Editors available on the Marketplace* pour `*.phg` | Mauvaise fenêtre, ou plug-ins DSL non chargés | *Cancel* ; voir étape 5 |
| `Phg2Xmi` ouvre une seconde fenêtre Eclipse | Configuration créée en *Eclipse Application* | La supprimer ; *Run As > Java Application* depuis l'éditeur |
| `Usage : Phg2Xmi <entree.phg> <sortie.xmi>` | Arguments absents | 6.1 : *Program arguments*, avec guillemets |
| `Unresolved proxy http://enspd.cm/phishguard#//PolitiqueDetection` | Métamodèle non enregistré hors IDE | Corrigé dans `Phg2Xmi` (enregistre `PhishguardPackage`) : faire `git pull` |
| `Unable to find delegate` | Délégués OCL non initialisés | Corrigé dans `Phg2Xmi` (`initialiserOcl`) |
| Accents `Mod�le` dans la console | Encodage de la console | Onglet *Common* → *Encoding* UTF-8 |
| `generate.mtl` : *The metamodel couldn't be resolved* | `moteur.ecore` absent du projet gen | Copier `transfo/metamodels/moteur.ecore` dans `cm.enspd.phishguard.gen/model/`, *Clean* |
| Acceleo : `NoClassDefFoundError: com/google/common/base/Predicate` | Guava absent du générateur | `com.google.guava` dans le MANIFEST du projet gen |
| Acceleo : `Métamodèle PSM introuvable` | Répertoire de travail différent du projet gen | *VM arguments* : `-Dphishguard.moteur.ecore="${workspace_loc:cm.enspd.phishguard.transfo}/metamodels/moteur.ecore"` |
| `BindException: Address already in use: bind` | Un `ServeurAnalyse` tourne déjà sur le port 8080 | Carré rouge sur l'ancienne console ; sinon `netstat -ano \| findstr :8080` puis `taskkill /PID <pid> /F` (vérifier que c'est `java.exe`) |
| `'rm' n'est pas reconnu…` | Commande Git Bash tapée dans l'invite Windows | `del` (fichier), `rmdir /s /q` (dossier), `type` (au lieu de `cat`) |

---

## Annexe C — Démonstration en 5 minutes (soutenance)

Avec la plateforme web (proposition, revue, test, activation à chaud), suivre plutôt
[PARCOURS_REGLE.md](PARCOURS_REGLE.md).

Préparer avant : Eclipse ouvert, les configurations Phg2Xmi, Politique2Moteur, Acceleo et ServeurAnalyse
déjà créées (JDK 21), `git status` propre.

1. **Ecore + OCL** (30 s) : `phishguard.ecore` dans l'éditeur OCLinEcore, montrer 2 ou 3 contraintes.
2. **Xtext** (1 min) : Eclipse d'exécution, `politique-cameroun.phg` : coloration, *Ctrl+Espace*,
   `score 150` → erreur `scoreValide`.
3. **Ajouter la règle `PaiementUrgent`** (étape 10) dans le `.phg` du dépôt.
4. **Chaîne** (1 min 30) : ▾ Phg2Xmi → ▾ Politique2Moteur → ▾ Acceleo → *F5* : nouvelle classe
   `PaiementUrgentRegle.java`, `git status` montre ce que la chaîne a produit.
5. **Plateforme** (1 min) : `ServeurAnalyse` (9 règles), `http://paiement-rapide.xyz/login` → la règle se
   déclenche.
6. **Refus OCL hors IDE** (30 s) : configuration `Phg2Xmi-invalide` → `Contrainte violée`, aucun XMI.
7. Après la soutenance : étape 10.1 pour revenir à l'état du dépôt.

---

## Récapitulatif des livrables vérifiés

| Étape du cours | Preuve obtenue |
|---|---|
| Ecore + OCL | code EMF généré, 11 contraintes actives (éditeur, `Phg2Xmi`) |
| Xtext | éditeur avec coloration, complétion, erreurs OCL |
| ATL | `moteur.xmi` identique à `moteur-attendu.xmi` |
| Acceleo | `src-gen` régénéré, identique, compilable ; politique JSON équivalente (`TestParite`) |
| Cohérence de la chaîne | règle ajoutée dans le `.phg` → classe Java active |
