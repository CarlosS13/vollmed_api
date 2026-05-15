# VollMed API

API REST desarrollada en Java para la gestión de turnos médicos, pacientes y profesionales de salud.  
Este proyecto fue creado como práctica de arquitectura backend utilizando el ecosistema de Spring Boot, aplicando conceptos modernos de desarrollo de APIs REST, seguridad, validaciones y persistencia de datos.

Repositorio: https://github.com/CarlosS13/vollmed_api

---

# 🎯 Objetivos del proyecto

Este proyecto fue desarrollado con fines educativos y de práctica profesional para:

Aprender arquitectura backend moderna
Implementar APIs REST robustas
Aplicar seguridad con JWT
Trabajar con persistencia de datos
Implementar reglas de negocio reales
Utilizar buenas prácticas de desarrollo con Spring Boot

---

# 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- Hibernate
- MySQL
- Maven
- Flyway Migration
- Lombok
- Bean Validation
- Swagger / OpenAPI
- Insomnia/Postman para pruebas de endpoints

---

# 📋 Funcionalidades principales

## 👨‍⚕️ Gestión de médicos
- Registro de médicos
- Listado paginado
- Actualización de datos
- Eliminación lógica
- Validaciones de negocio

## 🧑‍🤝‍🧑 Gestión de pacientes
- Registro de pacientes
- Modificación de información
- Eliminación lógica
- Validaciones automáticas

## 📅 Gestión de turnos médicos
- Reserva de consultas
- Validación de disponibilidad
- Cancelación de turnos
- Reglas de negocio para horarios

## 🔐 Seguridad y autenticación
- Login de usuarios
- Autenticación mediante JWT
- Protección de endpoints con Spring Security

## 📄 Documentación de API
- Integración con Swagger/OpenAPI
- Visualización y prueba de endpoints desde navegador

---

# 🏗️ Arquitectura del proyecto

El proyecto sigue una arquitectura en capas:

- `controller` → Manejo de endpoints REST
- `service` → Reglas de negocio
- `repository` → Acceso a datos
- `domain` → Entidades y DTOs
- `infra` → Configuraciones de seguridad y excepciones

También se aplican buenas prácticas como:

- DTOs para transferencia de datos
- Validaciones con Bean Validation
- Manejo global de errores
- Migraciones de base de datos con Flyway
- Separación de responsabilidades

---

# ⚙️ Configuración del proyecto

## Requisitos

- Java 17+
- Maven
- MySQL

## Clonar repositorio

```bash
git clone https://github.com/CarlosS13/vollmed_api.git
```
---

# 👨‍💻 Autor

Desarrollado por Carlos Sanchez.

GitHub: https://github.com/CarlosS13

---
