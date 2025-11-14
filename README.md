# Calculator REST API

Простое REST API для выполнения математических операций, построенное на Spring Boot.

Создано в рамках производственной практики на предприятии neoflex студентом группы 22290907/2091 ИСПО Бондаренко Георгием.

## Функциональность

- **Сложение** - `/plus/{a}/{b}`
- **Вычитание** - `/minus/{a}/{b}`

## API Endpoints

### Сложение
GET /plus/{a}/{b}

**Пример:**
```bash
http://localhost:8080/plus/5/3
Ответ: 8
```

### Вычитание

GET /minus/{a}/{b}

**Пример:**

```bash
http://localhost:8080/minus/10/4
Ответ: 6
```

## 🛠 Технологии
Java 17

Spring Boot 3.0+

Maven

Swagger/OpenAPI 3

JUnit 5

## 📦 Запуск проекта
Клонируйте репозиторий

Запустите приложение:

```bash
./mvnw spring-boot:run
```
Откройте в браузере: http://localhost:8080

## 📖 Документация API
### Swagger UI
После запуска приложения документация доступна по адресу:
http://localhost:8080/swagger-ui.html

![Plus](screenshots/swagger-1.png)
![Minus](screenshots/swagger-2.png)

## 🧪 Тестирование
### Запуск тестов:

```bash
./mvnw test
```
## 📁 Структура проекта
```
src/
├── main/java/ru/neoflex/practice/
│   ├── controller/CalcController.java
│   └── PracticeApplication.java
└── test/java/ru/neoflex/practice/
    └── controller/CalcControllerTest.java
```