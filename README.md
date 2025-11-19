# Energy Management Platform — Microservices Project

## 📌 Overview

This project implements a distributed platform for managing users and smart devices, using a microservices architecture.  
It includes:

- **User microservice** — manages user profiles  
- **Device microservice** — manages energy-consuming devices  
- **Auth microservice** — handles authentication (JWT-based)  
- **Frontend** — dashboard for admin and clients  
- **Reverse Proxy (Traefik)**  
- **Full Docker Deployment**

---

# 📦 Architecture

The system follows a microservices architecture, each service having:

- Its own **database**
- Its own **deployment container**
- Clear REST APIs
- Communication via HTTP
- API Gateway via **Traefik**

---

# 🧱 Deployment Diagram (UML)

### **System Deployment Overview**

```puml
@startuml
node "Client Browser" {
  component "Frontend (Nginx)" as frontend
}

node "Traefik Reverse Proxy" as traefik

node "User Microservice" {
  component "User-Service (Spring Boot)" as userService
  database "User-DB (PostgreSQL)" as userDB
}

node "Device Microservice" {
  component "Device-Service (Spring Boot)" as deviceService
  database "Device-DB (PostgreSQL)" as deviceDB
}

node "Auth Microservice" {
  component "Auth-Service (Spring Boot)" as authService
  database "Auth-DB (PostgreSQL)" as authDB
}

frontend --> traefik : HTTP Requests
traefik --> userService : Routes /users/**
traefik --> deviceService : Routes /devices/**
traefik --> authService : Routes /auth/**

userService --> authService : POST /auth/register
deviceService --> userService : GET /users/{id}

userService --> userDB : JDBC
deviceService --> deviceDB : JDBC
authService --> authDB : JDBC

@enduml
