# OpenCart Selenium Tests

Проект содержит автотесты для локального сайта OpenCart, запущенного через Docker Compose.

## Описание проекта

В рамках учебного задания был поднят локальный сайт OpenCart с помощью Docker Compose.<br>
Для сайта были написаны автотесты с использованием Selenium WebDriver и JUnit 5.

## Используемые технологии

- Java
- Maven
- Selenium WebDriver
- JUnit 5
- Docker Desktop
- Docker Compose
- OpenCart
- MariaDB
- phpMyAdmin

## Структура проекта

opencart-tests/

├── docker-compose.yml

├── .env.example

├── .gitignore

├── pom.xml

├── README.md

└── src/

    └── test/

        └── java/

            └── tests/

                └── OpenCartTests.java

## Запуск Docker-контейнеров

Перед запуском необходимо установить и запустить Docker Desktop.<br>
В корне проекта выполнить команду:<br>
docker compose up -d

Проверить запущенные контейнеры:<br>
docker ps

После запуска доступны:

- сайт OpenCart: http://localhost:8081
- phpMyAdmin: http://localhost:8888
- админ-панель OpenCart: http://localhost:8081/administration/

## Остановка контейнеров

docker compose down

## Запуск автотестов

Перед запуском тестов должны быть установлены Java и Maven.<br>
Команда для запуска тестов:<br>

mvn test

## Список автотестов

В проекте реализованы следующие проверки:

1. Открытие главной страницы OpenCart.
2. Открытие страницы админ-панели.
3. Отображение поля Username в админ-панели.
4. Отображение поля Password в админ-панели.
5. Отображение кнопки Login в админ-панели.
6. Отображение поля поиска на главной странице.
7. Отображение кнопки поиска.
8. Выполнение поиска товара.
9. Возможность взаимодействия с корзиной.
10. Отображение логотипа сайта.
11. Отображение кнопки корзины.
12. Открытие страницы поиска товара.
13. Открытие блока выбора валюты.

## Результат

Локальный сайт OpenCart был успешно запущен через Docker Compose.<br>
Для сайта были написаны и запущены Selenium-автотесты.<br>
Результат выполнения тестов: BUILD SUCCESS.
