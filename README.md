# Campus Event Management API

This is a simple backend API for managing users, events, and event registrations.  
**Important:** Do not open the base URL in a browser. The endpoints are only usable via **Postman** with the correct paths.

**Base URL:**  
https://campus-event-management-backend-lq3n.onrender.com/

---

## 1. Authentication

### Sign Up
POST /auth/signup  
Body (JSON):
{
  "username": "john",
  "email": "john@example.com",
  "password": "123456",
  "role": "ROLE_STUDENT"
}
Description: Create a new user. Default role is ROLE_STUDENT if not provided.  
Response: "User registered!"

### Login
POST /auth/login  
Body (JSON):
{
  "username": "john",
  "password": "123456"
}
Description: Login to get a JWT token.  
Response: JWT token string.

---

## 2. Users

### Get All Users
GET /api/users  
Headers: Authorization: Bearer <JWT_TOKEN>  
Description: Returns a list of all registered users.

---

## 3. Events

### Create Event
POST /api/events/create  
Headers: Authorization: Bearer <JWT_TOKEN>  
Body (JSON):
{
  "title": "Test Event",
  "description": "Description here",
  "location": "Library",
  "dateTime": "2025-08-20T15:00:00",
  "capacity": 100
}
Description: Creates a new event. Only admins can create events.  
Response: "Event created: Test Event"

### Get All Events
GET /api/events  
Headers: Authorization: Bearer <JWT_TOKEN>  
Description: Returns all events.

---

## 4. Registrations

### Register for Event
POST /api/registrations/register  
Headers: Authorization: Bearer <JWT_TOKEN>  
Body (JSON):
{
  "userId": 1,
  "eventId": 1
}
Description: Registers a user to an event.  
Response: Registration object with user and event details.

### Get All Registrations
GET /api/registrations  
Headers: Authorization: Bearer <JWT_TOKEN>  
Description: Returns all event registrations.

---

## Notes
1. **Always use Postman** and include the full endpoint path.  
   Example: `https://campus-event-management-backend-lq3n.onrender.com/auth/signup`  
2. **Do not open the base URL in a browser**—it will show a white-label error page.  
3. Always include the JWT token in the Authorization header for protected endpoints:  

   Key: Authorization  
   Value: Bearer <YOUR_JWT_TOKEN>
