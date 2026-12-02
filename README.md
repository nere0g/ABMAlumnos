# ABM de Alumnos — Sistema de Gestión de Stock

Módulo de Alta, Baja y Modificaciónde alumnos, desarrollado como parte de una aplicación destinada a la gestión y control de stock del taller de una escuela técnica.

El proyecto permite administrar la información de los alumnos mediante operaciones CRUD y gestionar su información de forma estructurada, utilizando una arquitectura de n capas y una base de datos MySQL.

## Tecnologías utilizadas

- Java: Desarrollo de la aplicación y lógica de negocio.
- MySQL: Almacenamiento y gestión de datos.
- XAMPP: Servidor local y administración del servicio MySQL.
- Arquitectura N Capas: Separación de responsabilidades y organización del proyecto.

## Funcionalidades

- Alta de nuevos alumnos.
- Consulta y listado de alumnos.
- Modificación de datos existentes.
- Eliminación de alumnos.
- Validación de datos antes de realizar operaciones.
- Persistencia de información mediante MySQL.
- Conexión entre la aplicación Java y la base de datos.
- Organización del código mediante arquitectura N Capas.

## Arquitectura

El proyecto utiliza una arquitectura n capas, separando las distintas responsabilidades de la aplicación para facilitar su organización, mantenimiento y escalabilidad.

La estructura se divide principalmente en:

- Capa de presentación(Formulario): interacción con el usuario.
- Capa de lógica de negocio(Service): procesamiento y validación de la información.
- Capa de acceso a datos(DAO): comunicación con la base de datos.
- Capa de entidades(Modelo): representación de los datos utilizados por el sistema.
- Capa de Exceptions: Excepciones previas a el ingreso a la base de datos.

Esta separación permite mantener un código más organizado y facilita futuras modificaciones o ampliaciones del sistema.

## Base de datos

La aplicación utiliza MySQL para almacenar la información de los alumnos.

El servidor de base de datos se ejecuta de forma local mediante XAMPP.

### Requisitos

Para ejecutar el proyecto se necesita:

- Java instalado.
- MySQL.
- XAMPP.
- Base de datos correspondiente al proyecto.

##  Ejecución

1. Instalar y ejecutar XAMPP.
2. Iniciar el servicio MySQL desde el panel de XAMPP.
3. Crear/importar la base de datos del proyecto.
4. Configurar los datos de conexión a MySQL en la aplicación.
5. Ejecutar el proyecto desde el entorno de desarrollo correspondiente.

##  Objetivo del proyecto

El objetivo principal es desarrollar un módulo funcional para la administración de alumnos dentro de un sistema de gestión de stock para el taller escolar, aplicando conceptos de:

- Programación Orientada a Objetos.
- Operaciones CRUD.
- Manejo de bases de datos.
- Conexión entre Java y MySQL.
- Arquitectura N Capas.
- Validación y manejo de datos.

##  Proyecto académico

Proyecto desarrollado en el marco de la formación técnica en programación, aplicando conocimientos de desarrollo de software, bases de datos y arquitectura de aplicaciones.
