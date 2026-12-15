// Politique en service, versions, dépôt et activation à chaud, retour arrière (F-10, F-11).
import { get, post, session } from '../api.js';
import { creerEditeur } from '../dsl.js';
import { $, h, date, toast, messageErreur, pendant, niveau, verdict } from '../ui.js';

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
    <div class="carte"><h2>Versions</h2><div class="tableau-defilant" id="versions"></div>
      <details style="margin-top:1rem"><summary>Tester sur un jeu d'URL personnalisé</summary>
        <p class="aide">Une URL par ligne, précédée de son étiquette : <code>PHISHING https://…</code> ou <code>LEGITIME https://…</code>.
          Laissé vide, le test utilise le jeu de référence du projet.</p>
        <textarea id="jeu-perso" class="mono" placeholder="PHISHING https://mtn-momo-bonus.xyz/login&#10;LEGITIME https://www.mtn.cm/momo"></textarea>
      </details></div>
    <div id="rapport"></div>`;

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
        <td><div class="ligne" style="justify-content:flex-end"><button class="secondaire" data-test="${h(v.id)}" data-numero="${h(v.numero)}">Tester</button>
          ${dev && !v.active ? `<button class="secondaire" data-id="${h(v.id)}">${numeroActif && v.numero < numeroActif ? 'Revenir à cette version' : 'Activer'}</button>` : ''}</div></td>
      </tr>`).join('')}</tbody></table>` : '<p class="vide">Aucune version déposée : la politique livrée avec l\'application est en service.</p>';
    document.querySelectorAll('#versions button[data-id]').forEach(b => b.addEventListener('click', async () => {
      try {
        const v = await pendant(b, () => post(`/api/v1/politiques/versions/${b.dataset.id}/activer`));
        toast(`Version ${v.numero} en service.`, 'succes');
        await Promise.all([chargerActive(), chargerVersions()]);
      } catch (e) { toast(messageErreur(e), 'erreur'); }
    }));
  };

  $('#versions').addEventListener('click', async e => {
    const b = e.target.closest('button[data-test]');
    if (!b) return;
    try {
      const rapport = await pendant(b, () => post(`/api/v1/politiques/versions/${b.dataset.test}/test`, $('#jeu-perso').value));
      afficherRapport(rapport, b.dataset.numero);
      $('#rapport').scrollIntoView({ behavior: 'smooth', block: 'start' });
    } catch (err) { toast(messageErreur(err), 'erreur'); }
  });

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

const LIBELLES_CLASSEMENT = { CORRECT: 'correct', FAUX_POSITIF: 'faux positif', FAUX_NEGATIF: 'faux négatif' };

/** Rapport du mode test (F-16) : faux négatifs et faux positifs d'abord, puis le détail de chaque URL. */
function afficherRapport(r, numero) {
  const ordre = { FAUX_NEGATIF: 0, FAUX_POSITIF: 1, CORRECT: 2 };
  const cas = [...r.cas].sort((a, b) => ordre[a.classement] - ordre[b.classement] || (b.legitimeBloque - a.legitimeBloque));
  $('#rapport').innerHTML = `<section class="carte">
    <div class="ligne espace"><h2>Mode test — version ${h(numero)} (${h(r.politique)})</h2>
      <span class="statut ${r.conforme ? 'statut-DEPLOYEE' : 'statut-REFUSEE'}">${r.conforme ? 'Conforme' : 'Non conforme'}</span></div>
    <p class="aide">Critère du cahier des charges : toutes les URL de phishing au moins SUSPECT, aucun site légitime bloqué.</p>
    <div class="statistiques">
      ${[['Taux de détection', `${Math.round(r.tauxDetection * 100)} %`, r.fauxNegatifs ? 'var(--danger)' : 'var(--sur)', `${r.detectes} / ${r.phishing} URL de phishing`],
         ['Faux négatifs', r.fauxNegatifs, r.fauxNegatifs ? 'var(--danger)' : 'var(--sur)', 'phishing classé SÛR'],
         ['Faux positifs', r.fauxPositifs, r.fauxPositifs ? 'var(--suspect)' : 'var(--sur)', `sur ${r.legitimes} URL légitimes`],
         ['Légitimes bloquées', r.legitimesBloques, r.legitimesBloques ? 'var(--danger)' : 'var(--sur)', 'doit rester à 0']]
        .map(([libelle, valeur, couleur, aide]) => `<div class="statistique"><div class="valeur" style="color:${couleur}">${h(valeur)}</div>
          <div class="libelle">${h(libelle)} · ${h(aide)}</div></div>`).join('')}
    </div>
    ${r.reglesJamaisDeclenchees.length ? `<p class="aide">Règles jamais déclenchées par ce jeu : ${r.reglesJamaisDeclenchees.map(h).join(', ')}</p>` : ''}
    <div class="tableau-defilant"><table><thead><tr><th>Résultat</th><th>Attendu</th><th>Lien</th><th>Verdict</th><th>Score</th><th>Règles</th></tr></thead>
    <tbody>${cas.map(c => `<tr>
      <td><span class="statut ${c.classement === 'CORRECT' ? 'statut-DEPLOYEE' : c.classement === 'FAUX_NEGATIF' || c.legitimeBloque ? 'statut-REFUSEE' : 'statut-SOUMISE'}">
        ${h(LIBELLES_CLASSEMENT[c.classement])}${c.legitimeBloque ? ' · bloqué' : ''}</span></td>
      <td>${c.attendu === 'PHISHING' ? 'phishing' : 'légitime'}</td>
      <td class="url">${h(c.url)}</td><td>${verdict(c.verdict)}</td><td>${h(c.score)}</td>
      <td>${c.regles.map(x => `<span class="pastille">${h(x)}</span>`).join(' ')}</td></tr>`).join('')}</tbody></table></div>
  </section>`;
}
