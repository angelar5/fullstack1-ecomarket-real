# EcoMarket - Arquitectura de Microservicios 🛒🌱

Este repositorio contiene el código fuente del proyecto **EcoMarket**, una plataforma de comercio electrónico desarrollada bajo una arquitectura distribuida de microservicios con Spring Boot. Este sistema ha sido diseñado aplicando el patrón **CSR (Controller-Service-Repository)**, garantizando alta cohesión, bajo acoplamiento y resiliencia.

Este proyecto corresponde a la asignatura **Desarrollo FullStack 1**.

## 🛠️ Tecnologías y Herramientas

<div align="center">
  <img src="https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white" alt="Docker"/>
  <img src="https://img.shields.io/badge/Gradle-02303A.svg?style=for-the-badge&logo=Gradle&logoColor=white" alt="Gradle"/>
  <img src="https://img.shields.io/badge/Swagger-%23Clojure?style=for-the-badge&logo=swagger&logoColor=white" alt="Swagger"/>
  <img src="https://img.shields.io/badge/JUnit5-25A162.svg?style=for-the-badge&logo=JUnit5&logoColor=white" alt="JUnit 5"/>
</div>

---

## 👥 Integrantes del Equipo
- David Perez

---

## 🏗️ Dominio del Proyecto y Microservicios Implementados

El dominio del proyecto simula la operativa técnica de un E-commerce escalable, dividiendo responsabilidades de negocio críticas en servicios independientes. Se han implementado **11 microservicios** en total:

1. **`gateway-service` (Puerto 8080):** API Gateway. Actúa como punto de entrada único, enrutando las peticiones a los servicios correspondientes.
2. **`user-service` (Puerto 8081):** Gestión de usuarios y perfiles.
3. **`auth-service` (Puerto 8082):** Servicio de autenticación y manejo de permisos.
4. **`inventory-service` (Puerto 8091):** Gestión de catálogo de productos, categorías y stock.
5. **`order-service` (Puerto 8084):** Motor central de compras. (Se comunica de forma asíncrona/reactiva con inventario, cupones y facturación).
6. **`store-service` (Puerto 8085):** Información de las tiendas físicas o sucursales.
7. **`shipping-service` (Puerto 8086):** Logística y estados de envío.
8. **`supplier-service` (Puerto 8087):** Gestión de proveedores y abastecimiento.
9. **`billing-service` (Puerto 8088):** Emisión de facturas y boletas.
10. **`review-service` (Puerto 8089):** Calificaciones y reseñas de los productos por parte de los clientes.
11. **`coupon-service` (Puerto 8090):** Validación y aplicación de códigos de descuento.

---

## 🚦 Rutas Principales (API Gateway)

Todas las peticiones del cliente deben pasar a través del `gateway-service` (`http://localhost:8080`). El Gateway enruta las solicitudes basándose en los siguientes prefijos:

- `/api/users/**` ➔ Dirigido al `user-service`
- `/api/auth/**` ➔ Dirigido al `auth-service`
- `/api/products/**` / `/api/categories/**` ➔ Dirigido al `inventory-service`
- `/api/orders/**` ➔ Dirigido al `order-service`
- `/api/stores/**` ➔ Dirigido al `store-service`
- `/api/shipments/**` ➔ Dirigido al `shipping-service`
- `/api/suppliers/**` ➔ Dirigido al `supplier-service`
- `/api/invoices/**` ➔ Dirigido al `billing-service`
- `/api/reviews/**` ➔ Dirigido al `review-service`
- `/api/coupons/**` ➔ Dirigido al `coupon-service`

---

## 📖 Documentación Swagger / OpenAPI

La documentación de la API ha sido generada con `springdoc-openapi`. Una vez que los servicios estén corriendo localmente, puedes explorar visualmente los endpoints y probar peticiones ingresando a la interfaz de Swagger de cada microservicio:

- **API Gateway:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **User Service:** [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
- **Auth Service:** [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)
- **Order Service:** [http://localhost:8084/swagger-ui.html](http://localhost:8084/swagger-ui.html)
- **Store Service:** [http://localhost:8085/swagger-ui.html](http://localhost:8085/swagger-ui.html)
- **Shipping Service:** [http://localhost:8086/swagger-ui.html](http://localhost:8086/swagger-ui.html)
- **Supplier Service:** [http://localhost:8087/swagger-ui.html](http://localhost:8087/swagger-ui.html)
- **Billing Service:** [http://localhost:8088/swagger-ui.html](http://localhost:8088/swagger-ui.html)
- **Review Service:** [http://localhost:8089/swagger-ui.html](http://localhost:8089/swagger-ui.html)
- **Coupon Service:** [http://localhost:8090/swagger-ui.html](http://localhost:8090/swagger-ui.html)
- **Inventory Service:** [http://localhost:8091/swagger-ui.html](http://localhost:8091/swagger-ui.html)

---

## 🚀 Instrucciones Básicas de Ejecución

El proyecto está diseñado de forma híbrida y puede ser ejecutado de dos maneras: utilizando contenedores Docker (recomendado) o de forma local a través de tu IDE.

### Opción A: Ejecución con Docker Compose (Recomendado)
Este método levantará automáticamente una instancia de base de datos MySQL 8 y construirá todos los microservicios en una red de Docker.
**Requisitos:** Tener Docker y Docker Desktop instalados y corriendo.

1. Abre una terminal en la raíz del proyecto.
2. Ejecuta el comando para compilar el proyecto (opcional pero recomendado):
   ```bash
   ./gradlew clean build -x test
   ```
3. Levanta los contenedores:
   ```bash
   docker-compose up --build -d
   ```
4. Los servicios tomarán un par de minutos en arrancar. Puedes ver los logs con: `docker-compose logs -f`.
5. Para detener el ecosistema, ejecuta: `docker-compose down`.

### Opción B: Ejecución Local Manual (IDE + XAMPP)
Este método es ideal para depurar (debug) y desarrollo local.
**Requisitos:** Tener XAMPP (con MySQL activado en el puerto 3306) o MySQL Server local. JDK 17 o superior.

**1. Automático mediante Script (Windows):**
Hemos incluido un script automatizado para levantar todo el ecosistema local de una vez.
1. Abre XAMPP y presiona **"Start"** en MySQL.
2. Haz clic derecho sobre el archivo `start-all.ps1` y selecciona **"Ejecutar con PowerShell"** (o ejecútalo desde tu terminal con `.\start-all.ps1`).
3. Se abrirá una ventana de terminal por cada microservicio. ¡Así podrás ver los logs de cada uno de forma totalmente independiente! (Para apagarlos, solo cierra las ventanas).

**2. Manual desde el IDE:**
1. Abre XAMPP y presiona **"Start"** en MySQL.
2. Abre el proyecto en tu IDE favorito (IntelliJ IDEA, Eclipse, VS Code).
3. Inicia el `gateway-service` primero (esto es opcional, pero recomendado).
4. Inicia los demás microservicios ejecutando la clase `Application` de cada uno. Las properties locales (`application.properties`) ya están configuradas para buscar la base de datos local automáticamente.

---

## ✅ Pruebas Unitarias y Cobertura
El proyecto incluye suites completas de pruebas unitarias (`JUnit 5` + `Mockito`), evaluando lógica de negocio, manejo de excepciones (`GlobalExceptionHandler`), asincronía (`WebClient`) y despliegue de contexto. 
- Cobertura global del proyecto: **> 89%**
- Para ejecutar las pruebas localmente:
  ```bash
  ./gradlew test
  ```
