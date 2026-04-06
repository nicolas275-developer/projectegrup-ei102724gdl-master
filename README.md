<div align="center">
  <img src="https://img.shields.io/badge/Spring_Boot-F2F4F9?style=for-the-badge&logo=spring-boot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/Thymeleaf-%23005C0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white" alt="Thymeleaf">
</div>

# 🏔️ MoRMaS

**MoRMaS** es la plataforma de gestión de competiciones y **Carreras por Montaña** para la Federación de Actividades de Montaña de la Comunidad Valenciana.

## ✨ Características y Funcionalidades

- **Gestión de Competiciones:** Búsqueda e inscripción en carreras de montaña activas.
- **Roles de Usuario:**
  - `Atletas / Participantes:` Pueden inscribirse en carreras, consultar sus participaciones pasadas y visualizar tablas de clasificación generales.
  - `Promotores / Administradores:` Encargados de gestionar (crear, modificar y cancelar) las competiciones.
- **Generación de PDFs:** Creación automática de certificados o listados gracias a la integración de la librería `iTextPDF`.
- **Notificaciones por Email:** Integración con `spring-boot-starter-mail` para avisos de inscripción y otras notificaciones.

## 💻 Arquitectura y Stack Tecnológico

El proyecto está desarrollado utilizando los siguientes estándares de la industria y la universidad:

- **Backend:** Java 11, Spring Boot 2.6.3 (Spring MVC, Spring JDBC).
- **Frontend / Vistas:** HTML5, CSS3 Premium Custom Styling, JS, Bootstrap 4 y Thymeleaf.
- **Base de Datos:** PostgreSQL.
- **Construcción / Dependencias:** Maven.
- **Otras dependencias:** Jasypt (Encriptación), iTextPDF.

## 🚀 Instalación y Ejecución Local

Sigue estos pasos para compilar y ejecutar el proyecto de forma local:

### 1. Clonar el repositorio y acceder
```bash
git clone <URL_DEL_REPOSITORIO>
cd projectegrup-ei102724gdl-master
```

### 2. Configuración de Base de Datos
El proyecto requiere conectarse a la Base de Datos. La conexión actual (en `application.properties`) apunta al servidor UJI:
```properties
spring.datasource.url=jdbc:postgresql://db-aules.uji.es:5432/ei102724gdl
spring.datasource.username=ei102724gdl
spring.datasource.password=ei102724gdl
```
*(Si deseas correrlo de manera 100% aislada, puedes cambiar esto a un contenedor local de Postgres y montar el esquema de la BD correspondiente).*

### 3. Compilar el proyecto (Maven)
Asegúrate de que el script de maven tenga permisos de ejecución, luego realiza una compilación limpia:

```bash
chmod +x mvnw
./mvnw clean package -DskipTests
```

### 4. Lanzar la aplicación
Puedes inicializar el servidor web ejecutando:

```bash
./mvnw spring-boot:run
```

La aplicación estará disponible en tu navegador en `http://localhost:8080`.

## 🤝 Autoría
Proyecto Laboratorio **EI1027** - Universitat Jaume I (UJI). Rediseñado y optimizado para ofrecer una experiencia UI inmersiva y un código robusto.
