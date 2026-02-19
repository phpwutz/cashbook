Stack

- Spring
- PostgreSQL as the database
- Hibernate for ORM
- Flyway for migrations


# Run Application

## Start Database
`docker-compose up -d`

## Run Spring App
`./mvnw spring-boot:run`

## Run database migrations

`./mvnw flyway:migrate`
