# TP 19 : Orchestration de microservices avec Spring Cloud: Eureka, Gateway et OpenFeign

## Architecture

Ce projet implémente une architecture microservices complète avec les composants suivants :

- **Eureka Server** (port 8761) : Service de découverte et registre
- **Service Client** (port 8088) : Microservice de gestion des clients
- **Service Voiture** (port 8089) : Microservice de gestion des voitures
- **Gateway** (port 8888) : API Gateway pour le routage des requêtes

## Démarrage des services

1. **Démarrer Eureka Server**
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```
   Accès : http://localhost:8761/

2. **Démarrer Service Client**
   ```bash
   cd service-client
   mvn spring-boot:run
   ```
   Accès direct : http://localhost:8088/api/clients

3. **Démarrer Service Voiture**
   ```bash
   cd service-voiture
   mvn spring-boot:run
   ```
   Accès direct : http://localhost:8089/api/voitures

4. **Démarrer Gateway**
   ```bash
   cd gateway
   mvn spring-boot:run
   ```
   Accès : http://localhost:8888/

## Tests des endpoints

### Via Gateway (recommandé)

**Endpoints Service Client :**
- GET http://localhost:8888/api/clients - Lister tous les clients
- GET http://localhost:8888/api/client/1 - Obtenir un client par ID
- POST http://localhost:8888/api/clients - Créer un nouveau client

**Endpoints Service Voiture :**
- GET http://localhost:8888/api/voitures - Lister toutes les voitures
- GET http://localhost:8888/api/voitures/1 - Obtenir une voiture avec son client
- GET http://localhost:8888/api/voitures/client/1 - Lister les voitures d'un client
- POST http://localhost:8888/api/voitures/1 - Créer une voiture pour un client

### Via accès direct aux services

**Service Client :**
- GET http://localhost:8088/api/clients
- GET http://localhost:8088/api/client/1

**Service Voiture :**
- GET http://localhost:8089/api/voitures
- GET http://localhost:8089/api/voitures/1

## Accès dynamique via Eureka

Vous pouvez également accéder aux services via leur nom logique :
- http://localhost:8888/SERVICE-CLIENT/api/clients
- http://localhost:8888/SERVICE-VOITURE/api/voitures

## Console H2

Les deux services utilisent une base de données H2 en mémoire :
- Service Client : http://localhost:8088/h2-console
- Service Voiture : http://localhost:8089/h2-console

URL JDBC : `jdbc:h2:mem:testdb`
Username : `sa`
Password : (vide)

## Vérification dans Eureka

Ouvrez http://localhost:8761/ pour vérifier que :
- SERVICE-CLIENT est enregistré
- SERVICE-VOITURE est enregistré
- Gateway est enregistrée

## Données de test

Les services sont pré-remplis avec des données de test :

**Clients :**
1. Rabab SELIMANI (23 ans)
2. Amal RAMI (22 ans)
3. Samir SAFI (22 ans)

**Voitures :**
- Toyota Corolla (A 25 333) - Client : Amal RAMI
- Renault Megane (B 6 3456) - Client : Amal RAMI
- Peugeot 301 (A 55 4444) - Client : Rabab SELIMANI

## Architecture de communication

1. Client → Gateway → Service Client/Voiture
2. Service Voiture → OpenFeign → Service Client
3. Tous les services s'enregistrent auprès d'Eureka
4. Gateway utilise Eureka pour le routage dynamique (load balancing)
