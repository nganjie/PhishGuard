// Espace du développeur : file des propositions, revue, validation, refus motivé, déploiement, retrait (F-07, F-08).
import { get, patch } from '../api.js';
import { creerEditeur } from '../dsl.js';
import { $, h, statut, date, toast, messageErreur, pendant, pagination } from '../ui.js';

const ACTIONS = {
  SOUMISE: [['EN_REVUE', 'Prendre en revue', '']],
  EN_REVUE: [['VALIDEE', 'Valider', ''], ['REFUSEE', 'Refuser…', 'danger']],
  VALIDEE: [['DEPLOYEE', 'Marquer déployée…', '']],
  DEPLOYEE: [['RETIREE', 'Retirer', 'secondaire']],
};

export async function afficher(contenu) {
  contenu.innerHTML = `
    <h1>Revue des propositions</h1>
    <p class="sous-titre">Relisez les règles proposées par les analystes. Une fois validée, intégrez la règle à la politique
      dans l'atelier IDM (Eclipse : OCL, ATL, Acceleo), déposez la nouvelle version, puis marquez la proposition déployée.</p>
    <div class="grille" style="grid-template-columns:minmax(280px,1fr) minmax(360px,2fr)">
      <section class="carte"><div class="ligne" style="margin-bottom:.5rem">
        <label for="filtre" style="margin:0">Statut</label>
        <select id="filtre" style="width:auto"><option value="SOUMISE">À prendre en revue</option><option value="EN_REVUE">En revue</option>
          <option value="VALIDEE">Validées (à déployer)</option><option value="DEPLOYEE">Déployées</option>
          <option value="REFUSEE">Refusées</option><option value="RETIREE">Retirées</option><option value="">Toutes</option></select></div>
        <div id="liste"></div></section>
      <section class="carte" id="panneau"><p class="vide">Sélectionnez une proposition.</p></section>
    </div>
    <dialog id="dialogue"><form method="dialog" id="form-dialogue"></form></dialog>`;

  let page = 0;
  let editeur = null;
  let courante = null;

  const charger = async () => {
    const zone = $('#liste');
    try {
      const resultat = await get('/api/v1/propositions', { statut: $('#filtre').value, page, taille: 15 });
      zone.innerHTML = resultat.contenu.length ? `<table><tbody>${resultat.contenu.map(p => `
        <tr class="cliquable ${p.id === courante?.id ? 'selection' : ''}" data-id="${h(p.id)}"><td><strong>${h(p.titre)}</strong>
        <div class="aide">${h(date(p.dateSoumission || p.dateCreation))}</div></td><td style="text-align:right">${statut(p.statut)}</td></tr>`).join('')}
        </tbody></table>` : '<p class="vide">Rien dans cette file.</p>';
      zone.append(pagination(resultat, p => { page = p; charger(); }));
      zone.querySelectorAll('tr[data-id]').forEach(tr => tr.addEventListener('click', () => ouvrir(tr.dataset.id)));
    } catch (e) { zone.innerHTML = `<p class="erreur-formulaire">${h(messageErreur(e))}</p>`; }
  };

  const ouvrir = async id => {
    try { courante = await get(`/api/v1/propositions/${id}`); } catch (e) { toast(messageErreur(e), 'erreur'); return; }
    const p = courante;
    editeur?.detruire();
    $('#panneau').innerHTML = `
      <div class="ligne espace"><h2>${h(p.titre)}</h2>${statut(p.statut)}</div>
      <p class="aide">Soumise le ${h(date(p.dateSoumission))}${p.dateDecision ? ` · décision le ${h(date(p.dateDecision))}` : ''}
        ${p.versionId ? ' · déployée dans une version de politique' : ''}</p>
      ${p.statut === 'REFUSEE' ? `<div class="motif"><strong>Motif du refus :</strong> ${h(p.motifRefus)}</div>` : ''}
      <div class="editeur lecture" id="editeur"></div>
      <ul class="diagnostics" id="diagnostics"></ul>
      <div class="ligne" style="margin-top:1rem">
        ${(ACTIONS[p.statut] || []).map(([cible, libelle, classe]) => `<button class="${classe}" data-cible="${cible}">${h(libelle)}</button>`).join('')}
        <button class="secondaire" id="copier">Copier le DSL</button>
      </div>`;
    editeur = await creerEditeur($('#editeur'), {
      valeur: p.texteDsl, lectureSeule: true,
      surDiagnostics: r => {
        const ul = $('#diagnostics');
        if (ul && r) ul.innerHTML = r.diagnostics.length
          ? r.diagnostics.map(d => `<li class="${h(d.gravite)}">Ligne ${h(d.ligne)}, colonne ${h(d.colonne)} : ${h(d.message)}</li>`).join('')
          : `<li class="ok">Vérifiée contre la politique active — règle(s) : ${r.regles.map(h).join(', ')}</li>`;
      },
    });
    $('#copier').addEventListener('click', async () => {
      try { await navigator.clipboard.writeText(p.texteDsl); toast('DSL copié : collez-le dans le fichier .phg de l\'atelier.'); }
      catch { toast('Copie impossible : sélectionnez le texte dans l\'éditeur.', 'erreur'); }
    });
    document.querySelectorAll('#panneau button[data-cible]').forEach(b => b.addEventListener('click', () => decider(b, b.dataset.cible)));
    document.querySelectorAll('#liste tr[data-id]').forEach(tr => tr.classList.toggle('selection', tr.dataset.id === p.id));
  };

  const envoyer = async (bouton, corps) => {
    try {
      await pendant(bouton, () => patch(`/api/v1/propositions/${courante.id}/statut`, corps));
      toast('Statut mis à jour.', 'succes');
      await charger();
      await ouvrir(courante.id);
    } catch (e) { toast(messageErreur(e), 'erreur'); }
  };

  const decider = async (bouton, cible) => {
    if (cible === 'REFUSEE') {
      const motif = await demander(`<h2>Refuser la proposition</h2>
        <div class="champ"><label for="motif">Motif (visible par l'analyste)</label>
        <textarea id="motif" maxlength="1000" required placeholder="Trop de faux positifs sur…"></textarea></div>`, () => $('#motif').value.trim());
      if (motif) envoyer(bouton, { statut: cible, motif });
      return;
    }
    if (cible === 'DEPLOYEE') {
      let versions;
      try { versions = await get('/api/v1/politiques/versions'); } catch (e) { toast(messageErreur(e), 'erreur'); return; }
      if (!versions.length) { toast('Déposez d\'abord la version de politique qui contient la règle (page Politique).', 'erreur'); return; }
      const versionId = await demander(`<h2>Version qui contient la règle</h2>
        <div class="champ"><label for="version">Version de politique</label><select id="version">
        ${versions.map(v => `<option value="${h(v.id)}">v${h(v.numero)} — ${h(v.nomPolitique)}, ${h(v.nombreRegles)} règles${v.active ? ' (active)' : ''}</option>`).join('')}
        </select><p class="aide">Le serveur vérifie que cette version contient bien les règles de la proposition.</p></div>`, () => $('#version').value);
      if (versionId) envoyer(bouton, { statut: cible, versionId });
      return;
    }
    envoyer(bouton, { statut: cible });
  };

  $('#filtre').addEventListener('change', () => { page = 0; charger(); });
  await charger();
  return () => editeur?.detruire();
}

/** Boîte de dialogue modale ; renvoie la valeur lue, ou null si annulée. */
function demander(html, lire) {
  const dialogue = $('#dialogue');
  const form = $('#form-dialogue');
  form.innerHTML = `${html}<div class="ligne" style="justify-content:flex-end;margin-top:1rem">
    <button value="annuler" class="secondaire" formnovalidate>Annuler</button><button value="ok">Confirmer</button></div>`;
  return new Promise(resoudre => {
    let valeur = null;
    form.onsubmit = e => {
      if (e.submitter?.value === 'ok') {
        valeur = lire();
        if (!valeur) { e.preventDefault(); toast('Ce champ est obligatoire.', 'erreur'); return; }
      }
    };
    dialogue.onclose = () => resoudre(valeur);
    dialogue.showModal();
    form.querySelector('textarea, select')?.focus();
  });
}
