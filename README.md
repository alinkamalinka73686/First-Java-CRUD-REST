# First-Java-CRUD-REST

**Student ID:** 73686

A Spring Boot application with a Vaadin web interface and a REST API for managing customers. The REST API and the Vaadin interface use the same `CustomerRepository` and the same H2 in-memory database.

## Requirements

- Java 21
- Maven (the Maven wrapper `mvnw` is included)

## Running the application

```bash
git clone https://github.com/alinkamalinka73686/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
./mvnw spring-boot:run
```

On Windows: `mvnw.cmd spring-boot:run`. Or run `DemoApplication` from IntelliJ IDEA.

- Vaadin interface: http://localhost:8080/ui/
- REST API base URL: http://localhost:8080/api

Data is stored in an H2 in-memory database, so it is cleared when the application stops.

## API endpoints

| Method | Endpoint | Description | Success code |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200 |
| POST | `/api/customers` | Create a customer | 201 |
| PUT | `/api/customers/{id}` | Update a customer | 200 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 |
| GET | `/api/customers?name=John` | Filter by first or last name (case-insensitive) | 200 |
| GET | `/api/info` | Application information | 200 |
| GET | `/api/customers/statistics` | Statistics (added by partner via Pull Request) | 200 |

Error codes: `400 Bad Request` (invalid data), `404 Not Found` (customer does not exist).

Error response example:

```json
{"status":404,"message":"Customer with id 999 not found"}
```

## Example requests

```bash
curl -i http://localhost:8080/api/info

curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john@example.com"}'

curl -i http://localhost:8080/api/customers
curl -i http://localhost:8080/api/customers/1
curl -i "http://localhost:8080/api/customers?name=john"

curl -i -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","email":"john.doe@example.com"}'

curl -i -X DELETE http://localhost:8080/api/customers/1
```

Example `/api/info` response:

```json
{"studentId":"73686","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}
```

## Screenshots

Screenshots are in the `doc` directory.

![Application running](doc/01-app-running.png)
![GET info](doc/02-get-info.p.png)
![POST 201](doc/03-post-201.png.png)
![GET all](doc/04-get-all.png.png)
![GET by id](doc/05-get-by-id.png.png)
![PUT 200](doc/06-put-200.png.png)
![Filter](doc/07-filter.png.png)
![DELETE 204](doc/08-delete-204.png.png)
![Error 404](doc/09-error-404.png.png)
![Error 400](doc/10-error-400.png.png)

## Pull Requests (team collaboration)

- Partner's Pull Request in my repository (statistics endpoint): _link will be added_
- My Pull Request in my partner's repository: _link will be added_
