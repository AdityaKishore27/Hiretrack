# HireTrack - Job Board API

A RESTful job board backend built with Spring Boot supporting a complete hiring workflow.

## Tech Stack
- Java 17
- Spring Boot 3.5
- Spring Security + JWT
- Spring Data JPA + Hibernate
- MySQL
- Maven
- Lombok

## Features
- JWT-based stateless authentication
- Role-based access control (EMPLOYER / APPLICANT)
- Employers can post job listings and manage applications
- Applicants can search, filter, and apply to jobs
- Application status workflow (Pending → Accepted/Rejected)
- Paginated job search with filters (title, location, job type)
- Global exception handling and input validation

## API Endpoints

### Auth
- POST /api/auth/register
- POST /api/auth/login

### Jobs
- GET /api/jobs (search and filter)
- GET /api/jobs/{id}
- POST /api/jobs (EMPLOYER only)

### Applications
- POST /api/applications (APPLICANT only)
- GET /api/applications/my (APPLICANT only)
- GET /api/applications/job/{jobId} (EMPLOYER only)
- PATCH /api/applications/{id}/status (EMPLOYER only)

## Running Locally
1. Clone the repo
2. Create MySQL database: `CREATE DATABASE hiretrack_db;`
3. Update `application.yaml` with your MySQL credentials
4. Run `HireTrackApplication.java`
5. App runs on `http://localhost:8080`
