# Bai01_Ss15 - Mini Todo App

Simple Spring Boot + Thymeleaf app for listing and creating personal todos.

## Features
- Todo entity with fields: `id`, `content`, `dueDate`, `status`, `priority`
- `TodoRepository` extends `JpaRepository<Todo, Long>`
- GET `/todos` shows form + list
- POST `/todos` creates new todo with Bean Validation
- Validation errors are shown on the form (`th:errors`)
- PRG flow on success (`redirect:/todos`)

## Run
```powershell
./gradlew.bat bootRun
```
Open: `http://localhost:8080/todos`

## Test
```powershell
./gradlew.bat test
```

## Note
Main runtime datasource is configured in `src/main/resources/application.properties` for MySQL.
Tests use in-memory H2 datasource from `src/test/resources/application.properties`.

