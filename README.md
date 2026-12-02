# Scrum Manager

Application web de gestion de projets en Scrum, réalisée seul dans le cadre d'un projet à l'ENSA Agadir (janvier 2026).

Elle couvre le cycle d'un projet Scrum : product backlog, epics, user stories, sprints et tâches techniques. Chaque utilisateur a un rôle (Product Owner, Scrum Master ou Développeur), et l'accès aux fonctionnalités dépend de ce rôle.

## Fonctionnalités

- Inscription et connexion avec un token JWT
- Product Owner : gestion des product backlogs, des epics et des user stories (priorité, critères d'acceptation)
- Scrum Master : création des sprints, affectation des user stories et des tâches, suivi de l'avancement
- Développeur : création des tâches techniques et mise à jour de leur statut (TO_DO, puis DONE)
- Rapport de sprint sur le tableau de bord

## Technologies

- Backend : Java 17, Spring Boot, Spring Security, JWT (jjwt), Spring Data JPA, MySQL, Lombok
- Frontend : HTML, CSS et JavaScript, sans framework
- Tests : tests unitaires des services avec JUnit

## Organisation du code

```
projetFA/            API REST Spring Boot (controllers, services, repositories, entités, sécurité)
projetFA_frontend/   interface web qui appelle l'API
*.puml               diagrammes de classes (PlantUML)
*.pdf                documentation technique et manuel utilisateur
```

## Lancer le projet

Prérequis : Java 17 et un serveur MySQL en local.

1. Définir les variables d'environnement :
   - `DB_PASSWORD` : mot de passe MySQL (et `DB_USERNAME` si ce n'est pas `root`)
   - `JWT_SECRET` : clé en base64 d'au moins 256 bits, par exemple générée avec `openssl rand -base64 32`

2. Démarrer l'API (port 8080) :
   ```
   cd projetFA
   ./mvnw spring-boot:run
   ```
   La base `demo_db` est créée automatiquement au premier lancement.

3. Ouvrir `projetFA_frontend/index.html` dans un navigateur, créer un compte avec l'un des trois rôles, puis se connecter.

## Documentation

La documentation technique (architecture, diagrammes UML) et le manuel utilisateur sont dans les deux PDF à la racine du dépôt.

## Auteur

Efrayim Abou, élève ingénieur en développement logiciel à l'ENSA Agadir
[linkedin.com/in/efrayim-abou](https://www.linkedin.com/in/efrayim-abou)
