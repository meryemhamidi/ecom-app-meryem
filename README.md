# 🛒 E‑Commerce Microservices & Chatbot - Spring Cloud / Kafka / Angular

## 📋 Table des Matières

- [📖 À Propos du Projet](#-à-propos-du-projet)
- [🏗️ Architecture du Système](#️-architecture-du-système)
- [🔧 Technologies Utilisées](#-technologies-utilisées)
- [📂 Structure du Projet](#-structure-du-projet)
- [🚀 Démarrage Rapide](#-démarrage-rapide)
- [⚙️ Configuration](#️-configuration)
- [📡 API Endpoints](#-api-endpoints)
- [📚 Ressources Pédagogiques](#-ressources-pédagogiques)
- [👤 Auteur](#-auteur)

---

## 📖 À Propos du Projet

Plateforme e‑commerce académique bâtie sur une architecture microservices avec **Spring Boot / Spring Cloud**, un **bus Kafka** pour les événements d’achats, une **UI Angular** et un **chatbot Spring AI** (OpenAI + Telegram). L’ensemble est orchestré par **Docker Compose** avec **Keycloak** pour la sécurité et un **Config Server** centralisé.

### Fonctionnalités Principales

- 🧭 **API Gateway + Discovery** : routage dynamique et découverte de services via Eureka
- ⚙️ **Config Server** : configuration centralisée (profils dev/prod) chargée au démarrage
- 👥 **Services Métiers** : clients, inventaire, fournisseurs, facturation, analytics
- 📤 **Facturation → Kafka** : émission d’événements `orders-topic` lors de la création de factures
- 📊 **Analytics** : consommation des événements Kafka et persistance des métriques
- 🛡️ **Sécurité Keycloak** : Resource Server (JWT) sur les services exposés
- 💬 **Chatbot Spring AI** : endpoint REST et connecteur Telegram (OPENAI_API_KEY requis)
- 🌐 **Frontend Angular** : interface web consommant l’API Gateway

### Objectifs Pédagogiques

- ✅ Maîtriser Spring Cloud (Config, Gateway, Eureka, OpenFeign)
- ✅ Illustrer un flux événementiel avec Kafka + Spring Cloud Stream
- ✅ Déployer un ensemble cohérent via Docker Compose
- ✅ Intégrer l’authentification OAuth2/Keycloak côté backend et frontend
- ✅ Expérimenter Spring AI pour un chatbot connecté au domaine e‑commerce

---

## 🏗️ Architecture du Système

```text
┌──────────────────────────────────────────────────────────────────────────┐
│                    ARCHITECTURE E-COM MICRO-SERVICES                     │
├──────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  [ Frontend Angular ]  ──▶  [ API Gateway ]  ──▶  Services métiers      │
│                                  │                (Customer, Inventory,  │
│                                  │                 Billing, Supplier,    │
│                                  │                 Analytics)            │
│                                  ▼                                       │
│                           [ Eureka Discovery ]                           │
│                                  │                                       │
│                           [ Config Server ]                              │
│                                  │                                       │
│                                  ▼                                       │
│                           [ Keycloak (JWT) ]                             │
│                                                                          │
│  Billing Service ──(orders-topic)──▶ Kafka ──▶ Analytics Service        │
│                                                                          │
│  Chatbot Spring AI (REST / Telegram) ──▶ Gateway ──▶ Domain Services    │
│                                                                          │
└──────────────────────────────────────────────────────────────────────────┘
```

### Flux de Données (Kafka)

```text
Billing (StreamBridge) ──▶ orders-topic ──▶ Analytics Consumer ──▶ DB Metrics
```

### Ports & Services (Docker Compose)

| Service | Port | Rôle |
| --- | --- | --- |
| Keycloak | 8080 | IAM / JWT Realm importé |
| Config Server | 9999 | Serveur de configuration Spring Cloud |
| Eureka Discovery | 8761 | Registre de services |
| API Gateway | 8888 | Point d’entrée HTTP |
| Customer / Inventory / Billing / Supplier / Analytics | 8080 (par service) | REST + Data REST + Stream |
| Frontend Angular | 4200 | UI web construite en image NGINX |
| Chatbot Spring AI | 8080 | Endpoint /chat et connecteur Telegram |
| Kafka | 9092 | Bus d’événements |
| Zookeeper | 2181 | Coordonnateur Kafka |
| Postgres (Keycloak) | 5432 interne | Base Keycloak |

---

## 🔧 Technologies Utilisées

### Backend & Messaging

| Technologie | Version | Description |
| --- | --- | --- |
| **Java** | 21 (LTS) | Langage principal |
| **Spring Boot** | 3.5.7 | Services REST & Data |
| **Spring Cloud** | 2025.0.0 | Config, Gateway, Eureka, OpenFeign |
| **Spring Cloud Stream** | Kafka binder | Publication/consommation d’événements |
| **Spring AI** | - | Chatbot OpenAI & Telegram |

### Écosystème Kafka

| Technologie | Description |
| --- | --- |
| **Apache Kafka** | Bus d’événements (orders-topic) |
| **Zookeeper** | Coordination Kafka |

### Sécurité & IAM

| Technologie | Description |
| --- | --- |
| **Keycloak** | Serveur d’identité (realm importé) |
| **OAuth2 Resource Server** | Protection JWT sur les services |

### Frontend & UX

| Technologie | Description |
| --- | --- |
| **Angular** 19 | SPA e‑commerce |
| **Bootstrap / Icons** | UI components |

### Infrastructure

| Technologie | Description |
| --- | --- |
| **Docker / Docker Compose** | Build & orchestration multi-service |
| **PostgreSQL** | Stockage Keycloak |
| **H2** | Bases embarquées pour services métiers |

---

## 📂 Structure du Projet

```text
final_project_hamidi/
├── docker-compose.yml                         # Orchestration complète
├── ecom-app-backend-hamidi/                   # Monorepo Spring Cloud
│   ├── config-service/                        # Serveur de config
│   ├── discovery-service/                     # Eureka
│   ├── gateway-service/                       # API Gateway
│   ├── customer-service/                      # Customers (Data REST)
│   ├── inventory-service/                     # Produits & stocks
│   ├── billing-service/                       # Factures + Kafka producer
│   ├── supplier-service/                      # Fournisseurs
│   └── analytics-service/                     # Consommation Kafka
├── ecom-app-config-repo/                      # Config centralisée (.properties)
├── ecom-app-frontend-hamidi/                  # Frontend Angular
├── ecom-app-chatbot-hamidi/                   # Chatbot Spring AI + Telegram
├── ecom-app-kafka-hamidi/                     # Module démo Kafka Streams
└── keycloak/realm-export.json                 # Realm préconfiguré
```

---

## 🚀 Démarrage Rapide

### Prérequis

| Outil | Version | Vérification |
| --- | --- | --- |
| **Java JDK** | 21+ | `java -version` |
| **Maven** | 3.9+ | `mvn -version` |
| **Node.js / npm** | 18+ | `node -v` / `npm -v` |
| **Docker Desktop** | Latest | `docker --version` |
| **RAM** | 6 GB+ | Recommandé pour Kafka + Keycloak |

### Étape 1 : Variables d’environnement (chatbot)

```bash
set OPENAI_API_KEY=sk-...
set TELEGRAM_TOKEN=123:ABC
```

### Étape 2 : Lancer tout avec Docker Compose

```bash
docker-compose up -d
# vérifier les conteneurs
docker-compose ps
```

### Étape 3 : Accéder aux principaux services

| Action | URL | Description |
| --- | --- | --- |
| Eureka Dashboard | [http://localhost:8761](http://localhost:8761) | Découverte des services |
| API Gateway | [http://localhost:8888](http://localhost:8888) | Point d’entrée (routage) |
| Frontend Angular | [http://localhost:4200](http://localhost:4200) | UI e‑commerce |
| Keycloak | [http://localhost:8080](http://localhost:8080) | Auth / realm importé |
| Chatbot REST | [http://localhost:8080/chat?query=hello](http://localhost:8080/chat?query=hello) | Réponse Spring AI |

### Développement local (sans Docker)

```bash
# Depuis ecom-app-backend-hamidi
mvn -pl config-service -am spring-boot:run
mvn -pl discovery-service -am spring-boot:run
mvn -pl gateway-service -am spring-boot:run
mvn -pl customer-service -am spring-boot:run
mvn -pl inventory-service -am spring-boot:run
mvn -pl billing-service -am spring-boot:run
mvn -pl supplier-service -am spring-boot:run
mvn -pl analytics-service -am spring-boot:run

# Frontend
cd ecom-app-frontend-hamidi
npm install
npm start
```

---

## ⚙️ Configuration

### Extrait Config Server (billing-service.properties)

```properties
spring.application.name=billing-service
server.port=8083
spring.data.rest.base-path=/api
spring.datasource.url=jdbc:h2:mem:bills-db
spring.jpa.hibernate.ddl-auto=update
management.endpoints.web.exposure.include=*

# Kafka producer -> orders topic
spring.cloud.stream.bindings.billing-out-0.destination=orders-topic
spring.cloud.stream.bindings.billing-out-0.content-type=application/json
```

### Docker Compose (extrait build/backends)

```yaml
config-service:
  build:
    context: ./ecom-app-backend-hamidi
    dockerfile: Dockerfile
    args:
      SERVICE: config-service
  ports: ["9999:9999"]

gateway-service:
  build:
    context: ./ecom-app-backend-hamidi
    dockerfile: Dockerfile
    args:
      SERVICE: gateway-service
  ports: ["8888:8888"]

frontend:
  build:
    context: ./ecom-app-frontend-hamidi
  ports: ["4200:80"]
```

### Kafka Topic

| Topic | Producteur | Consommateur |
| --- | --- | --- |
| **orders-topic** | Billing Service (StreamBridge) | Analytics Service (Consumer) |

---

## 📡 API Endpoints

### API Gateway (routées vers services)

| Méthode | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/customers` | Liste des clients (Customer Service) |
| GET | `/api/products` | Produits et stocks (Inventory Service) |
| GET | `/api/bills/{id}` | Détail facture enrichi (Billing Service) |
| GET | `/chat?query=...` | Chatbot Spring AI (Chatbot Service) |

> Note : Les services métiers exposent leurs propres chemins `/api` via Spring Data REST; l’API Gateway applique OAuth2/Keycloak.

### Exemple d’utilisation

```bash
curl http://localhost:8888/api/customers
curl http://localhost:8888/api/products
curl "http://localhost:8888/api/bills/1"
curl "http://localhost:8080/chat?query=Hello"
```

### Format des événements Kafka (orders-topic)

```json
{
  "billId": 1,
  "customerId": 5,
  "createdAt": "2025-01-14T20:00:00Z"
}
```

---

## 📚 Ressources Pédagogiques

| Ressource | Lien | Usage |
| --- | --- | --- |
| Spring Cloud | https://spring.io/projects/spring-cloud | Config, Gateway, Eureka |
| Spring Cloud Stream | https://spring.io/projects/spring-cloud-stream | Kafka binder |
| Apache Kafka Docs | https://kafka.apache.org/documentation/ | Messaging |
| Keycloak Docs | https://www.keycloak.org/documentation | IAM |
| Spring AI | https://docs.spring.io/spring-ai/reference/ | Chatbot |
| Angular | https://angular.dev/ | Frontend |

---

## 👤 Auteur

<div align="center">

**Meryem HAMIDI**  
Étudiante en 5ème année Ingénierie Informatique et Réseaux (5IIR)  
École Marocaine des Sciences de l'Ingénieur (EMSI)

[![GitHub](https://img.shields.io/badge/GitHub-MeryemHamidi-181717?style=for-the-badge&logo=github)](https://github.com/MeryemHamidi)

</div>
