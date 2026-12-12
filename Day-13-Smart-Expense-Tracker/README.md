
# Smart Expense Tracker

A beginner-friendly web application to record daily expenses, organize spending by category, track monthly budgets, and visualize financial activity.

## Features

- Add new expenses with description, amount, category, and date.
- View all recorded expenses.
- Edit and delete expenses.
- Calculate total monthly spending.
- View category-wise expense summaries.
- Visualize spending using a doughnut chart.
- Compare budget and spending using a bar chart.
- Set a monthly budget and track the remaining balance.
- Store expense records persistently using an H2 database.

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

## Project Structure

```text
Day-13-Smart-Expense-Tracker/
├── backend/
│   └── expense-tracker/
│       ├── src/
│       ├── pom.xml
│       └── mvnw
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── screenshots/
└── README.md
```

## How to Run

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

## Budget Storage

Monthly budgets are saved in browser local storage. Expense records are stored in the H2 database.

## Learning Outcomes

- Building REST APIs using Spring Boot.
- Connecting a frontend to a backend.
- Performing CRUD operations.
- Working with a relational database.
- Creating data visualizations using Chart.js.
- Managing monthly budgets with JavaScript.

## Project Status

Completed as part of my 15-Day Tech Streak.
