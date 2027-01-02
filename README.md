# SmartRent

A desktop property rental management system that connects property owners and renters. Built in Java and MySQL by a team of five over five sprints as a BSc (Hons) Computing coursework project.

<!-- Add 3 or 4 screenshots here: login, renter dashboard, owner dashboard, lease PDF -->

## Features

**Renters**
- Register, search for properties and save favourites
- Apply for a property and track the application
- View leases, rate properties and message owners

**Property owners**
- Register, then add and manage property listings with photos
- Review, approve or reject rental applications
- Create leases and generate them as PDFs

**Admins**
- Approve or reject new property owners
- Search, edit, suspend and delete user accounts
- View platform statistics and all listings

## Security

- Passwords are hashed with BCrypt
- Accounts lock temporarily after repeated failed logins
- Password recovery uses a one-time code sent by email, which expires after 5 minutes

## Tech stack

| Area | Tools |
|---|---|
| Language | Java (Swing desktop interface) |
| Database | MySQL, 9 relational tables |
| Libraries | iText 7 (PDF), jBCrypt, Jakarta Mail, Thumbnailator |
| Build | NetBeans / Ant |

## Project structure

- `src/view`: screens
- `src/Controller`: application logic
- `src/DAO`: database queries
- `src/Model`: data classes
- `src/database`: database connections
- `schema.sql`: database schema

## Run it locally

You need JDK 25, MySQL and NetBeans.

1. Clone the repository:
   ```
   git clone https://github.com/subechhakarki/SmartRent.git
   ```
2. Run `schema.sql` in MySQL. It creates the `SmartRent` database and a demo admin account. **It also drops any existing SmartRent tables.**
3. Copy `db_config.example.properties` to `db_config.properties` and set your own MySQL username and password in it. Git ignores this file, so your password stays on your computer.
4. Open the project in NetBeans and run it. The main class is `smartrent.SmartRent`.

The demo admin login is written in the comments of `schema.sql`. Change it before using the app for anything real.

Password recovery needs a mail server. By default the app looks for a local test server at `localhost:1025`. To send real emails, change `mail_config.properties`, and do not commit real email passwords.

## My role

**Subechha Karki, Scrum Master and lead developer**

- Ran daily stand-ups and sprint reviews across five sprints
- Designed and normalized the database
- Built renter registration, property search, password recovery and PDF lease generation
- Set up the Git branching workflow and led merge conflict resolution

## Team

Subechha Karki, Bibek Bidari, Prashna Poudel, Rasty Shah and Shasank

[Portfolio](https://www.subechha.com.np) · [LinkedIn](https://www.linkedin.com/in/subechha-karki-2b06a5295/)
