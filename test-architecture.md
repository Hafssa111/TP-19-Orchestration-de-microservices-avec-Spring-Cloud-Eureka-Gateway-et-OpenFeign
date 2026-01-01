# Tests de validation de l'architecture microservices

## Ordre de démarrage recommandé

1. **Eureka Server** (port 8761)
2. **Service Client** (port 8088)
3. **Service Voiture** (port 8089)
4. **Gateway** (port 8888)

## Tests à effectuer

### 1. Vérification Eureka
- Ouvrir http://localhost:8761/
- Vérifier que les 3 services sont enregistrés :
  - SERVICE-CLIENT
  - SERVICE-VOITURE
  - GATEWAY

### 2. Tests Service Client (direct)
```bash
# Lister tous les clients
curl http://localhost:8088/api/clients

# Obtenir un client spécifique
curl http://localhost:8088/api/client/1

# Créer un nouveau client
curl -X POST http://localhost:8088/api/clients \
  -H "Content-Type: application/json" \
  -d '{"nom":"Nouveau Client","age":25}'
```

### 3. Tests Service Voiture (direct)
```bash
# Lister toutes les voitures
curl http://localhost:8089/api/voitures

# Obtenir une voiture avec son client
curl http://localhost:8089/api/voitures/1

# Lister les voitures d'un client
curl http://localhost:8089/api/voitures/client/1
```

### 4. Tests via Gateway
```bash
# Service Client via Gateway
curl http://localhost:8888/api/clients
curl http://localhost:8888/api/client/1

# Service Voiture via Gateway
curl http://localhost:8888/api/voitures
curl http://localhost:8888/api/voitures/1
curl http://localhost:8888/api/voitures/client/1

# Accès dynamique via nom de service
curl http://localhost:8888/SERVICE-CLIENT/api/clients
curl http://localhost:8888/SERVICE-VOITURE/api/voitures
```

### 5. Tests de communication inter-services

Le service-voiture doit pouvoir :
- Appeler le service-client via OpenFeign
- Récupérer les informations du client lors de la consultation d'une voiture
- Afficher les données complètes (voiture + client)

### 6. Vérification bases de données H2

**Service Client :**
- URL : http://localhost:8088/h2-console
- JDBC URL : jdbc:h2:mem:testdb
- Vérifier les tables : CLIENT

**Service Voiture :**
- URL : http://localhost:8089/h2-console
- JDBC URL : jdbc:h2:mem:testdb
- Vérifier les tables : VOITURE

### 7. Tests de résilience

- Arrêter le service-client et vérifier que le service-voiture gère l'erreur
- Arrêter un service et vérifier que Eureka le détecte
- Redémarrer un service et vérifier qu'il se ré-enregistre

## Résultats attendus

### Données initiales

**Clients :**
```json
[
  {"id":1,"nom":"Rabab SELIMANI","age":23},
  {"id":2,"nom":"Amal RAMI","age":22},
  {"id":3,"nom":"Samir SAFI","age":22}
]
```

**Voitures (avec clients) :**
```json
[
  {
    "id":1,"marque":"Toyota","matricule":"A 25 333","model":"Corolla","clientId":1,
    "client":{"id":1,"nom":"Rabab SELIMANI","age":23}
  },
  {
    "id":2,"marque":"Renault","matricule":"B 6 3456","model":"Megane","clientId":1,
    "client":{"id":1,"nom":"Rabab SELIMANI","age":23}
  },
  {
    "id":3,"marque":"Peugeot","matricule":"A 55 4444","model":"301","clientId":2,
    "client":{"id":2,"nom":"Amal RAMI","age":22}
  }
]
```

## Validation finale

✅ Eureka Server fonctionne et enregistre les services
✅ Service Client expose les endpoints CRUD
✅ Service Voiture expose les endpoints CRUD
✅ Communication inter-services via OpenFeign fonctionne
✅ Gateway route correctement les requêtes
✅ Routage dynamique via noms de services fonctionne
✅ Load balancing client-side est opérationnel
✅ Bases de données H2 sont peuplées
✅ Monitoring via Actuator est disponible

L'architecture microservices est maintenant complètement opérationnelle !
