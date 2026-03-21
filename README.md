# Gestor de Turnos – JSP / Servlets / MVC

Aplicación web interna para la gestión de turnos y usuarios, desarrollada en Java EE 8 con arquitectura MVC.

## 📝 Descripción
El sistema permite al personal administrativo gestionar turnos y usuarios. Los clientes no acceden directamente: se les crea un usuario y reciben notificaciones por email o WhatsApp cuando se aproxima su turno.

## 🎯 Problema que resuelve
Optimiza la asignación de turnos y evita el ingreso de datos inválidos mediante validaciones previas a la persistencia. Esto mantiene la aplicación estable, rápida y segura.

## 🧱 Arquitectura
- MVC para la estructura general.
- Singleton para la conexión y consultas a la base de datos.
- Filtros para control de acceso y protección de rutas.

## 🛠 Tecnologías utilizadas
- Java EE 8  
- Servlets  
- JSP + lógica embebida  
- Filtros  
- Maven  
- MySQL  
- JPA (EclipseLink)
- Bootstrap

## ✨ Características principales
- Gestión de usuarios y turnos.
- Notificaciones automáticas.
- Validaciones previas a la base de datos.
- Control de acceso por roles.
- Arquitectura limpia y mantenible.

## 🚀 Cómo ejecutar el proyecto
1. Clonar el repositorio.
2. Importar como proyecto Maven.
3. Configurar MySQL y `persistence.xml`.
4. Ejecutar en un servidor Java EE.

## 👨‍💻 Autor
Matías Sonoda – Backend Developer Jr (Java)




