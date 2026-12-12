
const API_URL = "https://cuddly-fiesta-jrqwr44gxpv63pjj7-8081.app.github.dev/api/expenses";

// HTML elements
const expenseForm = document.getElementById("expenseForm");
const expenseList = document.getElementById("expenseList");
const totalElement = document.getElementById("total");

const summaryMonth = document.getElementById("summaryMonth");
const monthlyTotal = document.getElementById("monthlyTotal");
const expenseCount = document.getElementById("expenseCount");
const categorySummary = document.getElementById("categorySummary");

const monthlyBudgetInput = document.getElementById("monthlyBudget");
const saveBudgetButton = document.getElementById("saveBudget");
const budgetAmount = document.getElementById("budgetAmount");
const remainingBudget = document.getElementById("remainingBudget");
const budgetMessage = document.getElementById("budgetMessage");

// Chart variables
let categoryChart = null;
let budgetChart = null;

// Set current month
const today = new Date();

const currentMonth =
    today.getFullYear() + "-" +
    String(today.getMonth() + 1).padStart(2, "0");

summaryMonth.value = currentMonth;


// LOAD ALL EXPENSES

async function loadExpenses() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to load expenses");
        }

        const expenses = await response.json();

        expenseList.innerHTML = "";

        let total = 0;

        if (expenses.length === 0) {
            expenseList.innerHTML = "<p>No expenses added yet.</p>";
        }

        expenses.forEach(expense => {
            total += expense.amount;

            const item = document.createElement("div");
            item.className = "expense-item";

            item.innerHTML = `
                <strong>${expense.description}</strong>
                <p>₹${expense.amount} | ${expense.category}</p>
                <small>${expense.date}</small>
                <br><br>
                <button onclick="editExpense(${expense.id}, '${expense.description}', ${expense.amount}, '${expense.category}', '${expense.date}')">
                    Edit
                </button>
                <button onclick="deleteExpense(${expense.id})">
                    Delete
                </button>
            `;

            expenseList.appendChild(item);
        });

        totalElement.textContent = total.toFixed(2);

    } catch (error) {
        expenseList.textContent = "Unable to load expenses.";
        console.error(error);
    }
}


// ADD EXPENSE

expenseForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const expense = {
        description: document.getElementById("description").value,
        amount: Number(document.getElementById("amount").value),
        category: document.getElementById("category").value,
        date: document.getElementById("date").value
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(expense)
        });

        if (!response.ok) {
            throw new Error("Failed to add expense");
        }

        expenseForm.reset();

        await refreshDashboard();

        alert("Expense added successfully!");

    } catch (error) {
        alert("Unable to add expense.");
        console.error(error);
    }
});


// EDIT EXPENSE

async function editExpense(id, description, amount, category, date) {

    const newDescription = prompt("Enter new description:", description);
    if (newDescription === null) return;

    const newAmount = prompt("Enter new amount:", amount);
    if (newAmount === null) return;

    const newCategory = prompt("Enter new category:", category);
    if (newCategory === null) return;

    const newDate = prompt("Enter new date (YYYY-MM-DD):", date);
    if (newDate === null) return;

    if (
        !newDescription.trim() ||
        !Number.isFinite(Number(newAmount)) ||
        Number(newAmount) <= 0
    ) {
        alert("Please enter valid details.");
        return;
    }

    const updatedExpense = {
        description: newDescription,
        amount: Number(newAmount),
        category: newCategory,
        date: newDate
    };

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedExpense)
        });

        if (!response.ok) {
            throw new Error("Failed to update expense");
        }

        await refreshDashboard();

        alert("Expense updated successfully!");

    } catch (error) {
        alert("Unable to update expense.");
        console.error(error);
    }
}


// DELETE EXPENSE

async function deleteExpense(id) {

    if (!confirm("Are you sure you want to delete this expense?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Failed to delete expense");
        }

        await refreshDashboard();

        alert("Expense deleted successfully!");

    } catch (error) {
        alert("Unable to delete expense.");
        console.error(error);
    }
}


// MONTHLY EXPENSE SUMMARY

async function loadMonthlySummary() {

    if (!summaryMonth.value) return;

    const [year, month] = summaryMonth.value.split("-");

    try {
        const response = await fetch(
            `${API_URL}/summary/${year}/${month}`
        );

        if (!response.ok) {
            throw new Error("Failed to load summary");
        }

        const summary = await response.json();

        monthlyTotal.textContent =
            Number(summary.totalExpenses).toFixed(2);

        expenseCount.textContent = summary.expenseCount;

        categorySummary.innerHTML = "";

        if (Object.keys(summary.categoryTotals).length === 0) {
            categorySummary.textContent =
                "No expenses for this month.";
        } else {
            for (const category in summary.categoryTotals) {

                const amount = summary.categoryTotals[category];

                const item = document.createElement("p");

                item.textContent =
                    `${category}: ₹${amount.toFixed(2)}`;

                categorySummary.appendChild(item);
            }
        }

        updateCharts(summary.categoryTotals);

        updateBudget();

    } catch (error) {
        categorySummary.textContent =
            "Unable to load monthly summary.";

        console.error(error);
    }
}


// MONTHLY BUDGET

function getBudget() {
    return Number(
        localStorage.getItem(`budget-${summaryMonth.value}`)
    ) || 0;
}


function updateBudget() {

    const budget = getBudget();

    const spent = Number(monthlyTotal.textContent);

    const remaining = budget - spent;

    budgetAmount.textContent = budget.toFixed(2);

    remainingBudget.textContent = remaining.toFixed(2);

    if (budget === 0) {

        budgetMessage.textContent =
            "Set a budget to get started!";

    } else if (remaining < 0) {

        budgetMessage.textContent =
            `Budget exceeded by ₹${Math.abs(remaining).toFixed(2)}!`;

    } else if (remaining === 0) {

        budgetMessage.textContent =
            "You have used your entire budget!";

    } else {

        budgetMessage.textContent =
            `Great! You have ₹${remaining.toFixed(2)} left.`;
    }

    updateBudgetChart(budget, spent);
}


// SAVE BUDGET

saveBudgetButton.addEventListener("click", function() {

    const budget = Number(monthlyBudgetInput.value);

    if (!Number.isFinite(budget) || budget <= 0) {
        alert("Please enter a valid budget greater than zero.");
        return;
    }

    localStorage.setItem(
        `budget-${summaryMonth.value}`,
        budget
    );

    updateBudget();

    alert("Monthly budget saved successfully!");
});


// LOAD SAVED BUDGET

function loadBudget() {

    const savedBudget = getBudget();

    monthlyBudgetInput.value = savedBudget || "";

    updateBudget();
}


// CATEGORY DOUGHNUT CHART

function updateCharts(categoryTotals) {

    const categories = Object.keys(categoryTotals);

    const amounts = Object.values(categoryTotals);

    const categoryCanvas =
        document.getElementById("categoryChart");

    if (categoryChart) {
        categoryChart.destroy();
        categoryChart = null;
    }

    if (categories.length === 0) {
        return;
    }

    categoryChart = new Chart(categoryCanvas, {
        type: "doughnut",

        data: {
            labels: categories,

            datasets: [{
                label: "Expenses",
                data: amounts
            }]
        },

        options: {
            responsive: true,
            plugins: {
                legend: {
                    position: "bottom"
                }
            }
        }
    });
}


// BUDGET VS SPENDING BAR CHART

function updateBudgetChart(budget, spent) {

    const budgetCanvas =
        document.getElementById("budgetChart");

    if (budgetChart) {
        budgetChart.destroy();
    }

    budgetChart = new Chart(budgetCanvas, {
        type: "bar",

        data: {
            labels: ["Budget", "Spent", "Remaining"],

            datasets: [{
                label: "Amount (₹)",
                data: [
                    budget,
                    spent,
                    Math.max(budget - spent, 0)
                ]
            }]
        },

        options: {
            responsive: true,

            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
}


// CHANGE SELECTED MONTH

summaryMonth.addEventListener("change", async function() {

    await loadMonthlySummary();

    loadBudget();
});


// REFRESH DASHBOARD

async function refreshDashboard() {

    await loadExpenses();

    await loadMonthlySummary();

    loadBudget();
}


// INITIALIZE APPLICATION

async function initializeApp() {

    await refreshDashboard();
}

initializeApp();

