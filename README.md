# First-Java-CRUD-REST

**Student ID:** 73686

A Spring Boot CRUD application that exposes its functionality through a REST API. The graphical interface and the REST API work on the same data.

## Running the application

Requirements: JDK 21 and Maven (the Maven wrapper is included).

```
git clone https://github.com/alinkamalinka73686/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
chmod +x mvnw
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description | Status codes |
|--------|----------|-------------|--------------|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers?name=John` | Filter customers by name | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200, 404 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/customers/statistics` | Total number of customers and contributor student ID | 200 |
| GET | `/api/info` | Student ID, application name and version | 200 |

## Example requests

```
curl http://localhost:8080/api/customers
curl "http://localhost:8080/api/customers?name=John"
curl http://localhost:8080/api/customers/1
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Smith","email":"john@mail.com"}'
curl -X PUT http://localhost:8080/api/customers/1 -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Updated","email":"john@mail.com"}'
curl -X DELETE http://localhost:8080/api/customers/1
curl http://localhost:8080/api/customers/statistics
curl http://localhost:8080/api/info
```

Example response of `GET /api/info`:

```json
{"studentId":"73686","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}
```

Example response of `GET /api/customers/statistics`:

```json
{"contributorStudentId":"73795","totalCustomers":2}
```

## Pull Requests

- Partner's contribution to this repository (statistics endpoint, student ID 73795): https://github.com/alinkamalinka73686/First-Java-CRUD-REST/pull/1
- My contribution to my partner's repository (statistics endpoint, student ID 73686): https://github.com/73795/First-Java-CRUD-REST/pull/1

## Screenshots

All screenshots are in the `doc` directory.

### Application running
![Application running](doc/01-app-running.png.png)

### GET all customers
![GET all](doc/Screenshot%202026-12-05%20235009.png)

### POST (201 Created)
![POST](doc/Screenshot%202026-12-05%20234520.png)

### PUT (200 OK)
![PUT](doc/Screenshot%202026-12-05%20234607.png)

### DELETE (204 No Content)
![DELETE](doc/Screenshot%202026-12-05%20234713.png)

### Filtering (?name=John)
![Filter](doc/Screenshot%202026-12-05%20235028.png)

### Error response (404 Not Found)
![Error 404](doc/Screenshot%202026-12-05%20234951.png)

### Statistics endpoint
![Statistics](doc/Screenshot%202026-12-05%20235054.png)

### Info endpoint
![Info](doc/Screenshot%202026-12-05%20235110.png)
