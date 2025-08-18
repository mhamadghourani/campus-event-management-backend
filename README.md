Campus Event Management Backend

This is a Spring Boot backend API for managing users, events, and event registrations. You can use it in your front-end app to create users, log in, manage events, and register for events.

API Endpoints

Authentication

POST /auth/signup – Register a new user.
Body: { "username": "john", "email": "john@example.com", "password": "123456", "role": "ROLE_STUDENT" }

POST /auth/login – Log in and get a JWT token.
Body: { "username": "john", "password": "123456" }

Users

GET /api/users – Get all users (admin only).

Events

POST /api/events/create – Create a new event (admin only).
Body: { "title": "Test Event", "description": "Desc", "location": "Library", "dateTime": "2025-08-20T15:00:00", "capacity": 100 }

GET /api/events – Get all events.

GET /api/events/{id} – Get one event by ID.

Registrations

POST /api/registrations – Register a user for an event.
Body: { "userId": 1, "eventId": 1 }

GET /api/registrations – Get all registrations.

How to Use

Clone the repo:

git clone https://github.com/mhamadghourani/campus-event-management-backend.git


Run the Spring Boot project (CampusEventManagementApplication.java).

Open Postman or your front-end app.

Use the endpoints above. Make sure to include the JWT token in headers for protected endpoints.
