# Inventory Management System (Java - Spring Boot) - Custom productCode

## Overview
This version adds a custom editable `productCode` (SKU) field stored uniquely in the H2 database.

## Run
Requirements: Java 17+, Maven.

1. Build & run:
   ```bash
   mvn spring-boot:run
   ```
2. Open the app: http://localhost:8080
3. H2 console: http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:file:./data/inventorydb
   - Username: sa
   - Password: (blank)

## API Endpoints
- GET /api/items
- GET /api/items/{id}
- POST /api/items
- PUT /api/items/{id}
- DELETE /api/items/{id}
