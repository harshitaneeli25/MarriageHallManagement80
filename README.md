
# Marriage Hall Booking Management System

## Project Overview
The Marriage Hall Booking Management System is a web-based application developed to simplify and manage marriage hall reservations. It allows users to add, view, update and cancel bookings through an interactive dashboard.

## Technologies Used
- **Frontend:** HTML, CSS, JavaScript
- **Backend:** Java, Spring Boot
- **API:** REST API
- **Database:** H2 Database
- **IDE:** Eclipse
- **Server:** Apache Tomcat

## Features
- Add new marriage hall bookings.
- View all booking records.
- Update existing booking details.
- Cancel bookings.
- Manage booking status (Confirmed, Pending, Cancelled).
- Dashboard showing total and status-wise bookings.
- Filter bookings by event date.
- Filter halls by minimum capacity.
- Generate booking status reports.

## Project Architecture

The application follows a four-layer architecture:

1. **Controller Layer:** Handles HTTP requests and REST API endpoints.
2. **Service Layer:** Contains business logic.
3. **Repository Layer:** Communicates with the database.
4. **Database Layer:** Stores marriage hall booking information.

## Project Structure

```text
MarriageHallBooking/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/marriagehall/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── MarriageHallBookingApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── style.css
│   │       │   └── script.js
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Database Details

**Table:** MarriageHallBookings

| Column | Description |
|---|---|
| BookingID | Primary Key |
| CustomerName | Customer name |
| HallName | Marriage hall name |
| EventDate | Event date |
| HallCapacity | Hall capacity |
| RentAmount | Hall rent |
| BookingStatus | Booking status |

## API Base URL

```text
http://localhost:8081/api/v1/hall-bookings
```

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an Existing Maven Project.
3. Configure the database in `application.properties`.
4. Update Maven dependencies.
5. Run `MarriageHallBookingApplication.java` as a Spring Boot Application.
6. Open your browser and visit:

```text
http://localhost:8081/
```

## Project Objective

The main objective is to reduce manual work, simplify marriage hall reservation management and maintain booking records efficiently.

## Developed For

College Mini Project Demonstration and Viva  
Department of Computer Science and Engineering  
Alva's Institute of Engineering and Technology





outputlink:   http://localhost:8081/

<img width="1917" height="857" alt="image" src="https://github.com/user-attachments/assets/0737256a-67a1-414c-ae04-ec8c631f37df" />
