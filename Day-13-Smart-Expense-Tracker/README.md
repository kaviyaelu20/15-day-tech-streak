
# Smart Expense Tracker

A full-stack web application designed to help users manage daily expenses, organize spending by category, monitor monthly budgets, and visualize their financial activity.

Built as part of the **Future Makers Hub (FMH) 15-Day Tech Streak**.

## Live Demo

- **Frontend:** https://smart-expense-tracker-frontend-9j5y.onrender.com
- **Backend API:** https://smart-expense-tracker-api-4fb8.onrender.com/api/expenses

## Features

- Add, view, edit and delete daily expenses.
- Categorize expenses for better financial tracking.
- Calculate total monthly spending.
- View category-wise spending summaries.
- Visualize expenses using doughnut charts.
- Compare budget and spending using bar charts.
- Set monthly budgets and track remaining balances.
- Store expense records using an H2 database.

## Screenshots

### Dashboard
![Dashboard](screenshots/day13-dashboard.png)

### Monthly Summary
![Monthly Summary](screenshots/day13-monthly-summary.png)

### Expense Charts
![Expense Charts](screenshots/day13-expense-charts.png)

### Budget Tracker
![Budget Tracker](screenshots/day13-budget-tracker.png)

### Deployed Frontend
![Live Frontend](screenshots/day14-live-frontend.png)

### Deployed Backend
![Live Backend](screenshots/day14-live-backend.png)

## Technology Stack

**Frontend**
- HTML5
- CSS3
- JavaScript
- Chart.js

**Backend**
- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- REST APIs

**Database**
- H2 Database

**Tools and Deployment**
- Git and GitHub
- GitHub Codespaces
- Docker
- Render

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

## Running Locally

### Backend

```bash
cd Day-13-Smart-Expense-Tracker/backend/expense-tracker
./mvnw spring-boot:run
```

The backend runs on port `8081`.

### Frontend

Open another terminal:

```bash
cd Day-13-Smart-Expense-Tracker/frontend
python3 -m http.server 5500
```

Open the forwarded port 5500 URL in your browser.

For local development, configure the frontend API URL and backend CORS origin appropriately.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/expenses` | Retrieve all expenses |
| POST | `/api/expenses` | Add a new expense |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |
| GET | `/api/expenses/summary/{year}/{month}` | Retrieve monthly summary |

## Deployment

The application is deployed using Render.

- Frontend hosted as a Render Static Site.
- Backend hosted as a Render Web Service.
- Docker used to package the backend.
- CORS configured for frontend-backend communication.
- Production configuration uses the `prod` Spring Boot profile.

## Database and Storage

- Local development uses a file-based H2 database.
- Production currently uses an in-memory H2 database.
- Monthly budget settings are stored using browser local storage.

**Limitation:** Production expense records may reset when the backend restarts or redeploys because persistent database storage is not configured.

## AI-Assisted Development

AI tools were used as learning and development assistants throughout this project.

They helped with:
- Understanding Spring Boot concepts and REST API development.
- Debugging errors and resolving configuration issues.
- Learning database integration and Docker.
- Improving frontend-backend communication.
- Understanding deployment steps and troubleshooting.
- Reviewing code and improving project documentation.

The development process involved implementing, testing, debugging and verifying each feature.

## Learning Outcomes

Through this project, I gained practical experience in:

- Full-stack application development.
- Java and Spring Boot.
- REST API creation and integration.
- Database connectivity using Spring Data JPA and H2.
- Frontend development using HTML, CSS and JavaScript.
- Data visualization using Chart.js.
- Docker and application deployment.
- Git, GitHub and version control.
- Debugging and problem-solving.

## Project Journey

| Day | Milestone |
|---|---|
| Day 13 | Smart Expense Tracker development |
| Day 14 | Deployment and documentation |
| Day 15 | Final testing, polishing and showcase |

## Conclusion

Building the Smart Expense Tracker helped me transform theoretical concepts into a working full-stack application.

This project strengthened my confidence in learning new technologies, solving technical challenges and building applications through practical experience.

**Built with consistency, curiosity and a willingness to learn.**

*Future Makers Hub – 15-Day Tech Streak*
