# TaskManager
## Задания
### Задание 0
Реализовать 1 сервис

Стек:
- java 21/kotlin
- postgresql
- kafka
- spring boot
- spring data
- spring kafka

REST API:
- получение задач с пагинацией
- получение задачи по id
- добавление задачи
- назначение исполнителя задаче
- смена статуса задаче

Модель данных:
задача(id, наименование, исполнитель, описание, статус)
пользователь(id, имя, почта)

авторизацию и онбординг пользователей оставить за рамками тестового задания

при назначении исполнителя и создании задачи отправлять событие в кафку

кафку, базу поднять локально через docker

Собрать в docker container


NFT:
до 10к пользователей
до 100к задач

Результат – открытый репозиторий в gitlab/github
0е дз

## Запуск
### Локальный запуск (Kafka и PostgreSQL будут запущены в Docker)
Требования:
- Установленный Docker (или Podman)
- Установленная JDK 21
1. Настройка БД:

- В Docker запускаем контейнер с БД
```
docker run --name task-manager-db -p 5434:5432 -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=task_manager -d postgres
```
- Подключаемся к БД и запускаем скрипт для создания и настройки пользователя сервиса: resources/db/docker/001_init.sql

2. В Docker запускаем Kafka
```
docker run -d --name kafka -p 9092:9092 apache/kafka:latest
```

## Проверка
Как вывести список топиков
```
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```
Как прочитать сообщения из топика
```
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic order-events --from-beginning
```
## Запуск в Docker
```
docker compose up --build -d
```
### Проверка:
```
docker compose logs app → Liquibase применил changeset'ы, Tomcat слушает 8080.
curl http://localhost:8080/api/tasks?page=0&size=5.
http://localhost:8080/swagger-ui/index.html.
POST /api/tasks → задача создаётся, outbox-запись уходит в Kafka.
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list.
Перезапуск: docker compose restart app — данные сохраняются в volume postgres-data.
Полный сброс БД: docker compose down -v
```
