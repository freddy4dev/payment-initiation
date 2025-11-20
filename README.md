# 💳 PaymentInit Service – API Stub (OpenAPI + Spring Boot)

## 💡 Overview

Este servicio implementa un **API stub** generado con **OpenAPI Generator** y adaptado a un proyecto **Spring Boot**. Su principal funcionalidad es gestionar la inicialización de pagos y la generación de secuencias numéricas internas, garantizando atomicidad y consistencia.

La arquitectura se basa en componentes simples y desacoplados, con un enfoque en **testabilidad**, **consistencia** y despliegue sencillo mediante **Docker**.

El presente archivo README explica:

* El contexto y las decisiones tomadas en la migración del proyecto.
* Los pasos completos para ejecutar el servicio **localmente** y con **Docker/Docker Compose**.
* La documentación del uso de **Inteligencia Artificial** aplicada durante el desarrollo.

---

## 1. 🏗️ Contexto y Proceso de Migración

### 1.1 Situación Inicial

El proyecto inició sin una estructura de módulos clara, sin una definición centralizada de la API y con componentes acoplados. **No existía un mecanismo estándar** para incrementar secuencias, manejar transacciones ni asegurar consistencia en los servicios de pago.

### 1.2 Objetivos de la Migración

1.  **Unificar** la definición del API mediante **OpenAPI (YAML)**.
2.  Generar automáticamente los stubs para evitar inconsistencias (*Code Generation*).
3.  Implementar una arquitectura más limpia con **servicios desacoplados**.
4.  Incluir **pruebas unitarias completas** (mocking de repositorios, transaccionalidad).
5.  Contener todo dentro de un entorno **Docker reproducible**.

### 1.3 Decisiones de Diseño Tomadas

| Tema | Decisión | Razón |
| :--- | :--- | :--- |
| **Generación API** | Uso de OpenAPI Generator | Garantizar consistencia entre backend y documentación. |
| **Persistencia Secuencias** | Uso de `SequenceRepository` con métodos `increment()` y `getValue()` | Evitar depender de secuencias de DB específicas y permitir **mocking**. |
| **Transacciones** | Método `nextVal()` marcado como `@Transactional` | Garantizar la **atomicidad** del incremento del contador. |
| **Pruebas Unitarias** | Mock de `SequenceRepository` usando Mockito | Evitar dependencias externas y asegurar **tests rápidos**. |
| **Dockerización** | `Dockerfile` + `docker-compose.yml` | Simplificar despliegue y permitir uso de PostgreSQL local. |
| **Logs** | Estandarización a **JSON** + perfiles | Facilitar debugging y despliegue en contenedores. |

---

## 2. ⚙️ Ejecución del Servicio

### 2.1 Ejecución Local (sin Docker)

**Requisitos:**
* Java 17 o superior
* Maven 3+
* PostgreSQL local (opcional, por defecto usa H2)

**Comandos:**

```bash
mvn clean install
mvn spring-boot:run
````

### 🔗 URL Base

Una vez que el servicio esté en ejecución, la URL base de la aplicación es:

http://localhost:8080

---

## 2. 🐳 Ejecución con Docker

### 2.2.1 Construir la Imagen

Utiliza el siguiente comando para construir la imagen de Docker a partir del `Dockerfile`:

```bash
docker build -t paymentinit-service .
```

### 2.2.2 Ejecutar Solo el Servicio
Para levantar el contenedor del servicio de forma aislada, mapeando el puerto 8080:
````
docker run -p 8080:8080 paymentinit-service
````


### 2.3 Ejecución con Docker Compose (Recomendado)
El proyecto contiene un archivo docker-compose.yml actualizado que levanta dos servicios: el paymentinit-service y una base de datos postgres:15, incluyendo volúmenes para persistencia.

Levantar Todo

Construye la imagen (si es necesario) y levanta todos los servicios definidos en el docker-compose.yml:

````
docker-compose up --build
````


Remover Todo

Para detener y eliminar los contenedores, redes y volúmenes creados por Docker Compose:

```
docker-compose down -v
```


Verificar Contenedores

Comprueba el estado de los contenedores en ejecución:

```
docker ps 
```

## 3. 📂 Estructura del Proyecto
   
A continuación, se muestra la estructura principal del código fuente:

```
src/
 └── main/java/com/example/paymentinit
      ├── controller/      # API REST, Stubs generados por OpenAPI
      ├── service/         # Lógica de negocio (SequenceService.java)
      │     └── SequenceService.java
      ├── repository/      # Acceso a datos (SequenceRepository.java)
      │     └── SequenceRepository.java
      ├── model/           # DTOs y Modelos generados por OpenAPI
      └── config/test/     # Configuraciones de tests
 └── test/java/com/example/paymentinit
      └── service/SequenceServiceTest.java # Pruebas unitarias
```

## 4. Documentación del Contrato API (OpenAPI)
El contrato de la API está definido utilizando OpenAPI Specification (OAS) 3.0 en formato YAML. Este archivo es la fuente única de verdad para la definición de endpoints, esquemas y modelos de datos.

Ubicación del Archivo

El archivo que define todo el contrato se encuentra en el directorio de recursos:

```
/openapi.yml
```

## 5. Pruebas unitarias

![img.png](img.png)




