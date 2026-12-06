# First-Java-CRUD-REST – Product Catalog

Spring Boot application that manages a **product catalogue** and exposes CRUD operations through a JSON REST API.

- **Student ID:** 79835
- **Statistics endpoint contributed by:** 78879

## Tech stack

Java 17+, Spring Boot 3 (Web, Data JPA, Validation), H2 database (file `./data/productsdb`), Maven.

## Project structure

| Layer | Class | Role |
|---|---|---|
| Controller | `ProductController`, `AppInfoController` | HTTP endpoints, status codes |
| Service | `ProductService` | Logic, throws `ProductNotFoundException` |
| Repository | `ProductRepository` | Database access (Spring Data JPA) |
| Model | `Product` | Entity: id, name, category, price + validation |
| Errors | `ApiExceptionHandler` | Converts exceptions into JSON 400 / 404 responses |

## Running the application

```bash
mvn spring-boot:run
```

Or open the folder in VS Code / IntelliJ and run `ProductCatalogApplication`.
The API is available at `http://localhost:8080`. Four sample products are created on first start.

Tests: `mvn test`

## Endpoints

| Method | URL | Result |
|---|---|---|
| GET | `/api/products` | All products – 200 |
| GET | `/api/products/{id}` | One product – 200 / 404 |
| GET | `/api/products?name=laptop` | Products whose name contains the text – 200 |
| POST | `/api/products` | Create – 201 / 400 |
| PUT | `/api/products/{id}` | Update – 200 / 400 / 404 |
| DELETE | `/api/products/{id}` | Delete – 204 / 404 |
| GET | `/api/info` | studentId, applicationName, version – 200 |
| GET | `/api/products/statistics` | totalProducts, contributorStudentId – 200 |

## Example requests

```bash
curl http://localhost:8080/api/products
curl "http://localhost:8080/api/products?name=laptop"

curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"USB-C Charger","category":"Electronics","price":79.90}'

curl -X PUT http://localhost:8080/api/products/2 \
  -H "Content-Type: application/json" \
  -d '{"name":"Wireless Mouse Silent","category":"Electronics","price":99.99}'

curl -X DELETE http://localhost:8080/api/products/3
```

Error example – `GET /api/products/500` returns **404**:

```json
{ "status": 404, "error": "Product 500 does not exist", "details": [] }
```

More requests: [`requests.http`](requests.http).

## Screenshots
![Screenshot 1](screenshots/Screenshot%202026-12-06%20141244.png)
![Screenshot 2](screenshots/Screenshot%202026-12-06%20141326.png)
![Screenshot 3](screenshots/Screenshot%202026-12-06%20142408.png)
Stored in [`doc/`](doc): application running, GET / POST / PUT / DELETE, name filter, error response, statistics endpoint.

## Pull Requests

- Statistics endpoint merged into this repository: (https://github.com/79835-pheps/First-Java-CRUD-REST)
- My contribution merged into my partner's repository: (https://github.com/78879commits/First-Java-CRUD-REST)
