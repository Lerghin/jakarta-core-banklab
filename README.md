# 🏦 BankLab - Jakarta EE Core System

Este proyecto es una implementación de un sistema bancario robusto utilizando el stack purista de **Jakarta EE 10**. El objetivo principal es demostrar el dominio de las bases de la ingeniería de software en Java, evitando la "magia" de los frameworks automáticos y priorizando el control total sobre la arquitectura.

## 🚀 Características Principales
* **Persistencia Profesional:** Uso de UUIDs nativos, auditoría automática de entidades (`@PrePersist`) y manejo de zonas horarias con `OffsetDateTime`.
* **Seguridad:** Hashing de contraseñas con BCrypt integrado en el flujo de persistencia.
* **Interfaz Basada en Componentes:** Frontend desarrollado con Jakarta Faces (JSF) utilizando el sistema de plantillas Facelets.
* **Arquitectura Desacoplada:** Servicios inyectados mediante CDI y exposición de API REST.

## 🛠 Stack Tecnológico
* **Runtime:** Payara Server 6.2025 (Jakarta EE 10)
* **Base de Datos:** PostgreSQL
* **ORM:** EclipseLink (JPA)
* **Seguridad:** Java BCrypt
* **Control de Versiones:** Git

## 📈 Próximamente
* Implementación de **WebSockets** para notificaciones en tiempo real.
* Panel de administración con **PrimeFaces**.