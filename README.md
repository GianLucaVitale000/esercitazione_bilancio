# Esercitazione Bilancio

A simple Java SE 21 application for managing family budget operations.

## Prerequisites

- Java SE 21
- Maven
- MySQL

## Setup Instructions

1. **Clone the repository**

2. **Create the MySQL database**

3. **Import the schema**
   - Ensure `src/main/resources/schema.sql` contains only the `CREATE TABLE` statement.
   - Then run: mysql -u root -p bilancio_familiare < src/main/resources/schema.sql  
   - Enter password: `its2025` when prompted.

4. **Configure database access**
   - The file `src/main/resources/application.properties` is already set for:
   spring.datasource.username=root
   spring.datasource.password=its2025
 
5. **Build and run the application**
mvn spring-boot:run

## Notes

- The application connects to the `bilancio_familiare` database on `localhost`.
- Only the schema (table structure) is provided, not the data.

## License

MIT

