## Итоговый проект ORM Framework

## Используемые технологии
- Spring Boot 3
- Spring Data JPA
- Hibernate
- PostgreSQL

## Как запустить проект?
1. Скачайте репозиторий к себе на компьютер и перейдите в него
2. Предварительно разверните у себя PostgreSQL
2. Отредактируйте файл `src/main/resources/application.yml`, а именно:
```
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
```
3. Запустите командой ```mvn spring-boot:run```

### Эндпоинты и REST API 
После запуска их можно посмотреть тут: `http://localhost:8080/swagger-ui/index.html`

