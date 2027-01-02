DriveEase Car Rental System



Semester Project - Team Project IT

Vistula University



Project Description



DriveEase is a web-based car rental application developed by two students for the Semester Project. The application allows users to browse available rental cars, check prices and make reservations online.



Live Application

https://driveease-car-rental-ytlo.onrender.com



GitHub Repository

https://github.com/vistula-team-project-73414/driveease-car-rental



Technologies Used



Java 21

Spring Boot

Spring Data JPA

HTML

CSS

JavaScript

REST API

PostgreSQL

Supabase

H2 Database

Docker

Render

GitHub



Application Features



View available rental cars

View rental prices

Check car availability

Add new cars

Update car information

Delete cars

Create car reservations

Enter customer details

Select rental dates

View bookings

Cancel bookings

Receive booking confirmation



Application Architecture



The frontend uses HTML, CSS and JavaScript.



The backend uses Java Spring Boot and provides REST API endpoints.



Spring Data JPA handles database operations.



The application uses H2 for local development and PostgreSQL hosted on Supabase for deployment.



Docker is used to package the application, and Render hosts the public website.



Application flow:



Browser -> REST API -> Spring Data JPA -> Database



Database Structure



Car

id

brand

model

pricePerDay

available



Booking

id

customerName

customerEmail

startDate

endDate

car\_id



Each booking is connected to a car through a database relationship.



REST API Endpoints



GET /api/cars - View all cars

GET /api/cars/{id} - View a specific car

POST /api/cars - Add a car

PUT /api/cars/{id} - Update car information

DELETE /api/cars/{id} - Delete a car



GET /api/bookings - View all bookings

GET /api/bookings/{id} - View a booking

POST /api/bookings - Create a booking

DELETE /api/bookings/{id} - Cancel a booking



Example Car Request



POST /api/cars



{

&#x20; "brand": "Toyota",

&#x20; "model": "Corolla",

&#x20; "pricePerDay": 150,

&#x20; "available": true

}



Example Booking Request



POST /api/bookings



{

&#x20; "customerName": "Test Customer",

&#x20; "customerEmail": "test@example.com",

&#x20; "carId": "1",

&#x20; "startDate": "2027-01-05",

&#x20; "endDate": "2027-01-08"

}



How to Run the Application



Requirements:

Java 21

Git

Internet connection



Clone the repository:



git clone https://github.com/vistula-team-project-73414/driveease-car-rental.git



Open the project folder:



cd driveease-car-rental



Run the application on Windows:



.\\mvnw.cmd spring-boot:run



Open the website:



http://localhost:8080



Build and Test



.\\mvnw.cmd clean package



Database Configuration



Local development uses a persistent H2 database.



Production uses PostgreSQL hosted on Supabase.



Production database settings are configured through Render environment variables.



DB\_URL

DB\_USERNAME

DB\_PASSWORD



Database credentials are not stored in the repository.



Deployment



DriveEase is deployed using Docker on Render.



Public application:

https://driveease-car-rental-ytlo.onrender.com



Team Members and Contributions



Student 1

Student ID: 73414



Contributions:

Spring Boot project setup

Java backend development

Car management REST API

Booking REST API

Database configuration

Initial frontend development

Docker configuration

Render deployment

Backend testing



Student 2

Student ID: 73198



Contributions:

Frontend styling

CSS improvements

Responsive website design

Navigation improvements

Booking form styling

Frontend testing

Application screenshots

API screenshots

GitHub commits and Pull Requests



GitHub Collaboration



Both students contributed using GitHub.



Separate branches were created for different features.



Changes were committed and merged through Pull Requests.



Testing



The application was tested locally and online.



Tests included:

Spring Boot startup

Adding cars through the REST API

Displaying rental cars

Creating reservations

Booking confirmation

Database persistence

Public deployment



Screenshots



screenshots/homepage.png

screenshots/booking-form.png

screenshots/booking-confirmation.png

screenshots/car-api.png

screenshots/booking-api.png



Project Status



DriveEase has been developed and deployed successfully.



The main car management and booking features are operational.



Authors



Student 1: 73414

Student 2: 73198

