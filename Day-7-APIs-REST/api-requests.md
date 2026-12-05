# API Requests Documentation

## 1. GET Request – Retrieve a Post

**HTTP Method:** GET

**API Endpoint:**
`https://jsonplaceholder.typicode.com/posts/1`

**Purpose:**
To retrieve a specific post from the server.

**Response Status:** 200 OK

**Response Format:** JSON

**Sample Response:**
```json
{
  "userId": 1,
  "id": 1,
  "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
  "body": "quia et suscipit..."
}
```

**Observation:**
The server successfully processed the GET request and returned the requested post details in JSON format.

**Screenshot:** `screenshots/GET-Request-Post-1.png`

---

More API requests will be documented here as I explore POST, PUT, PATCH and DELETE methods.
