# Release Manager

A Spring Boot + Kotlin application implementing a Release Manager capable of tracking deployed service versions and generating system snapshots.

## Technologies

- Kotlin
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## Running

```bash
./mvnw spring-boot:run
```

or on Windows

```powershell
.\mvnw.cmd spring-boot:run
```

## Endpoints

### Deploy a service

POST `/deploy`

```json
{
  "name": "Service A",
  "version": 1
}
```

Response

```json
1
```

### Get services for a system version

GET `/services?systemVersion=3`

Response

```json
[
  {
    "name": "Service A",
    "version": 2
  },
  {
    "name": "Service B",
    "version": 1
  }
]
```