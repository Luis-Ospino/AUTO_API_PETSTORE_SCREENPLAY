# Petstore API Automation - Serenity BDD

Proyecto de automatización de API REST utilizando Serenity BDD con Gradle.

## Requisitos Previos

- Java 11 o superior
- Gradle 7.0 o superior
- Git

## Estructura del Proyecto

```
src/
├── test/
│   ├── java/
│   │   └── com/petstore/api/
│   │       ├── steps/          # Definiciones de pasos de Cucumber
│   │       └── models/         # Modelos de datos para las respuestas de API
│   └── resources/
│       ├── features/           # Archivos de características Cucumber
│       ├── serenity.properties # Configuración de Serenity
│       └── logback.xml         # Configuración de logs
```

## Dependencias Principales

- **Serenity BDD** (3.6.5): Framework de automatización
- **Cucumber** (7.14.0): Herramienta BDD para testing
- **JUnit Jupiter** (5.9.3): Framework de testing
- **Rest-Assured** (5.3.2): Librería para testing de APIs REST
- **SLF4J + Logback**: Gestión de logs

## Comandos Gradle

### Ejecutar todos los tests
```bash
gradle test
```

### Ejecutar tests con un tag específico
```bash
gradle test --tests "com.petstore.api.*" -Dcucumber.filter.tags="@smoke"
```

### Generar reportes agregados de Serenity
```bash
gradle aggregate
```

### Ejecutar tests y generar reportes automáticamente
```bash
gradle test aggregate
```

### Limpiar build y reportes
```bash
gradle clean
```

## Configuración de Serenity

Los siguientes parámetros pueden configurarse en `serenity.properties` o como propiedades del sistema:

- `serenity.take.screenshots`: Cuándo tomar screenshots (FOR_EACH_ACTION, FOR_EACH_STEP, etc.)
- `serenity.logging`: Nivel de logging (normal, verbose, quiet)
- `serenity.project.name`: Nombre del proyecto en los reportes

## Estructura de Features

Crea archivos `.feature` en `src/test/resources/features/`:

```gherkin
Feature: Gestionar mascotas en Petstore

  @smoke
  Scenario: Obtener información de una mascota por ID
    Given el usuario está conectado a la API de Petstore
    When el usuario solicita obtener la mascota con ID 1
    Then el código de respuesta debe ser 200
    And la respuesta contiene los datos de la mascota
```

## Reportes

Los reportes se generan automáticamente en:
```
target/site/serenity/index.html
```

## Mejores Prácticas

- Utiliza Page Objects para organizar las interacciones con la API
- Agrupa los pasos relacionados en la misma clase de pasos
- Mantén los archivos feature legibles y centrados en el negocio
- Usa tags para categorizar tests (@smoke, @regression, etc.)
- Revisa los logs en `logs/petstore-api.log` para debugging
