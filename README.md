# LAB 11 – Product API

## Présentation

Dans ce TP, j'ai travaillé sur la création et le déploiement d'une API REST de gestion des produits avec trois technologies différentes : **Spring Boot, Express.js et Laravel**.

L'objectif est de comparer ces technologies et de tester les API avec Docker, Swagger et Postman.

## Technologies utilisées

- Java / Spring Boot
- Node.js / Express.js
- PHP / Laravel
- MySQL
- Docker & Docker Compose
- Swagger / OpenAPI
- Postman

## Fonctionnalités

- Afficher la liste des produits.
- Ajouter un nouveau produit.
- Modifier le prix d'un produit.
- Protéger les API avec une clé API.
- Tester les endpoints avec Postman.
- Consulter la documentation avec Swagger.
- Exécuter les services avec Docker.

## Lancement du projet

Cloner le projet :

```bash
git clone <URL-DU-REPOSITORY>
```

Entrer dans le dossier :

```bash
cd lab11
```

Lancer les conteneurs :

```bash
docker compose up -d --build
```

Vérifier les services :

```bash
docker compose ps
```

## Documentation Swagger

| API | URL |
|---|---|
| Spring Boot | http://localhost:8081/swagger-ui.html |
| Express.js | http://localhost:8082/api-docs |
| Laravel | http://localhost:8083/api/documentation |

## Screens
<img width="544" height="79" alt="Capture d&#39;écran 2026-12-16 153634" src="https://github.com/user-attachments/assets/fb0fda95-5b3a-40f4-9a95-c567a1dd5d90" />
<img width="510" height="475" alt="Capture d&#39;écran 2026-12-16 153643" src="https://github.com/user-attachments/assets/74b74521-66bd-4662-846b-fef626136421" />
<img width="960" height="377" alt="Capture d&#39;écran 2026-12-16 153649" src="https://github.com/user-attachments/assets/befdda24-aefe-4d6a-8d16-0e1e7b4f04a4" />
<img width="545" height="392" alt="Capture d&#39;écran 2026-12-16 153658" src="https://github.com/user-attachments/assets/68536fb9-4bb9-4111-a4d0-1982260d66c0" />
<img width="501" height="254" alt="Capture d&#39;écran 2026-12-16 153704" src="https://github.com/user-attachments/assets/8d85efa8-eee5-41b9-b6f9-30d52651b686" />


