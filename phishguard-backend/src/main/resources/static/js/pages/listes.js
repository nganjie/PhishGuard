// Listes noires : consultation, et ajout par un développeur (F-14).
import { get, post, session } from '../api.js';
import { $, h, date, toast, messageErreur, pendant } from '../ui.js';

export async function afficher(contenu) {
  const dev = session.estDeveloppeur();
  contenu.innerHTML = `
    <h1>Listes noires</h1>
    <p class="sous-titre">Un lien présent dans une liste déclenche la règle de liste noire au prochain contrôle, sans redémarrage.</p>
    ${dev ? `<form class="carte ligne" id="ajout">
      <div><label for="source">Source</label><select id="source"><option value="INTERNE">Interne</option>
        <option value="PHISHTANK">PhishTank</option><option value="OPENPHISH">OpenPhish</option><option value="URLHAUS">URLhaus</option></select></div>
      <div class="etire"><label for="valeur">Domaine, URL ou adresse IP</label>
        <input id="valeur" maxlength="2048" placeholder="faux-mtn-bonus.xyz" required></div>
      <div style="align-self:flex-end"><button type="submit">Ajouter</button></div></form>` : ''}
    <div class="carte tableau-defilant" id="entrees"></div>`;

  const charger = async () => {
    const entrees = await get('/api/v1/listes-noires');
    $('#entrees').innerHTML = entrees.length ? `<table><thead><tr><th>Source</th><th>Valeur</th><th>Ajoutée le</th></tr></thead>
      <tbody>${entrees.map(e => `<tr><td><span class="pastille">${h(e.source)}</span></td><td class="url">${h(e.valeur)}</td>
      <td>${h(date(e.dateAjout))}</td></tr>`).join('')}</tbody></table>`
      : '<p class="vide">Aucune entrée ajoutée depuis l\'interface (les fichiers de listes du serveur restent appliqués).</p>';
  };

  $('#ajout')?.addEventListener('submit', async e => {
    e.preventDefault();
    try {
      await pendant(e.submitter, () => post('/api/v1/listes-noires', { source: $('#source').value, valeur: $('#valeur').value.trim() }));
      toast('Entrée ajoutée.', 'succes');
      $('#valeur').value = '';
      await charger();
    } catch (err) { toast(messageErreur(err), 'erreur'); }
  });
  await charger();
}
