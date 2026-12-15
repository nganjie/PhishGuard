// Vérification publique d'un lien ou d'un message (F-01, F-02, F-03).
import { get, post } from '../api.js';
import { $, h, carteResultat, messageErreur, pendant } from '../ui.js';

export function afficher(contenu) {
  contenu.innerHTML = `
    <h1>Vérifier un lien</h1>
    <p class="sous-titre">Collez un lien reçu par SMS, WhatsApp ou e-mail : PhishGuard indique s'il imite une banque,
      un opérateur de Mobile Money ou un site connu, et pourquoi.</p>
    <div class="grille">
      <form class="carte" id="form-url">
        <h2>Un lien</h2>
        <div class="champ"><label for="url">Adresse du lien</label>
          <input id="url" type="text" inputmode="url" placeholder="https://mtn-momo-bonus.xyz/login" maxlength="2048" required></div>
        <button type="submit">Analyser le lien</button>
      </form>
      <form class="carte" id="form-message">
        <h2>Un message entier</h2>
        <div class="champ"><label for="message">Texte du message</label>
          <textarea id="message" maxlength="10000" placeholder="Félicitations ! Votre bonus MoMo vous attend : http://…" required></textarea>
          <p class="aide">Tous les liens du message sont analysés ; le texte n'est pas conservé.</p></div>
        <button type="submit">Analyser le message</button>
      </form>
    </div>
    <div id="resultats" aria-live="polite"></div>`;

  const resultats = $('#resultats');
  const erreur = e => { resultats.innerHTML = `<div class="carte"><p class="erreur-formulaire">${h(messageErreur(e))}</p></div>`; };

  $('#form-url').addEventListener('submit', async e => {
    e.preventDefault();
    const url = $('#url').value.trim();
    if (!url) return;
    try {
      const r = await pendant(e.submitter, () => get('/api/v1/analyse', { url }));
      resultats.innerHTML = `<h2>Résultat</h2>${carteResultat(r)}`;
    } catch (err) { erreur(err); }
  });

  $('#form-message').addEventListener('submit', async e => {
    e.preventDefault();
    const texte = $('#message').value;
    if (!texte.trim()) return;
    try {
      const r = await pendant(e.submitter, () => post('/api/v1/analyse/message', { texte }));
      const pires = [...r.liens].sort((a, b) => b.score - a.score);
      resultats.innerHTML = `<h2>${r.nombreLiens} lien(s) trouvé(s)</h2>
        ${r.liensIgnores?.length ? `<p class="aide">Ignorés : ${r.liensIgnores.map(h).join(', ')}</p>` : ''}
        ${pires.length ? pires.map(carteResultat).join('') : '<div class="carte vide">Aucun lien dans ce message.</div>'}`;
    } catch (err) { erreur(err); }
  });
  $('#url').focus();
}
