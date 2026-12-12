# Smart Expense Tracker

A beginner-friendly full-stack web application to record daily expenses, organize spending by category, track monthly budgets, and visualize financial activity.

## Live Demo

- **Frontend:** https://smart-expense-tracker-frontend-9j5y.onrender.com
- **Backend API:** https://smart-expense-tracker-api-4fb8.onrender.com/api/expenses

The application is deployed using Render.

## Features

- Add new expenses with description, amount, category, and date.
- View all recorded expenses.
- Edit and delete expenses.
- Calculate total monthly spending.
- View category-wise expense summaries.
- Visualize spending using a doughnut chart.
- Compare budget and spending using a bar chart.
- Set a monthly budget and track the remaining balance.
- Store expense records using an H2 database.

## Tech Stack

**Frontend**
- HTML
- CSS
- JavaScript
- Chart.js

**Backend**
- Java 17
- Spring Boot
- Spring Data JPA
- Maven

**Database**
- H2 Database

**Deployment**
- Render Static Site (Frontend)
- Render Web Service (Backend)
- Docker

## Project Structure

```text
Day-13-Smart-Expense-Tracker/
├── backend/
│   └── expense-tracker/
│       ├── src/
│       ├── Dockerfile
│       ├── pom.xml
│       └── mvnw
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── screenshots/
└── README.md
```

## How to Run Locally

### 1. Start the Backend

Navigate to:

```bash
cd backend/expense-tracker
```

Run:

```bash
./mvnw spring-boot:run
```

Backend runs on port `8081`.

### 2. Start the Frontend

Open another terminal and navigate to:

```bash
cd Day-13-Smart-Expense-Tracker/frontend
```

Run:

```bash
python3 -m http.server 5500
```

Open the forwarded port 5500 URL in your browser.

**Note:** Update the API URL in `frontend/script.js` and the allowed frontend origin in `CorsConfig.java` when running in a different environment.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/expenses` | View all expenses |
| POST | `/api/expenses` | Add an expense |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |
| GET | `/api/expenses/summary/{year}/{month}` | Get monthly summary |

## Deployment Details

- Frontend is deployed as a Render Static Site.
- Backend is deployed as a Render Web Service.
- Docker is used to package the Spring Boot backend.
- CORS is configured to allow communication between the deployed frontend and backend.
- Production uses the `prod` Spring Boot profile.

## Database and Storage

- Local development uses a file-based H2 database.
- Production uses an in-memory H2 database.
- Monthly budgets are saved in browser local storage.

**Production limitation:** Since the hosted database is in-memory and does not use persistent storage, expense records may reset when the backend restarts or redeploys.

## Screenshots

Screenshots of the application are available in the `screenshots/` folder.

## Learning Outcomes

- Building REST APIs using Spring Boot.
- Connecting a frontend to a backend.
- Performing CRUD operations.
- Working with a relational database.
- Creating data visualizations using Chart.js.
- Managing monthly budgets with JavaScript.
- Deploying a full-stack application using Docker and Render.
- Using Git and GitHub for version control.

## Project Status

Completed as part of my 15-Day Tech Streak.

**Day 13:** Smart Expense Tracker development.

**Day 14:** Deployment and documentation.

