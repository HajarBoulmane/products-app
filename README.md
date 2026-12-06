# Orders App : Système distribué (Event Sourcing + CQRS)
 
Application de gestion de commandes de produits appartenant à des clients, basée sur une architecture
micro-services pilotée par les événements.
 
**Stack :** Spring Boot 3.3, Spring Cloud (Eureka, Config, Gateway), Axon Framework + Axon Server,
MySQL, Kafka + Kafka Streams, Angular 17, Keycloak (OAuth2 / OIDC), Docker Compose.
 
## Architecture technique
 
![Architecture technique](screens/architecture.png)
 
| Composant | Port | Rôle |
|---|---|---|
| angular-front | 4200 | Application web |
| gateway-service | 8888 | Point d'entrée unique, routage via Eureka |
| discovery-service | 8761 | Eureka |
| config-service | 9999 | Spring Cloud Config (dépôt Git `config-repo`) |
| customer-service | 8081 | Clients (commande + query) |
| inventory-service | 8082 | Catégories et produits (commande + query) |
| order-service | 8083 | Commandes et lignes de commande (commande + query), publie sur Kafka |
| analytics-service | 8084 | Kafka Streams : nombre et total des commandes sur une fenêtre de 5 s |
| Axon Server | 8024 / 8124 | Event Store, command bus, query bus |
| Kafka | 9092 | Broker |
| MySQL | 3306 | Bases de lecture (customer_db, inventory_db, order_db) |
| Keycloak | 8180 | Authentification (realm `orders-realm`) |
 
Chaque micro-service est découplé en une partie **Command** (aggregate, commands, events, stockés dans
Axon Server) et une partie **Query** (projection des événements dans MySQL, query handlers).
 
## Diagramme de classes
 
![Diagramme de classes](screens/class-diagram.png)
 
## Sécurité
 
- Realm `orders-realm`, client public `orders-client`
- Rôles : `USER` (lecture), `ADMIN` (lecture + écriture)
- Utilisateurs de test : `user1` / `1234` (USER), `admin1` / `1234` (USER + ADMIN)
- Chaque micro-service est un Resource Server (JWT), `/commands/**` exige ADMIN, `/queries/**` exige USER ou ADMIN
 
## Lancer avec Docker (recommandé)
 
Prérequis : Docker, 8 Go de RAM libres.
 
```bash
docker compose up -d --build
docker compose ps
```
 
Attendre 2 à 3 minutes, puis ouvrir http://localhost:4200.
Eureka : http://localhost:8761, Axon Server : http://localhost:8024, Keycloak : http://localhost:8180 (admin / admin).
 
## Lancer en local (IntelliJ ou terminal)
 
1. `docker compose -f docker-compose.infra.yml up -d` (MySQL, Axon Server, Kafka)
2. Keycloak sur le port 8180, puis importer `keycloak/orders-realm.json`
3. Démarrer dans cet ordre : discovery-service, config-service, customer-service, inventory-service,
   order-service, analytics-service, gateway-service
4. Front : `cd angular-front && npm install && ng serve`
 
## Endpoints
 
| Service | Commandes | Queries |
|---|---|---|
| customer | `POST /commands/customers/create`, `PUT /commands/customers/update/{id}` | `GET /queries/customers/all`, `/byId/{id}` |
| inventory | `/commands/categories/...`, `/commands/products/...` (create, update) | `/queries/categories/...`, `/queries/products/...` |
| order | `POST /commands/orders/create`, `PUT /commands/orders/updateStatus/{id}` | `/queries/orders/all`, `/byId/{id}`, `/byCustomer/{customerId}` |
| analytics | - | `GET /analytics` (SSE), page `http://localhost:8084/index.html` |
 
## Tests rapides
 
```bash
URL=http://localhost:8180/realms/orders-realm/protocol/openid-connect/token
TOKEN=$(curl -s -X POST $URL -d grant_type=password -d client_id=orders-client \
  -d username=admin1 -d password=1234 | python3 -c "import sys,json;print(json.load(sys.stdin)['access_token'])")
 
curl -X POST http://localhost:8888/commands/customers/create \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"name":"Hajar","address":"Mohammedia","email":"hajar@mail.com","phone":"0600000000"}'
 
curl -H "Authorization: Bearer $TOKEN" http://localhost:8888/queries/customers/all
```
 
## Captures d'écran
 
### Event Sourcing : événements stockés dans Axon Server
![Axon Server](screens/axon.png)
 
### Micro-services métier (Swagger)
**customer-service**
 
![Swagger customer-service](screens/swagger-customer.png)
 
**inventory-service**
 
![Swagger inventory-service](screens/swagger-inventory.png)
 
**order-service**
 
![Swagger order-service](screens/swagger-order.png)
 
### Services techniques
**Eureka : services enregistrés**
 
![Eureka](screens/eureka.png)
 
**Config Server : configuration servie depuis le dépôt Git**
 
![Config Server](screens/config.png)
 
### Sécurité : Keycloak
![Keycloak](screens/keycloak.png)
 
### Frontend Angular
![Angular](screens/front.png)
 
## Structure du dépôt
 
```
customer-service/  inventory-service/  order-service/    micro-services métier
analytics-service/                                       Kafka Streams
discovery-service/ config-service/ gateway-service/      services techniques
config-repo/                                             dépôt Git de configuration
angular-front/                                           frontend
keycloak/orders-realm.json                               realm à importer
docs/                                                    diagrammes (PNG + sources PlantUML)
screens/                                                 captures d'écran
docker-compose.yml  docker-compose.infra.yml
```
 
## Dépannage
 
- Un service redémarre au début : normal, il attend le config-service et MySQL (`restart: on-failure`).
- `401` : token absent ou expiré. `403` : rôle insuffisant (USER sur une commande).
- Port 8180 déjà pris : arrêter le Keycloak local avant `docker compose up`.
- Version de Spring Boot : rester en 3.3.x (Axon 4.10 n'est pas compatible avec Boot 4).
 
