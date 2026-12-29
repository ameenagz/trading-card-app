# Trading Card App

Users keep a collection of trading cards, browse other collectors' cards, and send trade offers.

Revature TRNG-2499, Project 3, Angular Group 1

## Team

- Jaylen Davis
- Ameen Aghazadeh
- Kevin Hernandez
- Zachary Cimorelli

## Tech stack

- Backend: Java, Spring Boot, Spring Data JPA, Spring Security, PostgreSQL
- Frontend: Angular, TypeScript

## Repo layout

- `backend/` Spring Boot API
- `frontend/` Angular app

## Workflow

1. Branch from `main` (example: `feature/login`)
2. Commit small and often
3. Open a pull request and have one teammate review it

## Run the backend

You need Java 21 and PostgreSQL.

1. Create a database named `trading_card_app`
2. Check the username and password in `backend/src/main/resources/application.properties`
3. Start the API on http://localhost:8080:

```
cd backend
./mvnw spring-boot:run
```

Run the login tests (they use an in-memory database):

```
cd backend
./mvnw test -Dtest=AuthControllerTests
```

## API: accounts and login

| Method | Path | What it does | Login needed |
| --- | --- | --- | --- |
| POST | `/api/auth/register` | Create a Regular or Business account | No |
| POST | `/api/auth/login` | Log in and start a session | No |
| GET | `/api/auth/me` | Get the logged-in user | Yes |
| POST | `/api/auth/logout` | Log out and end the session | No |

Login uses a session cookie, so Angular requests need `withCredentials: true`.
Anyone can view cards with `GET /api/cards`. Paths under `/api/admin` are for admins, and all other API calls need a login.

## To add

Architecture, database design, API endpoints, setup steps, testing, and who did what.
