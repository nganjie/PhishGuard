# Déployer PhishGuard sur un serveur

Cible : `https://campus.57-129-200-195.sslip.io/` (serveur 57.129.200.195).
La pile tourne entièrement en conteneurs : **PostgreSQL**, **backend** (API + interface web) et, si besoin, **Caddy** pour le HTTPS.

Ce qu'il faut : un accès SSH au serveur avec un compte qui peut lancer Docker.

## 1. Se connecter au serveur

Depuis le PC (PowerShell ou cmd) :

```
ssh <utilisateur>@57.129.200.195
```

## 2. Vérifier Docker

```
docker --version
docker compose version
```

S'ils manquent (serveur Ubuntu ou Debian) :

```
curl -fsSL https://get.docker.com | sudo sh
sudo usermod -aG docker $USER
```

Puis se déconnecter et se reconnecter.

## 3. Regarder ce qui occupe déjà le serveur

L'adresse `campus.…sslip.io` laisse penser qu'un autre service y tourne peut-être déjà.

```
docker ps
sudo ss -ltnp | grep -E ':(80|443|8080) '
```

- **Rien sur 80 et 443** : on lance Caddy, qui obtient le certificat HTTPS tout seul (cas A).
- **80 et 443 déjà pris** (Nginx, Traefik, Caddy, Coolify…) : on ne lance pas Caddy ; on dit au proxy existant d'envoyer `campus.57-129-200-195.sslip.io` vers `127.0.0.1:8080` (cas B).
- **8080 déjà pris** : changer `PHISHGUARD_PORT_LOCAL` à l'étape 5 (par exemple 8090).

## 4. Récupérer le code

```
git clone -b develop https://github.com/nganjie/PhishGuard.git
cd PhishGuard
```

Le dépôt est public : aucun identifiant n'est demandé.

## 5. Configurer

```
cp deploiement/.env.serveur.exemple deploiement/.env
nano deploiement/.env
```

Remplir :

- `PHISHGUARD_DB_MOT_DE_PASSE` et `PHISHGUARD_JWT_SECRET` : générer chaque valeur avec `openssl rand -base64 48`.
- `PHISHGUARD_DEV_MOT_DE_PASSE` et `PHISHGUARD_ANALYSTE_MOT_DE_PASSE` : 10 caractères au moins, sinon le compte n'est pas créé.

## 6. Démarrer

**Cas A — Caddy fait le HTTPS :**

```
docker compose -f deploiement/docker-compose.serveur.yml --env-file deploiement/.env --profile https up -d --build
```

**Cas B — un proxy existe déjà :**

```
docker compose -f deploiement/docker-compose.serveur.yml --env-file deploiement/.env up -d --build
```

Puis, dans le proxy existant, faire pointer le domaine vers `http://127.0.0.1:8080`. Pour Nginx, par exemple :

```
location / {
    proxy_pass http://127.0.0.1:8080;
    proxy_set_header Host $host;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    proxy_set_header X-Forwarded-Proto $scheme;
    proxy_buffering off;   # alertes en direct
}
```

La première construction compile le projet dans Docker : compter 5 à 10 minutes.

## 7. Vérifier

```
docker compose -f deploiement/docker-compose.serveur.yml logs -f backend
```

Attendre « Politique ProtectionCameroun version 1 en service (8 règles) » puis « Started PhishGuardApplication ». Ensuite :

```
curl -s http://127.0.0.1:8080/actuator/health
```

doit répondre `{"status":"UP"}`. Enfin, ouvrir https://campus.57-129-200-195.sslip.io/ dans le navigateur, vérifier un lien, et se connecter avec les deux comptes.

## Mettre à jour après un changement

```
cd PhishGuard
git pull
docker compose -f deploiement/docker-compose.serveur.yml --env-file deploiement/.env --profile https up -d --build
```

(sans `--profile https` dans le cas B). Les données restent dans le volume `donnees-postgres`.

## En cas de problème

| Symptôme | Cause probable |
|---|---|
| `port is already allocated` sur 80 ou 443 | Un proxy existe déjà : passer au cas B. |
| Le certificat HTTPS n'est pas obtenu | Les ports 80 et 443 ne sont pas ouverts dans le pare-feu du serveur ou de l'hébergeur (`sudo ufw allow 80,443/tcp`). |
| La page s'ouvre mais la connexion échoue (erreur CORS) | `PHISHGUARD_DOMAINE` ne correspond pas exactement à l'adresse ouverte dans le navigateur. |
| Les alertes en direct n'arrivent pas (cas B) | Le proxy met les réponses en tampon : désactiver le tampon (`proxy_buffering off`). |
| Le backend redémarre en boucle | Lire `logs backend` : mot de passe de base ou clé JWT manquant dans `deploiement/.env`. |
