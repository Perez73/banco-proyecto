# Sistema Bancario - API REST

Proyecto desarrollado con **Java 17** y **Spring Boot** aplicando arquitectura por capas (Domain, Infrastructure, Services, Controllers). 

El sistema gestiona cuentas bancarias, préstamos, transferencias con expiración programada y un módulo de bitácora para auditoría de eventos.

---

## 🏗️ Arquitectura y Lógica del Sistema

El proyecto sigue una estructura basada en principios de **Diseño Guiado por el Dominio (DDD)** y separación de responsabilidades:

```text
src/main/java/application/
├── domain/                  # Entidades del negocio y Objetos de Valor (Value Objects)
│   ├── models/             # Customer, Loan, Person, Transfer, User, BankAccount
│   └── valueObjects/       # Tipos inmutables (ej. TransferStatus)
├── infrastructure/         # Acceso a datos y persistencia
│   └── repositories/       # Interfaces Spring Data JPA (BankAccount, Transfer, Bitacora)
├── services/               # Lógica de negocio y tareas programadas
│   ├── LoanService.java
│   ├── TransferService.java
│   ├── TransferExpirationScheduler.java
│   └── BitacoraService.java
├── controllers/            # Endpoints REST para exposición de la API
└── config/                 # Configuraciones de beans y beans simulados (Mocks)
