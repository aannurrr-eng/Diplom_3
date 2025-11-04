# Diplom_3

Тестирование UI сервиса  Stellar Burgers.

Технологии, используемые в проекте:

- Java 11
- JUnit 4.13.1
- Selenium 4.35.0
- Rest-assured 5.5.6
- Allure
- Maven 3.6.3
 
[Url сервиса](https://stellarburgers.education-services.ru)

Команда для запуска тестов в Chrome:

`mvn clean test`


Команда для запуска тестов в Яндекс браузере:

`mvn -Dbrowser=yandexbrowser -Dbrowserpath=/usr/bin/yandex-browser clean test`

browser - браузер chrome или yandexbrowser (по умолчанию chrome)
browserpath - путь до исполняемого файла Яндекс браузера

Для запуска тестов в Яндекс браузере необходимо положить в корневую директорию драйвер для Яндекс браузера
