# Ecosistema Fintech de Microservicios

Trabajo final desarrollado con Java y Spring Cloud. El sistema separa la gestión de clientes y productos financieros en servicios independientes, centraliza su configuración y utiliza Eureka para el descubrimiento.

## Arquitectura

```text
                           ┌──────────────────┐
                           │  config-server   │ :8888
                           └────────┬─────────┘
                                    │ configuración
                  ┌─────────────────┼─────────────────┐
                  ▼                 ▼                 ▼
        ┌────────────────┐ ┌────────────────┐ ┌────────────────┐
        │ eureka-server  │ │customer-service│ │product-service │
        │     :8761      │ │     :8081      │ │     :8082      │
        └────────────────┘ └───────┬────────┘ └───────▲────────┘
                                    │      OpenFeign   │
                                    └──────────────────┘
```

- **config-server:** lee las configuraciones centralizadas de `config-repo/` desde Git.
- **eureka-server:** registra y descubre las instancias disponibles.
- **customer-service:** administra clientes individuales y jurídicos.
- **product-service:** administra productos financieros. `Product` es abstracta y `Account` es su primer subtipo.

Cada servicio de negocio tiene su propia base. `product-service` guarda `customerId` como referencia externa, sin foreign key ni relación JPA con customer-service.

## Tecnologías

- Java 21
- Spring Boot 4.1.1
- Spring Cloud 2025.1.5
- Spring Cloud Config, Eureka y OpenFeign
- Spring Data JPA, Hibernate y MySQL
- H2 para tests
- JUnit 5, Mockito y MockMvc
- Swagger/OpenAPI
- Maven Wrapper

## Requisitos y bases de datos

Se necesita Java 21, Git y MySQL Server. Maven no requiere instalación separada.

Ejecutar [database/create-databases.sql](database/create-databases.sql) o:

```sql
CREATE DATABASE IF NOT EXISTS customer_db;
CREATE DATABASE IF NOT EXISTS product_db;
```

Configurar las credenciales sin guardarlas en Git:

```bash
export DB_USERNAME=root
export DB_PASSWORD="tu_contraseña"
```

Las URLs JDBC se encuentran en `config-repo/customer-service.yml` y `config-repo/product-service.yml`. Hibernate usa `ddl-auto: update` localmente. Los tests activan H2 y `create-drop` automáticamente.

## Config Server y branches

Config Server consulta este mismo repositorio remoto y busca dentro de `config-repo/`. En `main` no hace falta indicar una etiqueta. Para probar una branch que ya fue publicada:

```bash
export CONFIG_GIT_LABEL=feature/tp-final-microservicios
```

La branch debe existir en el repositorio remoto para que Config Server pueda clonarla. También se puede cambiar la URL del servidor mediante `CONFIG_SERVER_URL`.

## Compilación y tests

```bash
./mvnw clean verify
```

Las pruebas unitarias usan Mockito y las pruebas de persistencia usan H2. No necesitan MySQL, Eureka ni Config Server levantados.

## Orden de ejecución

Abrir una terminal por aplicación y respetar este orden:

1. Config Server

   ```bash
   ./mvnw -pl config-server spring-boot:run
   ```

2. Eureka Server

   ```bash
   ./mvnw -pl eureka-server spring-boot:run
   ```

3. Product Service

   ```bash
   ./mvnw -pl product-service spring-boot:run
   ```

4. Customer Service

   ```bash
   ./mvnw -pl customer-service spring-boot:run
   ```

## URLs útiles

| Recurso | URL |
|---|---|
| Config de customer-service | `http://localhost:8888/customer-service/default` |
| Eureka | `http://localhost:8761` |
| Swagger Customer | `http://localhost:8081/swagger-ui/index.html` |
| Swagger Product | `http://localhost:8082/swagger-ui/index.html` |

## Customer Service

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/customers` | Lista clientes |
| `GET` | `/customers?type=INDIVIDUAL` | Filtra por tipo |
| `GET` | `/customers/{id}` | Busca por ID |
| `GET` | `/customers/{id}/products` | Compone cliente y productos mediante Feign |
| `POST` | `/customers/individuals` | Crea una persona física |
| `POST` | `/customers/legal-entities` | Crea una persona jurídica |
| `PUT` | `/customers/individuals/{id}` | Actualiza una persona física |
| `PUT` | `/customers/legal-entities/{id}` | Actualiza una persona jurídica |

```json
{
  "name": "Ana",
  "lastName": "Pérez",
  "email": "ana@mail.com",
  "document": "30111222"
}
```

## Product Service

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/products` | Lista productos |
| `GET` | `/products/{id}` | Busca por ID |
| `GET` | `/products/customer/{customerId}` | Lista productos de un cliente |
| `POST` | `/products/accounts` | Crea una cuenta |
| `DELETE` | `/products/{id}` | Cambia el estado a `INACTIVE` |
| `DELETE` | `/products/{id}/physical` | Elimina el registro definitivamente |

```json
{
  "cbu": "1234567890123456789012",
  "alias": "ana.microservicios",
  "customerId": 1
}
```

## Errores

Los dos servicios utilizan `@RestControllerAdvice` y devuelven un cuerpo uniforme:

```json
{
  "timestamp": "2026-11-28T20:00:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "No existe un cliente con el id: 99",
  "path": "/customers/99"
}
```

Se contemplan validaciones `400`, recursos inexistentes `404`, conflictos `409` e indisponibilidad de product-service `503`.

## Postman

Importar [Fintech Microservices.postman_collection.json](postman/Fintech%20Microservices.postman_collection.json). La colección incluye:

- `customerBaseUrl=http://localhost:8081`
- `productBaseUrl=http://localhost:8082`
- Encadenamiento automático de `customerId` y `productId`
- Flujo de creación, consulta, actualización, composición y eliminación
- Casos de error 400, 404 y 409

Para observar el caso 503, detener product-service y ejecutar `Cliente con productos`.
