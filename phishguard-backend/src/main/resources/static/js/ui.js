// Petits outils d'affichage. Tout texte venant du serveur passe par h() : les URL analysées sont hostiles par nature.

export function h(valeur) {
  return String(valeur ?? '').replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
}

export const $ = (selecteur, racine = document) => racine.querySelector(selecteur);
export const $$ = (selecteur, racine = document) => [...racine.querySelectorAll(selecteur)];

const LIBELLES_VERDICT = { SUR: 'SÛR', SUSPECT: 'SUSPECT', DANGEREUX: 'DANGEREUX' };
const COULEURS_VERDICT = { SUR: 'var(--sur)', SUSPECT: 'var(--suspect)', DANGEREUX: 'var(--danger)' };
const LIBELLES_STATUT = {
  BROUILLON: 'Brouillon', SOUMISE: 'Soumise', EN_REVUE: 'En revue', VALIDEE: 'Validée',
  DEPLOYEE: 'Déployée', RETIREE: 'Retirée', REFUSEE: 'Refusée',
};
const LIBELLES_NIVEAU = { FAIBLE: 'faible', MOYENNE: 'moyenne', ELEVEE: 'élevée', CRITIQUE: 'critique' };

export const verdict = v => `<span class="verdict verdict-${h(v)}">${h(LIBELLES_VERDICT[v] || v)}</span>`;
export const statut = s => `<span class="statut statut-${h(s)}">${h(LIBELLES_STATUT[s] || s)}</span>`;
export const libelleStatut = s => LIBELLES_STATUT[s] || s;
export const niveau = n => LIBELLES_NIVEAU[n] || String(n || '').toLowerCase();

export function jauge(score, v) {
  return `<div class="score"><strong>${h(score)}</strong><span class="aide">/100</span>
    <div class="jauge" role="img" aria-label="Score ${h(score)} sur 100">
    <span style="width:${Math.max(0, Math.min(100, Number(score) || 0))}%;background:${COULEURS_VERDICT[v] || 'var(--discret)'}"></span></div></div>`;
}

const FORMAT_DATE = new Intl.DateTimeFormat('fr-FR', { dateStyle: 'short', timeStyle: 'medium', timeZone: 'Africa/Douala' });
export const date = d => (d ? FORMAT_DATE.format(new Date(d)) : '—');

export function toast(message, type = '') {
  const t = document.createElement('div');
  t.className = `toast ${type}`;
  t.textContent = message;
  $('#toasts').append(t);
  setTimeout(() => t.remove(), type === 'erreur' ? 7000 : 4000);
}

/** Message d'erreur lisible, avec les détails renvoyés par l'API. */
export function messageErreur(e) {
  if (e?.statut === 403) return 'Votre rôle ne permet pas cette action.';
  if (e?.statut === 429) return 'Trop de requêtes : patientez une minute.';
  const details = e?.details?.length ? ` — ${e.details.join(' ; ')}` : '';
  return (e?.message || 'Erreur inattendue') + details;
}

/** Désactive un bouton pendant une action asynchrone. */
export async function pendant(bouton, action) {
  const texte = bouton.textContent;
  bouton.disabled = true;
  bouton.textContent = '…';
  try { return await action(); } finally { bouton.disabled = false; bouton.textContent = texte; }
}

/** Carte de résultat d'une analyse (F-01, F-03). */
export function carteResultat(r) {
  const regles = r.regles?.length
    ? `<ul class="regles">${r.regles.map(d => `
        <li><div class="ligne espace"><strong>${h(d.regle)}</strong>
          <span class="aide">+${h(d.score)} · ${h(niveau(d.niveau))}${d.action ? ` · ${h(String(d.action).toLowerCase())}` : ''}</span></div>
          ${d.description ? `<div class="aide">${h(d.description)}</div>` : ''}
          ${d.raisons?.length ? `<ul class="raisons">${d.raisons.map(x => `<li>${h(x)}</li>`).join('')}</ul>` : ''}</li>`).join('')}</ul>`
    : '<p class="aide">Aucune règle déclenchée.</p>';
  return `<div class="carte resultat verdict-bord-${h(r.verdict)}">
    <div class="ligne espace"><div class="url etire">${h(r.url)}</div>${verdict(r.verdict)}</div>
    <div class="ligne espace" style="margin-top:.5rem">${jauge(r.score, r.verdict)}
      <span class="aide">Décision : <strong>${h(String(r.decision || '').toLowerCase())}</strong>
      ${r.dureeMs !== undefined ? ` · ${h(r.dureeMs)} ms` : ''}${r.versionPolitique ? ` · politique v${h(r.versionPolitique)}` : ''}</span></div>
    ${regles}</div>`;
}

/** Pagination commune aux listes (PageDto). */
export function pagination(page, auChangement) {
  const div = document.createElement('div');
  div.className = 'pagination';
  if (!page || page.totalPages <= 1) {
    div.textContent = page ? `${page.totalElements} élément(s)` : '';
    return div;
  }
  div.innerHTML = `<span>${page.totalElements} élément(s) · page ${page.page + 1} / ${page.totalPages}</span>
    <button class="secondaire" data-p="-1" ${page.page === 0 ? 'disabled' : ''}>Précédente</button>
    <button class="secondaire" data-p="1" ${page.page + 1 >= page.totalPages ? 'disabled' : ''}>Suivante</button>`;
  div.addEventListener('click', e => {
    const b = e.target.closest('button[data-p]');
    if (b) auChangement(page.page + Number(b.dataset.p));
  });
  return div;
}
