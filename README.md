# Transport Management Backend

## Run locally

1. Install JDK 25 and Maven.
2. From this folder, run:
   ```bash
   mvn spring-boot:run
   ```
3. Open the API at:
   - http://localhost:8080/api/buses
   - http://localhost:8080/api/dashboard/summary

## Notes

- The project uses an in-memory H2 database for local development.
- CORS is enabled for easy frontend testing.
