// Accès à l'API REST et session (jeton JWT conservé pour la durée de l'onglet).

const CLE = 'phishguard.session';

export class ErreurApi extends Error {
  constructor(statut, corps) {
    super(corps?.message || `Erreur ${statut}`);
    this.statut = statut;
    this.code = corps?.code;
    this.details = corps?.details || [];
  }
}

export const session = {
  lire() {
    try {
      const s = JSON.parse(sessionStorage.getItem(CLE));
      if (s && new Date(s.expireLe) > new Date()) return s;
    } catch { /* session absente ou illisible */ }
    sessionStorage.removeItem(CLE);
    return null;
  },
  ecrire(reponse) {
    sessionStorage.setItem(CLE, JSON.stringify({ jeton: reponse.jeton, expireLe: reponse.expireLe, utilisateur: reponse.utilisateur }));
  },
  effacer() { sessionStorage.removeItem(CLE); },
  get utilisateur() { return this.lire()?.utilisateur || null; },
  get jeton() { return this.lire()?.jeton || null; },
  estDeveloppeur() { return this.utilisateur?.role === 'DEVELOPPEUR'; },
  estAnalyste() { return this.utilisateur?.role === 'ANALYSTE'; },
};

/** Appel JSON ; corps : objet (JSON), chaîne (texte brut) ou FormData. */
export async function api(methode, chemin, corps, parametres) {
  const url = new URL(chemin, location.origin);
  if (parametres) {
    for (const [cle, valeur] of Object.entries(parametres)) {
      if (valeur !== undefined && valeur !== null && valeur !== '') url.searchParams.set(cle, valeur);
    }
  }
  const entetes = { Accept: 'application/json' };
  const jeton = session.jeton;
  if (jeton) entetes.Authorization = `Bearer ${jeton}`;
  let donnees;
  if (corps instanceof FormData) donnees = corps;
  else if (typeof corps === 'string') { donnees = corps; entetes['Content-Type'] = 'text/plain;charset=UTF-8'; }
  else if (corps !== undefined) { donnees = JSON.stringify(corps); entetes['Content-Type'] = 'application/json'; }

  let reponse;
  try {
    reponse = await fetch(url, { method: methode, headers: entetes, body: donnees });
  } catch {
    throw new ErreurApi(0, { message: 'Serveur injoignable : vérifiez votre connexion.' });
  }
  const texte = await reponse.text();
  let json = null;
  try { json = texte ? JSON.parse(texte) : null; } catch { json = null; }
  if (!reponse.ok) {
    if (reponse.status === 401 && jeton) {
      session.effacer();
      window.dispatchEvent(new CustomEvent('phishguard:deconnexion', { detail: 'Session expirée : reconnectez-vous.' }));
    }
    throw new ErreurApi(reponse.status, json);
  }
  return json;
}

export const get = (chemin, parametres) => api('GET', chemin, undefined, parametres);
export const post = (chemin, corps) => api('POST', chemin, corps);
export const put = (chemin, corps) => api('PUT', chemin, corps);
export const patch = (chemin, corps) => api('PATCH', chemin, corps);
