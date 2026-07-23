# Sistema de Gestión de Contactos

Aplicación web desarrollada con **Spring Boot** siguiendo el patrón de arquitectura **MVC**, diseñada para administrar contactos de manera sencilla e intuitiva. Permite registrar, consultar, editar y eliminar contactos, almacenando la información en una base de datos MySQL.

## Características

- 📋 Listado de contactos
- ➕ Registro de nuevos contactos
- ✏️ Edición de contactos existentes
- 🗑️ Eliminación de contactos
- 💾 Persistencia de datos con MySQL
- 🎨 Interfaz responsiva utilizando Bootstrap
- 🏛️ Arquitectura MVC con Spring Boot

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- MySQL
- Maven
- Bootstrap 5
- Lombok

## Estructura del proyecto

```
src
├── main
│   ├── java
│   │   └── gm.contactos
│   │       ├── controlador
│   │       ├── modelo
│   │       ├── repositorio
│   │       └── servicio
│   └── resources
│       ├── static
│       ├── templates
│       └── application.properties
```

## Funcionalidades

- Visualizar todos los contactos registrados.
- Agregar nuevos contactos.
- Editar la información de un contacto.
- Eliminar contactos existentes.
- Navegación sencilla mediante una interfaz web.

## Requisitos

- Java 21
- Maven
- MySQL Server

## Configuración

Crear una base de datos llamada:

```sql
contactos_db
```

Configurar las credenciales de conexión en:

```
src/main/resources/application.properties
```

Ejemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/contactos_db
spring.datasource.username=root
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Ejecución

Clonar el repositorio:

```bash
git clone https://github.com/tu-usuario/contactos.git
```

Entrar al proyecto:

```bash
cd contactos
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

Abrir en el navegador:

```
http://localhost:8080
```

## Objetivos de aprendizaje

Este proyecto permitió reforzar conocimientos en:

- Desarrollo de aplicaciones web con Spring Boot.
- Arquitectura Modelo-Vista-Controlador (MVC).
- Operaciones CRUD.
- Persistencia de datos con Spring Data JPA y Hibernate.
- Integración con bases de datos MySQL.
- Uso de Thymeleaf para generar vistas dinámicas.
- Diseño de interfaces con Bootstrap.

## Mejoras futuras

- Búsqueda de contactos.
- Paginación de resultados.
- Validación de formularios.
- Autenticación de usuarios con Spring Security.
- API REST para integración con otras aplicaciones.
- Contenerización mediante Docker.

## Autor

**Juan Carlos Hernández Montero**

Estudiante de Ingeniería en Sistemas Computacionales con interés en el desarrollo de aplicaciones empresariales utilizando Java y Spring Boot.
