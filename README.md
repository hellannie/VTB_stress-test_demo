# Проект выполнения тестового задания для ВТБ
## Spring Boot приложение
HTTP методы реализованы в [ClientController](src/main/java/ru/hellannie/clientspringapplication/ClientController.java), консьюмер Kafka в [ClientConsumer](src/main/java/ru/hellannie/clientspringapplication/ClientConsumer.java)
Приложение реализовано на Spring Boot, реализация включает в себя следующие методы:
- Чтение JSON сообщений из kafka для сохранения в БД нового клиента 
- GET для поиска по id в БД
- GET для поиска в БД по первым 3+ символам fullname
- GET для поиска в БД 50 последних созданных client
- DELETE для удаления клиента по id из БД
## Мониторинг
В качестве средств мониторинга использовались prometheus c micrometer на стороне приложения, postgres-exporter для БД, kafka-exporter для kafka и cAdvisor для мониторинга утилизации ресурсов в целом. Полная конфигурация стенда указана в [docker-compose.yml](docker-compose.yml)
Для сбора метрик Jmeter использовался Influx v2, так как поддерживается из коробки средством подачи нагрузки. Для визуализации данных использовалась Grafana.
## Тесты
Для нагрузочных тестов был разработан скрипт [stress_test_100.jmx](src/test/java/jmeter/stress_test_100.jmx), для генерации данных для пулов id на чтение по id и удаление по id — SQL запрос генерации [generate_clients.sql](src/test/java/jmeter/generate_clients.sql)
Помимо тестов для дебага скрипта были проведены 2 теста:
- тест 1: удержание профиля нагрузки 100% в течение часа на 100 тысячах записей в client
- тест 2: повтор теста 1 на объёме данных в 10 млн записей