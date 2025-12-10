
# SkyLink – Online Flight Booking REST API (Spring Boot + Maven)

SkyLink is a **backend-only flight booking system** built for a travel agency transitioning from manual flight booking to a centralized digital platform.  
This API backend can be used by **Web Apps, Mobile Apps, Admin Portals, and Partner Systems**.

This README includes:

✔ Complete API Documentation  
✔ Request/Response Examples  
✔ Architecture Diagram  
✔ Database Schema  
✔ Setup Instructions  
✔ Postman-ready Sample Bodies  

---

# 📌 Table of Contents

1. [Tech Stack](#tech-stack)  
2. [Architecture Overview](#architecture-overview)  
3. [Database Schema](#database-schema)  
4. [Project Structure](#project-structure)  
5. [Setup & Installation](#setup--installation)  
6. [Environment Configuration](#environment-configuration)  
7. [API Endpoints](#api-endpoints)  
    - User APIs  
    - Flight APIs  
    - Booking APIs  
8. [Postman Examples](#postman-examples)  
9. [Swagger Documentation](#swagger-documentation)  
10. [Future Enhancements](#future-enhancements)  
11. [License](#license)

---

# 🛠 Tech Stack

| Layer | Technology |
|-------|------------|
| Backend Framework | Spring Boot 3.x |
| Database | MySQL |
| Language | Java 17 |
| ORM | Hibernate / JPA |
| Build Tool | Maven |
| Validation | Jakarta Bean Validation |
| API Docs | Swagger (springdoc-openapi) |

---

# 🏗 Architecture Overview

```
                    +-----------------------------+
                    |        Frontend UI          |
                    | (Web / Mobile / Portal)     |
                    +--------------+--------------+
                                   |
                                   ▼
                        +----------------------+
                        |     REST API Layer   |
                        |   (Controllers)      |
                        +----------------------+
                                   |
                                   ▼
                        +----------------------+
                        |    Service Layer     |
                        |  (Business Logic)    |
                        +----------------------+
                                   |
                                   ▼
                        +----------------------+
                        | Repository Layer     |
                        | (JPA Repositories)   |
                        +----------------------+
                                   |
                                   ▼
                        +----------------------+
                        |     MySQL Database    |
                        +----------------------+
```

---

# 🗄 Database Schema

## **User Table**
| Column | Type |
|--------|------|
| id | BIGINT |
| name | VARCHAR |
| email | VARCHAR (unique) |
| password | VARCHAR |
| phone | VARCHAR |
| role | ENUM(CUSTOMER, ADMIN) |

---

## **Flight Table**
| Column | Type |
|--------|------|
| id | BIGINT |
| flight_number | VARCHAR |
| airline | VARCHAR |
| source_airport | VARCHAR |
| destination_airport | VARCHAR |
| departure_time | DATETIME |
| arrival_time | DATETIME |
| total_seats | INT |
| available_seats | INT |
| fare_per_seat | DOUBLE |
| enabled | BOOLEAN |

---

## **Booking Table**
| Column | Type |
|--------|------|
| id | BIGINT |
| pnr | VARCHAR |
| user_id | FK(User) |
| flight_id | FK(Flight) |
| number_of_seats | INT |
| total_amount | DOUBLE |
| status | ENUM(PENDING_PAYMENT, CONFIRMED, CANCELLED) |
| booking_time | DATETIME |

---

## **Passenger Table**
| Column | Type |
|--------|------|
| id | BIGINT |
| booking_id | FK(Booking) |
| full_name | VARCHAR |
| age | INT |
| gender | VARCHAR |
| id_proof_type | VARCHAR |
| id_proof_number | VARCHAR |

---

# 📁 Project Structure

```
src/main/java/com/skylink
│
├── controller/
│   ├── UserController.java
│   ├── FlightController.java
│   └── BookingController.java
│
├── service/
│   ├── UserService.java
│   ├── FlightService.java
│   ├── BookingService.java
│   └── impl/
│       ├── UserServiceImpl.java
│       ├── FlightServiceImpl.java
│       └── BookingServiceImpl.java
│
├── entity/
│   ├── User.java
│   ├── Flight.java
│   ├── Booking.java
│   ├── Passenger.java
│   └── Payment.java
│
├── repository/
│   ├── UserRepository.java
│   ├── FlightRepository.java
│   ├── BookingRepository.java
│   └── PassengerRepository.java
│
└── exception/
    ├── GlobalExceptionHandler.java
    ├── ResourceNotFoundException.java
    └── BadRequestException.java
```

---

# 🚀 Setup & Installation

## 1. Clone the Repository

```bash
git clone https://github.com/your-username/skylink-flight-booking.git
cd skylink-flight-booking
```

## 2. Install Dependencies

```bash
mvn clean install
```

## 3. Create MySQL Database

```sql
CREATE DATABASE skylink_db;
```

## 4. Run Application

```bash
mvn spring-boot:run
```

---

# ⚙ Environment Configuration

Update `application.properties`:

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/skylink_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# 📚 API Endpoints

---

# 👤 USER APIs

## **1. Register User**
POST `/api/users`

### Request
```json
{
  "name": "Rohit Sharma",
  "email": "rohit@example.com",
  "password": "secret123",
  "phone": "9876543210"
}
```

---

## **2. Login**
POST `/api/users/login?email=rohit@example.com&password=secret123`

---

## **3. Get User Profile**
GET `/api/users/{id}`

---

## **4. Update User**
PUT `/api/users/{id}`

```json
{
  "name": "Rohit Updated",
  "email": "rohit@example.com",
  "phone": "9998887776"
}
```

---

# ✈ FLIGHT APIs (ADMIN)

## **1. Add Flight**
POST `/api/flights`

```json
{
  "flightNumber": "SK101",
  "airline": "SkyLink Airways",
  "sourceAirport": "DEL",
  "destinationAirport": "BOM",
  "departureTime": "2025-01-10T10:30:00",
  "arrivalTime": "2025-01-10T12:30:00",
  "totalSeats": 180,
  "farePerSeat": 4500
}
```

---

## **2. Update Flight**
PUT `/api/flights/{id}`

---

## **3. Delete Flight**
DELETE `/api/flights/{id}`

---

## **4. Enable/Disable Flight**
PATCH `/api/flights/{id}/status?enabled=true`

---

## **5. Search Flights**
POST `/api/flights/search`

```json
{
  "sourceAirport": "DEL",
  "destinationAirport": "BOM",
  "journeyDate": "2025-01-10",
  "airline": "SkyLink",
  "departureTimeFrom": "09:00",
  "departureTimeTo": "13:00"
}
```

---

# 🎟 BOOKING APIs

## **1. Create Booking**
POST `/api/bookings`

```json
{
  "userId": 1,
  "flightId": 1,
  "numberOfSeats": 2,
  "passengers": [
    {
      "fullName": "Rohit Sharma",
      "age": 30,
      "gender": "Male",
      "idProofType": "AADHAAR",
      "idProofNumber": "1234-5678-9012"
    }
  ]
}
```

---

## **2. Get Booking by ID**
GET `/api/bookings/{id}`

---

## **3. Get Booking by PNR**
GET `/api/bookings/pnr/{pnr}`

---

## **4. Get Bookings for User**
GET `/api/bookings/user/{userId}`

---

## **5. Cancel Booking**
DELETE `/api/bookings/{id}`

---

## **6. Confirm Payment**
POST `/api/bookings/{id}/confirm-payment`

---

# 🧪 Swagger Documentation

Once the app runs, visit:

```
http://localhost:8080/swagger-ui/index.html
```

---

# 🔮 Future Enhancements

- JWT authentication  
- Role-based access control  
- Email/SMS notifications  
- Real payment gateway  
- Admin dashboard  
- Docker & Kubernetes deployment  

---

# 📜 License

MIT License.
