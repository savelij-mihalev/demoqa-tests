# demoqa-tests

## Что здесь есть

Учебный проект с UI-автотестами на сайте [demoqa.com](https://demoqa.com).

| Класс | Что проверяет |
|---|---|
| `SimpleJUnitTest` | Жизненный цикл JUnit 5: `@BeforeAll`, `@BeforeEach`, `@AfterEach`, `@AfterAll` |
| `TextBoxTests` | Заполнение формы Text Box и проверка вывода |
| `SelectorsTests` | То же заполнение формы двумя способами: CSS (`$`) и XPath (`$x`) |
| `RecordedFormTests` | Практическая форма: запись рекордером Katalon, переписано на Selenide |

## Технологии

- Java 17
- Gradle
- JUnit 5
- Selenide

## Требования

- JDK 17
- Браузер Google Chrome

## Как запустить

```
git clone git@github.com:savelij-mihalev/demoqa-tests.git
cd demoqa-tests
./gradlew test
```

## Результат запуска

![Результат запуска тестов](images/tests-passed.png)

## Автор

[savelij-mihalev](https://github.com/savelij-mihalev)