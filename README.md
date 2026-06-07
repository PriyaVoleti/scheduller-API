# Scheduler API

## Overview

Scheduler API is a Spring Boot application that manages trainer availability, subject preferences, and appointment bookings.

When a trainer signs up and provides their available working hours, the system automatically generates one-hour time slots within that time range. Trainers can associate themselves with one or more subjects, and users can browse available slots and book sessions for a specific subject.

For example, if a trainer specifies availability from **9:00 AM to 6:00 PM**, the system generates the following slots:

- 9:00 AM – 10:00 AM
- 10:00 AM – 11:00 AM
- 11:00 AM – 12:00 PM
- 12:00 PM – 1:00 PM
- 1:00 PM – 2:00 PM
- 2:00 PM – 3:00 PM
- 3:00 PM – 4:00 PM
- 4:00 PM – 5:00 PM
- 5:00 PM – 6:00 PM

Users can then select a subject and reserve an available slot with a trainer who teaches that subject.

## Features

- User authentication and registration
- Trainer availability management
- Automatic one-hour slot generation
- Subject management
- Trainer-subject mapping
- Slot booking functionality
- Prevention of double bookings
- RESTful API architecture

## Technology Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- MySQL

## Project Structure

- **Auth Controller** – Authentication and authorization operations
- **User Controller** – User management
- **Subject Controller** – Subject management
- **UserSubject Controller** – User-to-subject associations
- **Calendar Controller** – Availability and scheduling operations
- **Slots Controller** – Slot generation and booking operations

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL

### Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

## Future Enhancements

- Slot cancellation and rescheduling
- Email notifications
- Calendar integrations
- Recurring availability schedules
- Admin dashboard

