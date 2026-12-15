// Routeur de l'interface : une page par ancre (#/verifier, #/tableau…), chargée à la demande.
import { session, post, get } from './api.js';
import { $, h, toast, messageErreur, pendant, libelleStatut } from './ui.js';

const ROUTES = {
  verifier: { titre: 'Vérifier', module: './pages/verifier.js', public: true },
  tableau: { titre: 'Tableau de bord', module: './pages/tableau.js' },
  propositions: { titre: 'Mes propositions', module: './pages/propositions.js', analyste: true },
  revue: { titre: 'Revue', module: './pages/revue.js', developpeur: true },
  politique: { titre: 'Politique', module: './pages/politique.js' },
  listes: { titre: 'Listes noires', module: './pages/listes.js' },
  connexion: { titre: 'Connexion', public: true, cache: true },
};

let nettoyage = null;

function routeCourante() {
  const [nom, ...reste] = location.hash.replace(/^#\/?/, '').split('/');
  return { nom: ROUTES[nom] ? nom : 'verifier', parametre: reste.join('/') || null };
}

function dessinerEntete(nomActif) {
  const connecte = !!session.utilisateur;
  $('#navigation').innerHTML = Object.entries(ROUTES)
    .filter(([, r]) => !r.cache && (r.public || connecte) && (!r.developpeur || session.estDeveloppeur()) && (!r.analyste || session.estAnalyste()))
    .map(([nom, r]) => `<a href="#/${nom}" class="${nom === nomActif ? 'actif' : ''}">${h(r.titre)}</a>`).join('');
  const u = session.utilisateur;
  $('#session').innerHTML = u
    ? `<span>${h(u.nom)}</span><span class="pastille">${u.role === 'DEVELOPPEUR' ? 'Développeur' : 'Analyste'}</span>
       <button class="secondaire" id="deconnexion">Se déconnecter</button>`
    : '<a class="bouton" href="#/connexion">Se connecter</a>';
  $('#deconnexion')?.addEventListener('click', () => {
    session.effacer();
    $('#bandeau').hidden = true;
    location.hash = '#/verifier';
    toast('Vous êtes déconnecté.');
  });
}

async function naviguer() {
  const { nom, parametre } = routeCourante();
  const route = ROUTES[nom];
  if (nettoyage) { try { nettoyage(); } catch { /* page déjà détruite */ } nettoyage = null; }
  if (!route.public && !session.utilisateur) {
    sessionStorage.setItem('phishguard.apres-connexion', location.hash);
    location.hash = '#/connexion';
    return;
  }
  if (route.developpeur && !session.estDeveloppeur()) { location.hash = '#/tableau'; return; }
  if (route.analyste && !session.estAnalyste()) { location.hash = '#/revue'; return; }

  dessinerEntete(nom);
  document.title = `${route.titre} — PhishGuard`;
  const contenu = $('#contenu');
  contenu.innerHTML = '';
  try {
    if (nom === 'connexion') nettoyage = pageConnexion(contenu);
    else nettoyage = await (await import(route.module)).afficher(contenu, parametre);
  } catch (e) {
    contenu.innerHTML = `<div class="carte"><p class="erreur-formulaire">${h(messageErreur(e))}</p></div>`;
  }
  contenu.focus({ preventScroll: true });
}

function pageConnexion(contenu) {
  contenu.innerHTML = `
    <div class="carte connexion">
      <h1>Connexion</h1>
      <p class="sous-titre">Espace des analystes et des développeurs.</p>
      <form id="formulaire-connexion" novalidate>
        <div class="champ"><label for="email">Adresse e-mail</label>
          <input id="email" type="email" autocomplete="username" required></div>
        <div class="champ"><label for="mdp">Mot de passe</label>
          <input id="mdp" type="password" autocomplete="current-password" required></div>
        <button type="submit" style="width:100%">Se connecter</button>
        <p class="erreur-formulaire" id="erreur-connexion" role="alert"></p>
      </form>
      <p class="aide">La vérification d'un lien ne demande pas de compte : <a href="#/verifier">vérifier un lien</a>.</p>
    </div>`;
  $('#email').focus();
  $('#formulaire-connexion').addEventListener('submit', async e => {
    e.preventDefault();
    const bouton = e.submitter;
    $('#erreur-connexion').textContent = '';
    try {
      const reponse = await pendant(bouton, () => post('/api/v1/auth/login',
        { email: $('#email').value.trim(), motDePasse: $('#mdp').value }));
      session.ecrire(reponse);
      const suite = sessionStorage.getItem('phishguard.apres-connexion');
      sessionStorage.removeItem('phishguard.apres-connexion');
      location.hash = suite || (session.estDeveloppeur() ? '#/revue' : '#/propositions');
      notifierDecisions();
    } catch (err) {
      $('#erreur-connexion').textContent = err.statut === 401 || err.code === 'IDENTIFIANTS_INVALIDES'
        ? 'Adresse e-mail ou mot de passe incorrect.' : messageErreur(err);
    }
  });
  return null;
}

/**
 * F-17 : à la connexion, l'analyste voit les décisions prises sur ses propositions depuis sa dernière visite.
 * La date de dernière consultation est conservée dans le navigateur, par utilisateur.
 */
async function notifierDecisions() {
  const u = session.utilisateur;
  if (!u || u.role !== 'ANALYSTE') return;
  const cle = `phishguard.decisions-vues.${u.id}`;
  const depuis = localStorage.getItem(cle);
  try {
    const page = await get('/api/v1/propositions', { taille: 100 });
    const decisions = page.contenu.filter(p => ['VALIDEE', 'REFUSEE', 'DEPLOYEE', 'RETIREE'].includes(p.statut)
      && p.dateDecision && (!depuis || new Date(p.dateDecision) > new Date(depuis)));
    if (!decisions.length) return;
    const bandeau = $('#bandeau');
    bandeau.innerHTML = `<strong>Du nouveau sur vos propositions :</strong> ${decisions.slice(0, 3)
      .map(p => `« ${h(p.titre)} » ${h(libelleStatut(p.statut).toLowerCase())}`).join(', ')}${decisions.length > 3 ? '…' : ''}
      <button class="secondaire" id="voir-decisions">Voir</button><button class="lien" id="fermer-bandeau">Fermer</button>`;
    bandeau.hidden = false;
    const marquer = () => { localStorage.setItem(cle, new Date().toISOString()); bandeau.hidden = true; };
    $('#voir-decisions').addEventListener('click', () => { marquer(); location.hash = '#/propositions'; });
    $('#fermer-bandeau').addEventListener('click', marquer);
  } catch { /* la notification est accessoire */ }
}

window.addEventListener('hashchange', naviguer);
window.addEventListener('phishguard:deconnexion', e => {
  toast(e.detail, 'erreur');
  dessinerEntete(routeCourante().nom);
  if (!ROUTES[routeCourante().nom].public) naviguer();
});
naviguer();
notifierDecisions();
