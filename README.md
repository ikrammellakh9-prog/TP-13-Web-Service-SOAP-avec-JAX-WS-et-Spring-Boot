# TP 13 : Web Service SOAP avec JAX-WS et Spring Boot

Implémentation d'un service web SOAP (`BanqueWS`) avec **Spring Boot 3.2.0**, **Apache CXF 4.0.2**, **Spring Data JPA** et **H2 Database**.

## Structure du projet

```text
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── config/
│   │   │   └── CxfConfig.java
│   │   ├── entities/
│   │   │   ├── Compte.java
│   │   │   └── TypeCompte.java
│   │   ├── repositories/
│   │   │   └── CompteRepository.java
│   │   ├── ws/
│   │   │   └── CompteSoapService.java
│   │   └── DemoApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/demo/
        ├── DemoApplicationTests.java
        └── SoapServiceTest.java
```

## Technologies et dépendances

- **Java 21** / **Maven**
- **Spring Web** (`spring-boot-starter-web`)
- **Spring Data JPA** (`spring-boot-starter-data-jpa`)
- **H2 Database** (`h2`, base en mémoire `jdbc:h2:mem:testdb`)
- **Lombok** (`lombok`)
- **Spring Boot DevTools** (`spring-boot-devtools`)
- **Apache CXF** (`cxf-core:4.0.2`, `cxf-spring-boot-starter-jaxws:4.0.2`)

## Configuration (`application.properties`)

- Port serveur : `8082`
- Console H2 : `http://localhost:8082/h2-console` (`JDBC URL`: `jdbc:h2:mem:testdb`, `User Name`: `sa`, mot de passe vide)
- Endpoint SOAP : `http://localhost:8082/services/ws`
- WSDL : `http://localhost:8082/services/ws?wsdl`

## Exécution et tests

```bash
mvn clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Opérations SOAP exposées par `CompteSoapService` (`BanqueWS`) :
- `getComptes()` : retourne la liste de tous les comptes
- `getCompteById(id)` : retourne un compte par son identifiant
- `createCompte(solde, type)` : crée un compte (`COURANT` ou `EPARGNE`)
- `deleteCompte(id)` : supprime un compte par son identifiant

## Captures d'écran

### 1. WSDL généré par Apache CXF (`/services/ws?wsdl`)
![WSDL Apache CXF](screenshots/01-wsdl.png)

### 2. Console H2 (`/h2-console`)
![Console H2](screenshots/02-h2-console.png)

### 3. Tests des opérations SOAP (`createCompte`, `getComptes`, `getCompteById`, `deleteCompte`)
![Tests des opérations SOAP](screenshots/03-soap-tests.png)
