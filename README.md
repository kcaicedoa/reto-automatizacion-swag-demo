# Automatización Web con Serenity BDD

Proyecto de automatización de pruebas web desarrollado en Java, Serenity BDD, Cucumber y el patrón Screenplay.

Repositorio: https://github.com/kcaicedoa/reto-automatizacion-swag-demo

## Tecnologías

- Java 11+
- Serenity BDD
- Cucumber / Gherkin
- Selenium WebDriver
- Patrón Screenplay
- Gradle y Gradle Wrapper
- JUnit
- WebDriverManager
- Lombok
- Java Faker
- AssertJ
- Reportes Serenity

## Estructura del proyecto

```text
.
├── src
│   ├── main/java/com/co/choucair
│   │   ├── interactions
│   │   ├── model
│   │   ├── questions
│   │   ├── tasks
│   │   ├── ui
│   │   └── utils
│   └── test
│       ├── java/com/co/choucair
│       │   ├── runners
│       │   └── stepdefinitions
│       └── resources
│           ├── features
│           └── serenity.conf
├── build.gradle
├── serenity.properties
└── README.md
```

## Prerrequisitos

- Java 11 o superior
- Google Chrome instalado
- Conexión a Internet

Verifica Java:

```bash
java -version
```

## Instalación

```bash
git clone https://github.com/kcaicedoa/reto-automatizacion-swag-demo.git
cd reto-automatizacion-swag-demo
```

En Linux o macOS:

```bash
chmod +x gradlew
```

## Ejecución de pruebas

Todas las pruebas:

```bash
./gradlew clean test
```

En Windows:

```powershell
gradlew.bat clean test
```

Pruebas por tag:

```bash
./gradlew clean test -Dcucumber.filter.tags="@smoke"
./gradlew clean test -Dcucumber.filter.tags="@regression"
```

Seleccionar navegador:

```bash
./gradlew clean test -Dwebdriver.driver=chrome
./gradlew clean test -Dwebdriver.driver=firefox
```

## Reportes Serenity

Generar el reporte:

```bash
./gradlew aggregate
```

Abrir el reporte principal:

```text
target/site/serenity/index.html
```

## Patrón Screenplay

- **Actor:** representa al usuario.
- **Task:** agrupa acciones reutilizables.
- **Interaction:** ejecuta acciones sobre elementos web.
- **Question:** obtiene información del estado de la interfaz.
- **UI:** contiene los localizadores.
- **Step Definitions:** conecta Gherkin con la implementación Java.

## Escenarios Gherkin

Los escenarios se encuentran en:

```text
src/test/resources/features
```

Ejemplo:

```gherkin
Feature: Inicio de sesión

  Scenario: Inicio de sesión exitoso
    Given que el usuario está en la página de inicio de sesión
    When ingresa credenciales válidas
    Then puede visualizar la página de productos
```

## Buenas prácticas

- Mantener los localizadores en las clases UI.
- Crear Tasks pequeñas y reutilizables.
- Mantener independientes los escenarios Gherkin y la lógica Java.
- Usar nombres descriptivos.
- Evitar esperas fijas como `Thread.sleep()`.
- Ejecutar las pruebas dentro de una integración CI/CD.
- Revisar los resultados en los reportes Serenity.

## Recursos

- [Serenity BDD](https://serenity-bdd.github.io/docs/guide/user_guide_intro)
- [Cucumber](https://cucumber.io/docs/cucumber/)
- [Selenium](https://www.selenium.dev/documentation/)
- [Patrón Screenplay](https://serenity-bdd.github.io/docs/screenplay/screenplay)

## Autor

[Kcaicedoa](https://github.com/kcaicedoa)
