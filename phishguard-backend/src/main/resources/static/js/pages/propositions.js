// Espace de l'analyste : rédiger une règle dans le DSL, la vérifier, la soumettre, suivre sa décision (F-06, F-07, F-12, F-15).
import { get, post, put } from '../api.js';
import { creerEditeur } from '../dsl.js';
import { $, h, statut, date, toast, messageErreur, pendant, pagination } from '../ui.js';

const MODELE = `// Décrivez ici la nouvelle arnaque. Ctrl+Espace propose les mots-clés et les marques connues.
regle PaiementUrgent {
    description "Faux paiement urgent sur un domaine jetable"
    si toutes {
        url_contient MotsSensibles
        extension_parmi [".xyz", ".top"]
        sans_https
    }
    alors score 40 niveau moyenne action alerter
}
`;

export async function afficher(contenu, idInitial) {
  contenu.innerHTML = `
    <div class="ligne espace"><div><h1>Mes propositions de règles</h1>
      <p class="sous-titre">Rédigez une règle dans le DSL PhishGuard ; un développeur la relit puis la déploie.</p></div>
      <button id="nouvelle">Nouvelle proposition</button></div>
    <div class="grille" style="grid-template-columns:minmax(280px,1fr) minmax(360px,2fr)">
      <section class="carte"><div class="ligne" style="margin-bottom:.5rem">
        <label for="filtre-statut" style="margin:0">Statut</label>
        <select id="filtre-statut" style="width:auto"><option value="">Tous</option>
          ${['BROUILLON', 'SOUMISE', 'EN_REVUE', 'VALIDEE', 'DEPLOYEE', 'REFUSEE', 'RETIREE'].map(s => `<option value="${s}">${s.replace('_', ' ').toLowerCase()}</option>`).join('')}
        </select></div>
        <div id="liste"></div></section>
      <section class="carte" id="panneau">
        <div class="ligne espace"><h2 id="titre-panneau">Nouvelle proposition</h2><span id="statut-panneau"></span></div>
        <div id="decision"></div>
        <div class="champ"><label for="titre">Titre</label><input id="titre" maxlength="150" placeholder="Faux paiement urgent MoMo"></div>
        <label>Règle(s) en DSL</label>
        <div class="editeur" id="editeur" aria-label="Éditeur du DSL"></div>
        <ul class="diagnostics" id="diagnostics" aria-live="polite"></ul>
        <div class="ligne" id="actions" style="margin-top:1rem">
          <button class="secondaire" id="enregistrer">Enregistrer le brouillon</button>
          <button id="soumettre">Soumettre au développeur</button>
        </div>
      </section>
    </div>`;

  let courante = null;
  let page = 0;
  let derniersDiagnostics = null;
  const afficherDiagnostics = (rapport, erreur) => {
    derniersDiagnostics = rapport;
    const ul = $('#diagnostics');
    if (!ul) return;
    if (erreur) { ul.innerHTML = `<li class="ERREUR">${h(messageErreur(erreur))}</li>`; return; }
    if (!rapport) { ul.innerHTML = ''; return; }
    ul.innerHTML = rapport.diagnostics.length
      ? rapport.diagnostics.map((d, i) => `<li class="${h(d.gravite)}" data-i="${i}">Ligne ${h(d.ligne)}, colonne ${h(d.colonne)} : ${h(d.message)}</li>`).join('')
      : `<li class="ok">Syntaxe correcte — règle(s) : ${rapport.regles.map(h).join(', ')}</li>`;
  };
  const editeur = await creerEditeur($('#editeur'), { valeur: MODELE, surDiagnostics: afficherDiagnostics });
  $('#diagnostics').addEventListener('click', e => {
    const li = e.target.closest('li[data-i]');
    const d = li && derniersDiagnostics?.diagnostics[Number(li.dataset.i)];
    if (d) editeur.aller(d.ligne, d.colonne);
  });

  const ouvrir = p => {
    courante = p;
    const modifiable = !p || p.statut === 'BROUILLON';
    $('#titre-panneau').textContent = p ? p.titre : 'Nouvelle proposition';
    $('#statut-panneau').innerHTML = p ? statut(p.statut) : '';
    $('#titre').value = p ? p.titre : '';
    $('#titre').disabled = !modifiable;
    editeur.valeur = p ? p.texteDsl : MODELE;
    editeur.editeur.updateOptions({ readOnly: !modifiable });
    $('#actions').hidden = !modifiable;
    $('#decision').innerHTML = !p ? '' : `
      ${p.statut === 'REFUSEE' ? `<div class="motif"><strong>Refusée :</strong> ${h(p.motifRefus)}</div>` : ''}
      <p class="aide">Créée le ${h(date(p.dateCreation))}${p.dateSoumission ? ` · soumise le ${h(date(p.dateSoumission))}` : ''}
        ${p.dateDecision ? ` · décision le ${h(date(p.dateDecision))}` : ''}</p>`;
    marquerSelection();
  };

  const marquerSelection = () => document.querySelectorAll('#liste tr[data-id]')
    .forEach(tr => tr.classList.toggle('selection', tr.dataset.id === courante?.id));

  const charger = async () => {
    const zone = $('#liste');
    try {
      const resultat = await get('/api/v1/propositions', { statut: $('#filtre-statut').value, page, taille: 15 });
      zone.innerHTML = resultat.contenu.length ? `<table><tbody>${resultat.contenu.map(p => `
        <tr class="cliquable" data-id="${h(p.id)}"><td><strong>${h(p.titre)}</strong><div class="aide">${h(date(p.dateCreation))}</div></td>
        <td style="text-align:right">${statut(p.statut)}</td></tr>`).join('')}</tbody></table>`
        : '<p class="vide">Aucune proposition pour l\'instant.</p>';
      zone.append(pagination(resultat, p => { page = p; charger(); }));
      zone.querySelectorAll('tr[data-id]').forEach(tr => tr.addEventListener('click', async () => {
        try { ouvrir(await get(`/api/v1/propositions/${tr.dataset.id}`)); } catch (e) { toast(messageErreur(e), 'erreur'); }
      }));
      marquerSelection();
    } catch (e) { zone.innerHTML = `<p class="erreur-formulaire">${h(messageErreur(e))}</p>`; }
  };

  const sauver = async soumettre => {
    const corps = { titre: $('#titre').value.trim(), texteDsl: editeur.valeur, soumettre };
    if (!corps.titre) { toast('Donnez un titre à la proposition.', 'erreur'); $('#titre').focus(); return; }
    if (soumettre) {
      const rapport = await editeur.verifier();
      if (rapport && !rapport.valide) { toast('Corrigez les erreurs signalées avant de soumettre.', 'erreur'); return; }
    }
    const p = courante ? await put(`/api/v1/propositions/${courante.id}`, corps) : await post('/api/v1/propositions', corps);
    toast(soumettre ? 'Proposition soumise : elle est dans la file du développeur.' : 'Brouillon enregistré.', 'succes');
    ouvrir(p);
    charger();
  };
  const action = soumettre => async e => {
    try { await pendant(e.currentTarget, () => sauver(soumettre)); } catch (err) { toast(messageErreur(err), 'erreur'); }
  };
  $('#enregistrer').addEventListener('click', action(false));
  $('#soumettre').addEventListener('click', action(true));
  $('#nouvelle').addEventListener('click', () => { ouvrir(null); $('#titre').focus(); });
  $('#filtre-statut').addEventListener('change', () => { page = 0; charger(); });

  await charger();
  if (idInitial) { try { ouvrir(await get(`/api/v1/propositions/${idInitial}`)); } catch { /* lien périmé */ } }
  return () => editeur.detruire();
}
