# SmartRent

A desktop property rental management system that connects property owners and renters. Built in Java and MySQL by a team of five over five sprints as a BSc (Hons) Computing coursework project.

## Features

**Renters**
- Register, search for properties and save favourites
- Apply for a property and track the application
- View leases, rate properties and message owners

**Property owners**
- Register, then add and manage property listings with photos
- Review rental applications
- Create leases and generate them as PDFs

**Admin and accounts**
- Admin dashboard and user management
- Passwords hashed with BCrypt
- Password recovery using a one-time code sent by email

## Tech stack

| Area | Tools |
|---|---|
| Language | Java (Swing desktop interface) |
| Database | MySQL, 9 relational tables |
| Libraries | iText 7 (PDF), jBCrypt, Jakarta Mail, Thumbnailator |
| Build | NetBeans / Ant |

## Project structure

The code separates the interface, logic and database access:

- `src/view` – screens
- `src/Controller` – application logic
- `src/DAO` – database queries
- `src/Model` – data classes
- `src/database` – database connections
- `schema.sql` – database schema

## Run it locally

You need JDK 25, MySQL and NetBeans.

1. Clone the repository:
   ```
   git clone https://github.com/subechhakarki/SmartRent.git
   ```
2. Run `schema.sql` in MySQL to create the `SmartRent` database.
3. Set your own MySQL username and password in `src/database/mySQLConnection.java` and `src/database/OwnerDBConnection.java`.
4. Open the project in NetBeans and run it. The main class is `smartrent.SmartRent`.

Password recovery emails the code, so a mail server must be running. By default the app looks for a local test server (`localhost:1025`). To send real emails, change the settings in `mail_config.properties`. Do not commit real email passwords.

## My role

**Subechha Karki – Scrum Master and lead developer**

- Ran daily stand-ups and sprint reviews across five sprints
- Designed and normalized the database
- Built renter registration, property search, password recovery and PDF lease generation
- Set up the Git branching workflow and led merge conflict resolution

[Portfolio](https://www.subechha.com.np) · [LinkedIn](https://www.linkedin.com/in/subechha-karki-2b06a5295/)
