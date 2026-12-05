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


## 2. POST Request – Create a New Post

**HTTP Method:** POST

**API Endpoint:**
`https://jsonplaceholder.typicode.com/posts`

**Purpose:**
To send new data to the server and create a post.

**Request Body:**
```json
{
  "title": "My First API Request",
  "body": "I am learning APIs and REST on Day 7 of my 15-Day Tech Streak.",
  "userId": 1
}
```

**Response Status:** 201 Created

**Response Format:** JSON

**Generated Post ID:** 101

**Observation:**
The server successfully accepted the POST request and returned the submitted data along with a newly generated post ID.

**Screenshot:** `screenshots/POST-Create-Post.png`

**Note:** JSONPlaceholder simulates POST operations. The created post is not permanently stored.


## 3. PUT Request – Update an Existing Post

**HTTP Method:** PUT

**API Endpoint:**
`https://jsonplaceholder.typicode.com/posts/1`

**Purpose:**
To update an existing post by replacing its data.

**Request Body:**
```json
{
  "userId": 1,
  "id": 1,
  "title": "Updated API Learning Post",
  "body": "I am learning PUT requests as part of my 15-Day Tech Streak."
}
```

**Response Status:** 200 OK

**Response Format:** JSON

**Updated Post ID:** 1

**Observation:**
The server successfully processed the PUT request and returned the updated post details in JSON format.

**Screenshot:** `screenshots/PUT-Update-Post.png`

**Note:** JSONPlaceholder simulates PUT operations. The changes are not permanently stored.
