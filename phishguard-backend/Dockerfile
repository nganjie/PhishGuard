# syntax=docker/dockerfile:1
# Image du backend PhishGuard. Contexte de construction : la racine du dépôt
#   docker build -f phishguard-backend/Dockerfile -t phishguard-backend .
# (docker compose s'en charge, voir docker-compose.yml).
# La base de données n'est pas dans l'image : PostgreSQL de la machine hôte (PHISHGUARD_DB_URL).

# --- Étape 1 : compilation du moteur et du backend (tests exécutés hors image, par mvn verify)
FROM maven:3.9-eclipse-temurin-21 AS construction
WORKDIR /src
COPY pom.xml .
COPY phishguard-idm/phishguard-engine/pom.xml phishguard-idm/phishguard-engine/pom.xml
COPY phishguard-idm/phishguard-engine/src phishguard-idm/phishguard-engine/src
COPY phishguard-idm/phishguard-engine/src-gen phishguard-idm/phishguard-engine/src-gen
COPY phishguard-idm/phishguard-engine/jeux phishguard-idm/phishguard-engine/jeux
COPY phishguard-idm/exemples phishguard-idm/exemples
COPY phishguard-backend/pom.xml phishguard-backend/pom.xml
COPY phishguard-backend/src/main phishguard-backend/src/main
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -q -pl phishguard-backend -am -DskipTests package

# --- Étape 2 : exécution (JRE seul, utilisateur sans privilège)
FROM eclipse-temurin:21-jre-alpine
RUN addgroup -S phishguard && adduser -S -G phishguard phishguard
WORKDIR /app
COPY --from=construction /src/phishguard-backend/target/phishguard-backend.jar app.jar
COPY phishguard-idm/phishguard-engine/listes listes
ENV PHISHGUARD_LISTES=/app/listes \
    JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"
USER phishguard
EXPOSE 8080
HEALTHCHECK --interval=15s --timeout=3s --start-period=40s --retries=3 \
    CMD wget -qO- http://127.0.0.1:8080/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
