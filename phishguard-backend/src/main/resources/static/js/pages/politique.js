// Politique en service, versions, dépôt et activation à chaud, retour arrière (F-10, F-11).
import { get, post, session } from '../api.js';
import { creerEditeur } from '../dsl.js';
import { $, h, date, toast, messageErreur, pendant, niveau } from '../ui.js';

export async function afficher(contenu) {
  const dev = session.estDeveloppeur();
  contenu.innerHTML = `
    <h1>Politique de détection</h1>
    <p class="sous-titre">Règles appliquées à chaque analyse. Une nouvelle version s'active sans redémarrer le serveur.</p>
    <div class="carte" id="active"></div>
    <div class="carte"><h2>Texte DSL de la version en service</h2><div class="editeur lecture" id="dsl" style="height:340px"></div></div>
    ${dev ? `<form class="carte" id="depot">
      <h2>Déposer une version</h2>
      <p class="aide">Fichiers produits par l'atelier IDM : la politique JSON générée par Acceleo
        (<code>phishguard-engine/src-gen/politiques/*.json</code>) et le texte DSL source (<code>.phg</code>).</p>
      <div class="ligne">
        <div class="etire"><label for="f-json">Politique JSON</label><input type="file" id="f-json" accept=".json,application/json" required></div>
        <div class="etire"><label for="f-dsl">Texte DSL</label><input type="file" id="f-dsl" accept=".phg,.txt" required></div>
        <div style="align-self:flex-end"><button type="submit">Déposer</button></div>
      </div></form>` : ''}
    <div class="carte"><h2>Versions</h2><div class="tableau-defilant" id="versions"></div></div>`;

  let editeur = null;

  const chargerActive = async () => {
    const p = await get('/api/v1/politiques/active');
    $('#active').innerHTML = `
      <div class="ligne espace"><h2>${h(p.nomPolitique)} ${p.version ? `— version ${h(p.version.numero)}` : '— version livrée'}</h2>
        <span class="aide">En service depuis ${h(date(p.enServiceDepuis))}</span></div>
      <p>Seuils : <strong>SUSPECT</strong> à partir de ${h(p.seuilSuspect)}, <strong>DANGEREUX</strong> à partir de ${h(p.seuilDangereux)}.</p>
      <table><thead><tr><th>Règle</th><th>Score</th><th>Niveau</th><th>Action</th></tr></thead><tbody>
      ${p.regles.map(r => `<tr><td><strong>${h(r.identifiant)}</strong></td><td>${h(r.score)}</td><td>${h(niveau(r.niveau))}</td>
        <td>${h(String(r.action).toLowerCase())}</td></tr>`).join('')}</tbody></table>`;
    const texte = p.texteDsl || '// Version livrée avec l\'application : son texte DSL est dans phishguard-idm/exemples/politique-cameroun.phg';
    if (editeur) editeur.valeur = texte;
    else editeur = await creerEditeur($('#dsl'), { valeur: texte, lectureSeule: true });
  };

  const chargerVersions = async () => {
    const versions = await get('/api/v1/politiques/versions');
    const numeroActif = versions.find(v => v.active)?.numero;
    $('#versions').innerHTML = versions.length ? `<table><thead><tr><th>Version</th><th>Politique</th><th>Règles</th><th>Déposée</th>
      <th>Activée</th><th></th></tr></thead><tbody>${versions.map(v => `<tr>
        <td><strong>v${h(v.numero)}</strong> ${v.active ? '<span class="statut statut-DEPLOYEE">active</span>' : ''}</td>
        <td>${h(v.nomPolitique)}</td><td>${h(v.nombreRegles)}</td><td>${h(date(v.dateDepot))}</td><td>${h(date(v.dateActivation))}</td>
        <td>${dev && !v.active ? `<button class="secondaire" data-id="${h(v.id)}">${numeroActif && v.numero < numeroActif ? 'Revenir à cette version' : 'Activer'}</button>` : ''}</td>
      </tr>`).join('')}</tbody></table>` : '<p class="vide">Aucune version déposée : la politique livrée avec l\'application est en service.</p>';
    document.querySelectorAll('#versions button[data-id]').forEach(b => b.addEventListener('click', async () => {
      try {
        const v = await pendant(b, () => post(`/api/v1/politiques/versions/${b.dataset.id}/activer`));
        toast(`Version ${v.numero} en service.`, 'succes');
        await Promise.all([chargerActive(), chargerVersions()]);
      } catch (e) { toast(messageErreur(e), 'erreur'); }
    }));
  };

  $('#depot')?.addEventListener('submit', async e => {
    e.preventDefault();
    const json = $('#f-json').files[0];
    const dsl = $('#f-dsl').files[0];
    if (!json || !dsl) { toast('Choisissez les deux fichiers.', 'erreur'); return; }
    const donnees = new FormData();
    donnees.append('politique', json);
    donnees.append('dsl', dsl);
    try {
      const v = await pendant(e.submitter, () => post('/api/v1/politiques/versions', donnees));
      toast(`Version ${v.numero} déposée (${v.nombreRegles} règles). Activez-la pour la mettre en service.`, 'succes');
      e.target.reset();
      await chargerVersions();
    } catch (err) { toast(messageErreur(err), 'erreur'); }
  });

  await Promise.all([chargerActive(), chargerVersions()]);
  return () => editeur?.detruire();
}
