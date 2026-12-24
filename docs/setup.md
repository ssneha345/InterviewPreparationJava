# Local setup

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer
- Docker with the Compose plugin, or a MongoDB server

## Start MongoDB

From the project root:

```bash
docker compose up -d mongodb
```

The Compose file starts MongoDB on `localhost:27017` and stores its data in a
named Docker volume. It is intended for local development; do not expose this
unauthenticated database to an untrusted network.

## Run the application

```bash
mvn spring-boot:run
```

The REST API listens on `http://localhost:8080`. To use another MongoDB
connection string, set `MONGODB_URI`. The server port can be changed with
`SERVER_PORT`.

Build the executable JAR with:

```bash
mvn clean package
```
