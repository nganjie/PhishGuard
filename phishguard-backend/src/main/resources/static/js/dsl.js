// Éditeur Monaco pour le DSL PhishGuard : coloration, complétion et erreurs en direct (F-06, F-15).
import { post, get } from './api.js';

const VS = '/webjars/monaco-editor/min/vs';
const LANGUE = 'phishguard';

const MOTS_STRUCTURE = ['politique', 'seuils', 'suspect', 'dangereux', 'marque', 'domaines', 'mots', 'regle', 'desactivee',
  'description', 'si', 'alors', 'score', 'niveau', 'action', 'toutes', 'au_moins_une', 'distance', 'jours'];
const CONDITIONS = ['imite', 'domaine_recent', 'extension_parmi', 'url_contient', 'sans_https', 'hote_ip', 'url_longueur',
  'lien_raccourci', 'liste_noire'];
const VALEURS = ['faible', 'moyenne', 'elevee', 'critique', 'journaliser', 'alerter', 'bloquer',
  'phishtank', 'openphish', 'urlhaus', 'interne'];

let chargement = null;

/** Charge Monaco une seule fois (servi par l'application, aucun CDN) et déclare la langue. */
export function chargerMonaco() {
  if (chargement) return chargement;
  chargement = new Promise((resoudre, rejeter) => {
    const script = document.createElement('script');
    script.src = `${VS}/loader.js`;
    script.onerror = () => rejeter(new Error("Impossible de charger l'éditeur Monaco"));
    script.onload = () => {
      window.require.config({ paths: { vs: VS } });
      window.require(['vs/editor/editor.main'], () => { declarerLangue(window.monaco); resoudre(window.monaco); }, rejeter);
    };
    document.head.append(script);
  });
  return chargement;
}

function declarerLangue(monaco) {
  monaco.languages.register({ id: LANGUE, extensions: ['.phg'] });
  monaco.languages.setMonarchTokensProvider(LANGUE, {
    structure: MOTS_STRUCTURE, conditions: CONDITIONS, valeurs: VALEURS,
    tokenizer: {
      root: [
        [/\^[a-zA-Z_]\w*/, 'identifier'],
        [/[a-zA-Z_]\w*/, { cases: { '@structure': 'keyword', '@conditions': 'type', '@valeurs': 'constant', '@default': 'identifier' } }],
        [/\d+/, 'number'],
        [/"([^"\\]|\\.)*"/, 'string'], [/'([^'\\]|\\.)*'/, 'string'],
        [/"([^"\\]|\\.)*$/, 'string.invalid'],
        [/\/\/.*$/, 'comment'], [/\/\*/, 'comment', '@commentaire'],
        [/[{}[\]]/, '@brackets'], [/[=,>]/, 'delimiter'],
      ],
      commentaire: [[/[^*/]+/, 'comment'], [/\*\//, 'comment', '@pop'], [/[*/]/, 'comment']],
    },
  });
  monaco.languages.setLanguageConfiguration(LANGUE, {
    comments: { lineComment: '//', blockComment: ['/*', '*/'] },
    brackets: [['{', '}'], ['[', ']']],
    autoClosingPairs: [{ open: '{', close: '}' }, { open: '[', close: ']' }, { open: '"', close: '"', notIn: ['string'] }],
  });
  monaco.editor.defineTheme('phishguard', {
    base: 'vs', inherit: true,
    rules: [
      { token: 'keyword', foreground: '1d4ed8', fontStyle: 'bold' },
      { token: 'type', foreground: '7c3aed' },
      { token: 'constant', foreground: 'b45309' },
      { token: 'string', foreground: '15803d' },
      { token: 'number', foreground: 'be185d' },
      { token: 'comment', foreground: '6b7280', fontStyle: 'italic' },
    ],
    colors: {},
  });

  const S = monaco.languages.CompletionItemInsertTextRule.InsertAsSnippet;
  const K = monaco.languages.CompletionItemKind;
  monaco.languages.registerCompletionItemProvider(LANGUE, {
    provideCompletionItems: async (modele, position) => {
      const mot = modele.getWordUntilPosition(position);
      const plage = { startLineNumber: position.lineNumber, endLineNumber: position.lineNumber, startColumn: mot.startColumn, endColumn: mot.endColumn };
      const extraits = [
        ['regle', 'Nouvelle règle', 'regle ${1:NomDeLaRegle} {\n\tdescription "${2:Ce que la règle détecte}"\n\tsi ${3|toutes,au_moins_une|} {\n\t\t$0\n\t}\n\talors score ${4:40} niveau ${5|faible,moyenne,elevee,critique|} action ${6|journaliser,alerter,bloquer|}\n}'],
        ['marque', 'Marque à protéger', 'marque ${1:NOM} "${2:Libellé}" domaines "${3:exemple.cm}"'],
        ['mots', 'Liste de mots', 'mots ${1:MotsSuspects} = ["${2:login}", "${3:verify}"]'],
        ['imite', 'Imitation d\'une marque', 'imite ${1:MTN} distance ${2:2}'],
        ['domaine_recent', 'Domaine enregistré récemment', 'domaine_recent ${1:30} jours'],
        ['extension_parmi', 'Extension de domaine', 'extension_parmi [".${1:xyz}", ".${2:top}"]'],
        ['url_contient', 'Mots dans l\'URL', 'url_contient ${1:MotsSensibles}'],
        ['url_longueur', 'URL trop longue', 'url_longueur > ${1:100}'],
        ['liste_noire', 'Présent en liste noire', 'liste_noire ${1|interne,phishtank,openphish,urlhaus|}'],
      ].map(([label, detail, insertText]) => ({ label, detail, insertText, insertTextRules: S, kind: K.Snippet, range: plage }));
      const simples = [...MOTS_STRUCTURE, 'sans_https', 'hote_ip', 'lien_raccourci', ...VALEURS]
        .map(label => ({ label, insertText: label, kind: K.Keyword, range: plage }));
      const references = (await referentiels()).map(([label, detail]) => ({ label, detail, insertText: label, kind: K.Reference, range: plage }));
      return { suggestions: [...extraits, ...simples, ...references] };
    },
  });
}

let cacheReferentiels = null;

/** Marques et listes de mots de la politique active, proposées à la complétion. */
async function referentiels() {
  if (cacheReferentiels) return cacheReferentiels;
  try {
    const texte = (await get('/api/v1/politiques/active')).texteDsl || '';
    cacheReferentiels = [
      ...[...texte.matchAll(/^\s*marque\s+(\^?\w+)/gm)].map(m => [m[1].replace('^', ''), 'marque de la politique active']),
      ...[...texte.matchAll(/^\s*mots\s+(\^?\w+)/gm)].map(m => [m[1].replace('^', ''), 'liste de mots de la politique active']),
    ];
  } catch { cacheReferentiels = []; }
  return cacheReferentiels;
}

/**
 * Crée un éditeur. Si surDiagnostics est fourni, le texte est vérifié par le serveur 600 ms après chaque frappe
 * et les erreurs sont soulignées dans l'éditeur.
 */
export async function creerEditeur(conteneur, { valeur = '', lectureSeule = false, surDiagnostics } = {}) {
  const monaco = await chargerMonaco();
  const editeur = monaco.editor.create(conteneur, {
    value: valeur, language: LANGUE, theme: 'phishguard', readOnly: lectureSeule, automaticLayout: true,
    minimap: { enabled: false }, fontSize: 14, tabSize: 4, insertSpaces: true, scrollBeyondLastLine: false,
    renderLineHighlight: lectureSeule ? 'none' : 'line', wordWrap: 'on', fixedOverflowWidgets: true,
  });
  let minuterie = null;
  let numero = 0;
  const verifier = async () => {
    const n = ++numero;
    const texte = editeur.getValue();
    if (!texte.trim()) { monaco.editor.setModelMarkers(editeur.getModel(), LANGUE, []); surDiagnostics?.(null); return null; }
    try {
      const rapport = await post('/api/v1/propositions/syntaxe', { texteDsl: texte });
      if (n !== numero) return rapport;
      monaco.editor.setModelMarkers(editeur.getModel(), LANGUE, rapport.diagnostics.map(d => ({
        severity: d.gravite === 'ERREUR' ? monaco.MarkerSeverity.Error : monaco.MarkerSeverity.Warning,
        message: d.message, startLineNumber: d.ligne, startColumn: d.colonne,
        endLineNumber: d.ligne, endColumn: finDuMot(editeur, d.ligne, d.colonne),
      })));
      surDiagnostics?.(rapport);
      return rapport;
    } catch (e) { surDiagnostics?.(null, e); return null; }
  };
  if (surDiagnostics) {
    editeur.onDidChangeModelContent(() => { clearTimeout(minuterie); minuterie = setTimeout(verifier, 600); });
    if (valeur) verifier();
  }
  return {
    editeur,
    get valeur() { return editeur.getValue(); },
    set valeur(v) { editeur.setValue(v); },
    verifier,
    aller(ligne, colonne) { editeur.revealLineInCenter(ligne); editeur.setPosition({ lineNumber: ligne, column: colonne }); editeur.focus(); },
    detruire() { clearTimeout(minuterie); editeur.getModel()?.dispose(); editeur.dispose(); },
  };
}

function finDuMot(editeur, ligne, colonne) {
  const modele = editeur.getModel();
  if (ligne > modele.getLineCount()) return colonne + 1;
  const mot = modele.getWordAtPosition({ lineNumber: ligne, column: colonne });
  return mot ? mot.endColumn : Math.min(colonne + 1, modele.getLineMaxColumn(ligne));
}
