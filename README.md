# Automatización de API PetStore con Screenplay Pattern

## Descripción del Proyecto

Este proyecto implementa pruebas automatizadas para la API Petstore Swagger utilizando el patrón **Screenplay** de Serenity BDD. Proporciona una suite completa de pruebas CRUD (Crear, Leer, Actualizar, Eliminar) para operaciones con mascotas.

## Características

- ✅ **Patrón Screenplay**: Arquitectura basada en actores para pruebas más legibles y mantenibles
- ✅ **Serenity BDD**: Reportes detallados con métricas de prueba
- ✅ **Cucumber**: Especificaciones en Gherkin con soporte para español
- ✅ **REST Assured**: Cliente HTTP para pruebas de API
- ✅ **JUnit 5**: Framework de ejecución de pruebas moderno

## Estructura del Proyecto

```
src/
├── main/java/
│   └── models/
│       └── PetModel.java           # Modelo de datos de mascotas
├── test/java/
│   ├── questions/                   # Questiones (verificaciones)
│   │   ├── LastResponseCode.java
│   │   └── PetNameResponse.java
│   ├── runners/
│   │   └── PetStoreTestRunner.java  # Configuración de ejecución
│   ├── stepdefinitions/
│   │   └── PetStoreStepDefinitions.java  # Definición de pasos
│   ├── tasks/                        # Tareas (acciones)
│   │   ├── CreatePet.java
│   │   ├── ConsultPet.java
│   │   ├── UpdatePet.java
│   │   └── DeletePet.java
│   └── utils/
│       └── ResponseHolder.java      # Almacenamiento de respuestas
└── test/resources/
    ├── features/
    │   └── petstore.feature         # Especificación de pruebas
    ├── logback.xml                  # Configuración de logs
    ├── serenity.conf                # Configuración de Serenity
    └── serenity.properties          # Propiedades de Serenity
```

## Requisitos Previos

- **JDK 11 o superior**
- **Gradle 7.0+**
- **Maven o Gradle** (ya incluido con Gradle Wrapper)

## Instalación

1. Clonar el repositorio:
```bash
git clone <repositorio-url>
cd AUTO_API_PETSTORE_SCREENPLAY
```

2. No se requieren instalaciones adicionales. El proyecto usa Gradle Wrapper.

## Ejecución de Pruebas

### Ejecutar todas las pruebas:
```bash
./gradlew test
```

### Ejecutar un escenario específico:
```bash
./gradlew test --tests PetStoreTestRunner
```

### Usar una propiedad específica:
```bash
./gradlew test -Denvironment=staging
```

## Reportes

### Reporte Serenity BDD

Los reportes de Serenity se generan automáticamente después de ejecutar las pruebas en:

```
build/reports/tests/test/index.html
```

**Características del Reporte:**
- ✅ Detalles de cada paso
- ✅ Duración de pruebas
- ✅ Historial de ejecuciones

### Reporte Allure (Recomendado para APIs)

Allure es la solución ideal para reportes de APIs. Proporciona visualizaciones mucho más detalladas.

#### Generar Reporte Allure

1. **Ejecutar pruebas y generar reporte:**
```bash
gradle clean test
```

2. **Visualizar el reporte:**
```bash
gradle allureReport
```

El reporte se generará en:
```
build/allure-report/index.html
```

#### Ver Reporte en Navegador

Una vez generado, abre el archivo HTML en tu navegador. Si tienes Allure CLI instalado, también puedes usar:

```bash
allure serve build/allure-results
```

Esto abre automáticamente el reporte en `http://localhost:4040`

#### Características de Allure

- 📊 **Dashboard** con estadísticas generales
- 🔍 **Detalles detallados** de cada step
- 📈 **Gráficos** de ejecución y tendencias
- 🏷️ **Tags y categorías** personalizadas
- 💾 **Historial** de ejecuciones
- 🔗 **Integración** con CI/CD

## Archivos de Configuración

### `serenity.properties`
Contiene la configuración de Serenity BDD incluyendo:
- Nivel de logging
- Parámetros de screenshots
- Dimensiones de pantalla
- Configuración de reportes

### `serenity.conf`
Configuración avanzada de Serenity en HOCON.

## Especificación de Pruebas

El archivo [petstore.feature](src/test/resources/features/petstore.feature) contiene los escenarios de prueba escritos en Gherkin en español:

**Escenario:** Crear, Consultar, Actualizar y Eliminar una mascota

1. **Preparación**: Se crea un objeto mascota con datos iniciales
2. **Creación**: Se valida que la mascota se cree correctamente (HTTP 200)
3. **Consulta**: Se verifica la lectura de la mascota y sus datos
4. **Actualización**: Se modifica el nombre y se valida el cambio
5. **Eliminación**: Se elimina la mascota y se confirma la operación

## Arquitectura - Patrón Screenplay

El patrón Screenplay proporciona una capa de abstracción entre las pruebas y la API:

### Tasks (Tareas)
Representan acciones que ejecuta el actor:
- `CreatePet`: Crear una mascota
- `ConsultPet`: Obtener datos de una mascota
- `UpdatePet`: Actualizar información de una mascota
- `DeletePet`: Eliminar una mascota

### Questions (Preguntas)
Consultan el estado del sistema para validaciones:
- `LastResponseCode`: Obtiene el código de estado HTTP de la última respuesta
- `PetNameResponse`: Extrae el nombre de la mascota de la respuesta

### Actors
Entidades que ejecutan tareas y responden preguntas:
- Conjunto con la URL base: `https://petstore.swagger.io/v2`
- Preparados antes de cada escenario

## Dependencias Principales

- **Serenity BDD**: 4.x.x
- **Cucumber**: 6.x.x (con anotaciones en español)
- **REST Assured**: 5.x.x
- **Hamcrest**: Matchers para validaciones
- **JUnit 5**: Framework de pruebas
- **SLF4J/Logback**: Logging

## Contribuciones

1. Crear una rama para la nueva funcionalidad: `git checkout -b feature/nueva-funcionalidad`
2. Hacer commit de los cambios: `git commit -am 'Agregar nueva funcionalidad'`
3. Push a la rama: `git push origin feature/nueva-funcionalidad`
4. Crear un Pull Request

## Licencia

Distribuido bajo la Licencia MIT. Ver `LICENSE` para más detalles.

## Contacto

Para preguntas o sugerencias, contactar al equipo de QA Automation.

---

**Última actualización**: Marzo 2026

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
