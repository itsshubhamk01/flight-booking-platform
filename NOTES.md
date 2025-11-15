# Important Notes

## XML Tag Fix Required

Some pom.xml files may have `<n>` tags instead of `<name>`. If you encounter Maven build errors, please replace:
- `<n>` with `<name>`
- `</n>` with `</name>`

This affects the following files:
- service-discovery/pom.xml
- api-gateway/pom.xml
- auth-service/pom.xml
- search-service/pom.xml
- booking-service/pom.xml
- payment-service/pom.xml

## Database Configuration

Update the database connection strings in each service's `application.yml` if your MySQL setup differs from the default:
- Default username: `root`
- Default password: `root`
- Default port: `3306`

For Docker setup, ports are mapped differently (see docker-compose.yml).

## Service Startup Order

Always start services in this order:
1. Service Discovery (Eureka)
2. API Gateway
3. Other services (can start in parallel)

## Frontend Proxy

The frontend is configured to proxy API requests to `http://localhost:8080` (API Gateway). If you change the API Gateway port, update `frontend/package.json` proxy setting.

