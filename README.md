# 🔔 Notification Service

## 📌 Overview

This project is a **Notification Proof of Concept (POC)** built using **Spring Boot (Java 21)**.
It demonstrates how notifications can be handled between two parties:

👉 **Employer ↔ Employee**

Every action performed on a task triggers a notification to the relevant user.

---

## 🎯 Objective

To build a **centralized notification service** that:

* Sends notifications for task-related events
* Supports **bidirectional communication** (Employer → Employee & Employee → Employer)
* Stores notifications in a database
* Allows users to view and manage their notifications

---

## 🧩 Features

### 🔔 Notification Events

* TASK_ASSIGNED
* TASK_COMPLETED
* TASK_UPDATED
* TASK_DUE
* (Extensible for future events)

---

### ⚙️ Core Functionalities

* Send notification (with default or custom message)
* Fetch all notifications for a user
* Fetch unread notifications
* Fetch read notifications
* Mark notification as read

---

### ✅ Validation & Error Handling

* Field-level validation using `@Valid`
* Global exception handling
* Proper HTTP status codes (400, 404, 500)

---

### 📊 Logging

* Implemented using **SLF4J**
* Logs for:

  * API requests
  * Notification creation
  * Errors & validations

---

## 🏗️ Architecture

```
Controller → Service → Repository → MySQL Database
```

* **Controller** → Handles API requests
* **Service** → Business logic
* **Repository** → Database interaction
* **Database** → Stores notifications

---

## 🗄️ Database Schema

### Table: `notifications`

| Column      | Type      |
| ----------- | --------- |
| id          | BIGINT    |
| sender_id   | BIGINT    |
| receiver_id | BIGINT    |
| event_type  | VARCHAR   |
| message     | VARCHAR   |
| is_read     | BOOLEAN   |
| created_at  | TIMESTAMP |

---

## 📡 API Endpoints

### 🔹 Send Notification

```http
POST /actions/notify
```

#### Request Body

```json
{
  "senderId": 1,
  "receiverId": 2,
  "eventType": "TASK_ASSIGNED",
  "message": "Complete this by today"
}
```

---

### 🔹 Get All Notifications

```http
GET /notifications/{userId}
```

---

### 🔹 Get Unread Notifications

```http
GET /notifications/{userId}/unread
```

---

### 🔹 Get Read Notifications

```http
GET /notifications/{userId}/read
```

---

### 🔹 Mark Notification as Read

```http
PUT /notifications/{id}/read
```

---

## 🔁 Example Flow

### ✅ Employer assigns task

* Employer → sends request
* Employee receives notification:

```
"Task assigned to you"
```

---

### ✅ Employee completes task

* Employee → sends request
* Employer receives notification:

```
"Task completed"
```

---

## 🧪 Testing

Use **Postman** to test APIs:

* Send notifications using `/actions/notify`
* Fetch notifications using `/notifications/{userId}`
* Mark notifications as read

---

## ⚠️ Design Decisions

* ❌ No ENUM used → Used String-based event types for flexibility
* ❌ No “fetch all users” API → Ensures data privacy
* ✅ Single service → Keeps POC simple and focused
* ✅ Employer & Employee simulated via API calls

---

## 🚀 Future Enhancements

* 🔐 JWT Authentication
* 🔔 Real-time notifications (WebSocket)
* 📩 Kafka-based async processing
* 📊 Pagination & unread count
* 🧠 Configurable event types

---

## 🛠️ Tech Stack

* Java 21
* Spring Boot 3.x
* Spring Data JPA
* MySQL
* Lombok
* SLF4J Logging

---

## 👨‍💻 Author

**Uday Kiran Gujja**

---

## 🎯 Summary

This POC demonstrates a **scalable and flexible notification system** that can be extended into a real-world microservices architecture.

---
