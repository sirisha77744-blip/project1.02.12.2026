# Hospital Management System - No Database

Java 17 + JSP + Jakarta Servlets. No MySQL, JDBC, or external database is required.
Compatible with Apache Tomcat 10.1.

## Features
- Admin login/logout
- Dashboard
- Add and view patients
- Add and view doctors
- Book and view appointments

## Run
1. Install JDK 17+, Maven 3.8+, and Tomcat 10.1.
2. Open this project folder in a terminal.
3. Run: `mvn clean package`
4. Deploy `target/HospitalManagementSystem.war` to Tomcat 10.1's `webapps` folder.
5. Open `http://localhost:8080/HospitalManagementSystem/`

Demo login:
- Username: `admin`
- Password: `admin123`

## Important
Records are stored in the running Tomcat application memory. They are cleared when the application/server restarts or is redeployed. This is a learning demo; use fictional patient information only. Do not use the demo credentials or this sample app for real hospital operations.
