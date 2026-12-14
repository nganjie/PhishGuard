-- Modèle logique de données (cahier des charges, section 3.6 et annexe D).
-- UUID pour les utilisateurs, propositions et versions ; identifiant séquentiel pour les analyses.
-- « analyse » est un mot réservé de PostgreSQL (orthographe britannique de ANALYZE) : nom entre guillemets.

CREATE TABLE utilisateur (
    id                  UUID PRIMARY KEY,
    nom                 VARCHAR(100)  NOT NULL,
    email               VARCHAR(254)  NOT NULL UNIQUE,
    mot_de_passe_hash   VARCHAR(100)  NOT NULL,
    role                VARCHAR(20)   NOT NULL CHECK (role IN ('ANALYSTE', 'DEVELOPPEUR')),
    actif               BOOLEAN       NOT NULL DEFAULT TRUE,
    tentatives_echouees INTEGER       NOT NULL DEFAULT 0,
    bloque_jusqu_a      TIMESTAMPTZ,
    date_creation       TIMESTAMPTZ   NOT NULL
);

CREATE TABLE version_politique (
    id                  UUID PRIMARY KEY,
    numero              INTEGER       NOT NULL UNIQUE,
    nom_politique       VARCHAR(100)  NOT NULL,
    nombre_regles       INTEGER       NOT NULL,
    texte_dsl_complet   TEXT          NOT NULL,
    politique_json      JSONB         NOT NULL,
    deposee_par         UUID          REFERENCES utilisateur (id),
    date_depot          TIMESTAMPTZ   NOT NULL,
    deployee_par        UUID          REFERENCES utilisateur (id),
    date_activation     TIMESTAMPTZ,
    active              BOOLEAN       NOT NULL DEFAULT FALSE
);
-- Une seule version active à la fois.
CREATE UNIQUE INDEX ux_version_politique_active ON version_politique (active) WHERE active;

CREATE TABLE proposition_regle (
    id                  UUID PRIMARY KEY,
    auteur_id           UUID          NOT NULL REFERENCES utilisateur (id),
    relecteur_id        UUID          REFERENCES utilisateur (id),
    version_id          UUID          REFERENCES version_politique (id),
    titre               VARCHAR(150)  NOT NULL,
    texte_dsl           TEXT          NOT NULL,
    statut              VARCHAR(20)   NOT NULL CHECK (statut IN
                        ('BROUILLON', 'SOUMISE', 'EN_REVUE', 'VALIDEE', 'DEPLOYEE', 'RETIREE', 'REFUSEE')),
    motif_refus         TEXT,
    date_creation       TIMESTAMPTZ   NOT NULL,
    date_soumission     TIMESTAMPTZ,
    date_decision       TIMESTAMPTZ,
    CONSTRAINT ck_proposition_motif_refus CHECK (statut <> 'REFUSEE' OR (motif_refus IS NOT NULL AND motif_refus <> ''))
);
CREATE INDEX ix_proposition_statut ON proposition_regle (statut);

CREATE TABLE "analyse" (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    version_id          UUID          REFERENCES version_politique (id),
    url                 TEXT          NOT NULL,
    hote                VARCHAR(255)  NOT NULL,
    score               INTEGER       NOT NULL,
    verdict             VARCHAR(10)   NOT NULL CHECK (verdict IN ('SUR', 'SUSPECT', 'DANGEREUX')),
    decision            VARCHAR(12)   NOT NULL,
    canal               VARCHAR(12)   NOT NULL,
    duree_ms            DOUBLE PRECISION NOT NULL,
    date_analyse        TIMESTAMPTZ   NOT NULL
);
CREATE INDEX ix_analyse_date ON "analyse" (date_analyse);
CREATE INDEX ix_analyse_verdict ON "analyse" (verdict);

CREATE TABLE declenchement (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    analyse_id          BIGINT        NOT NULL REFERENCES "analyse" (id) ON DELETE CASCADE,
    regle               VARCHAR(100)  NOT NULL,
    score               INTEGER       NOT NULL,
    raisons             TEXT          NOT NULL
);
CREATE INDEX ix_declenchement_analyse ON declenchement (analyse_id);

CREATE TABLE entree_liste_noire (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    source              VARCHAR(20)   NOT NULL,
    valeur              VARCHAR(2048) NOT NULL,
    ajoute_par          UUID          REFERENCES utilisateur (id),
    date_ajout          TIMESTAMPTZ   NOT NULL,
    CONSTRAINT ux_liste_noire_source_valeur UNIQUE (source, valeur)
);

-- Insertion seule : jamais modifié ni supprimé par l'application.
CREATE TABLE journal_audit (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    utilisateur_id      UUID          REFERENCES utilisateur (id),
    action              VARCHAR(50)   NOT NULL,
    cible               VARCHAR(255),
    date_action         TIMESTAMPTZ   NOT NULL
);
CREATE INDEX ix_journal_audit_date ON journal_audit (date_action);
