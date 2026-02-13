#  Transporter Assignment System

A simple Spring Boot backend application that assigns transporters to delivery lanes in an optimized way.

The goal is to:
- cover all lanes
- minimize total transportation cost
- use transporters efficiently



---

## Tech Stack

- Java 17+
- Spring Boot
- Maven


---

## How to Run

### 1. Clone the project

git clone <url>  
cd transporter-assignment

### 2. Build

mvn clean package

### 3. Start the app

mvn spring-boot:run

OR

java -jar target/transporter-assignment-1.0.0.jar

App runs at:

http://localhost:8080

---

## API Endpoints

### 1. Submit Input Data

POST /api/v1/transporters/input



Example:

`{
"lanes": [
{"id": 1, "origin": "Mumbai", "destination": "Delhi"}
],

"transporters": [
{
"id": 1,
"name": "T1",
"laneQuotes": [
{"laneId": 1, "quote": 5000}
  ]
 }
 ]
}

---

### 2. Get Optimized Assignment

POST /api/v1/transporters/assignment

Example:

{
"maxTransporters": 3
}

Returns:
- selected transporters
- lane assignments
- total cost

---



