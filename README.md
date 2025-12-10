# ⚡ Energy Management Platform — Microservices Architecture

A distributed system for managing users and smart IoT devices that monitor energy consumption.  
The system is built using a **microservices** architecture with **asynchronous event synchronization**.

---

## 🚀 Microservices Overview

| Service | Responsibility | DB | Communication |
|--------|----------------|----|---------------|
| **User Microservice** | Manages user profiles | PostgreSQL | HTTP + RabbitMQ Producer |
| **Device Microservice** | Manages energy devices | PostgreSQL | HTTP + RabbitMQ Producer |
| **Auth Microservice** | Authentication + JWT | PostgreSQL | HTTP |
| **Monitoring Microservice** | Processes real-time device data | PostgreSQL | RabbitMQ Consumer |
| **Frontend (React + Vite)** | UI for admins & clients | Browser | HTTP via Traefik |
| **Device Simulator** | Sends simulated measurements | – | RabbitMQ Producer |
| **Traefik Gateway** | Route-based API reverse proxy | – | HTTP |

---

## 🔄 Asynchronous Data Synchronization

When a **user or device is created**, a **SyncEvent** is published:

| Event Type | Publisher | Subscribers |
|-----------|-----------|-------------|
| `USER_CREATED` | User-Service | Device-Service (create shadow for assignment) |
| `DEVICE_CREATED` | Device-Service | Monitoring-Service (create device shadow) |

✔ Ensures **eventual consistency**  
✔ No direct DB-to-DB coupling between microservices  
✔ Fully scalable & fault-tolerant

---

## 📡 Real-Time Monitoring

The **Device Simulator** sends energy measurements every **10 minutes** to RabbitMQ:

