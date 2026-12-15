// Tableau de bord : alertes en direct (F-04, flux SSE) et historique filtrable (F-13).
import { get, session } from '../api.js';
import { $, h, verdict, jauge, date, pagination, messageErreur } from '../ui.js';

const MAX_ALERTES = 50;

export function afficher(contenu) {
  contenu.innerHTML = `
    <h1>Tableau de bord</h1>
    <p class="sous-titre">Les liens SUSPECT et DANGEREUX apparaissent ici dès leur analyse, sans recharger la page.</p>
    <div class="statistiques" id="stats"></div>
    <div class="grille" style="grid-template-columns:minmax(300px,1fr) minmax(300px,2fr)">
      <section class="carte">
        <div class="ligne espace"><h2>Alertes en direct</h2>
          <span class="aide"><span class="point" id="etat-flux"></span> <span id="libelle-flux">connexion…</span></span></div>
        <div class="flux" id="alertes"><p class="vide">En attente d'alertes…</p></div>
      </section>
      <section class="carte">
        <h2>Historique des analyses</h2>
        <form class="ligne" id="filtres" style="margin-bottom:.75rem">
          <div><label for="f-verdict">Verdict</label><select id="f-verdict">
            <option value="">Tous</option><option value="DANGEREUX">Dangereux</option>
            <option value="SUSPECT">Suspect</option><option value="SUR">Sûr</option></select></div>
          <div><label for="f-du">Du</label><input type="date" id="f-du"></div>
          <div><label for="f-au">Au</label><input type="date" id="f-au"></div>
          <div style="align-self:flex-end"><button type="submit" class="secondaire">Filtrer</button></div>
        </form>
        <div class="tableau-defilant" id="historique"></div>
      </section>
    </div>`;

  let page = 0;
  const charger = async () => {
    const zone = $('#historique');
    try {
      const resultat = await get('/api/v1/analyses', {
        verdict: $('#f-verdict').value, du: $('#f-du').value, au: $('#f-au').value, page, size: 15,
      });
      zone.innerHTML = resultat.contenu.length ? `<table><thead><tr><th>Date</th><th>Lien</th><th>Verdict</th><th>Score</th><th>Règles</th></tr></thead>
        <tbody>${resultat.contenu.map(a => `<tr>
          <td style="white-space:nowrap">${h(date(a.date))}</td>
          <td class="url">${h(a.url)}</td><td>${verdict(a.verdict)}</td><td>${h(a.score)}</td>
          <td>${a.regles.map(r => `<span class="pastille" title="${h(r.raisons.join(' · '))}">${h(r.regle)}</span>`).join(' ')}</td>
        </tr>`).join('')}</tbody></table>` : '<p class="vide">Aucune analyse pour ces critères.</p>';
      zone.append(pagination(resultat, p => { page = p; charger(); }));
    } catch (e) { zone.innerHTML = `<p class="erreur-formulaire">${h(messageErreur(e))}</p>`; }
  };
  $('#filtres').addEventListener('submit', e => { e.preventDefault(); page = 0; charger(); });
  charger();
  statistiques();

  // Flux d'alertes : EventSource ne sait pas envoyer d'en-tête, le jeton passe en paramètre (accepté pour ce seul chemin).
  const source = new EventSource(`/api/v1/alertes/flux?access_token=${encodeURIComponent(session.jeton)}`);
  const etat = (classe, texte) => { $('#etat-flux').className = `point ${classe}`; $('#libelle-flux').textContent = texte; };
  source.addEventListener('connexion', () => etat('vert', 'en direct'));
  source.addEventListener('alerte', e => {
    const a = JSON.parse(e.data);
    const liste = $('#alertes');
    $('.vide', liste)?.remove();
    const div = document.createElement('div');
    div.className = `alerte ${a.verdict}`;
    div.innerHTML = `<div class="ligne espace">${verdict(a.verdict)}<span class="aide">${h(date(a.date))}</span></div>
      <div class="url">${h(a.url)}</div>${jauge(a.score, a.verdict)}
      <div class="aide">${a.regles.map(r => h(r.regle)).join(' · ')}</div>`;
    liste.prepend(div);
    while (liste.children.length > MAX_ALERTES) liste.lastElementChild.remove();
    statistiques();
    if (page === 0) charger();
  });
  source.onerror = () => etat('rouge', 'reconnexion…');
  return () => source.close();
}

/** Chiffres des dernières 24 heures, calculés à partir de l'historique. */
async function statistiques() {
  const zone = $('#stats');
  if (!zone) return;
  const hier = new Date(Date.now() - 864e5).toISOString().slice(0, 10);
  try {
    const [toutes, dangereuses, suspectes] = await Promise.all([
      get('/api/v1/analyses', { du: hier, size: 1 }),
      get('/api/v1/analyses', { du: hier, verdict: 'DANGEREUX', size: 1 }),
      get('/api/v1/analyses', { du: hier, verdict: 'SUSPECT', size: 1 }),
    ]);
    const politique = await get('/api/v1/politiques/active');
    zone.innerHTML = [
      ['Analyses (depuis hier)', toutes.totalElements],
      ['Dangereuses', dangereuses.totalElements, 'var(--danger)'],
      ['Suspectes', suspectes.totalElements, 'var(--suspect)'],
      ['Politique en service', politique.version ? `v${politique.version.numero}` : 'livrée', null, `${politique.regles.length} règles`],
    ].map(([libelle, valeur, couleur, aide]) => `<div class="statistique"><div class="valeur" ${couleur ? `style="color:${couleur}"` : ''}>${h(valeur)}</div>
      <div class="libelle">${h(libelle)}${aide ? ` · ${h(aide)}` : ''}</div></div>`).join('');
  } catch { zone.innerHTML = ''; }
}
