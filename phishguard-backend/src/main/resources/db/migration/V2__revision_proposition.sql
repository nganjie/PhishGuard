-- Verrouillage optimiste des propositions : deux décisions simultanées sur la même proposition sont refusées (409).
ALTER TABLE proposition_regle ADD COLUMN revision BIGINT NOT NULL DEFAULT 0;
