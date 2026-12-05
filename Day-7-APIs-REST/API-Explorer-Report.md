
# API Explorer Report

## 1. Introduction

This mini-project explores REST APIs using Postman and JSONPlaceholder. It demonstrates how clients communicate with servers using different HTTP methods and receive responses in JSON format.

## 2. Tools Used

- Postman – For sending and testing API requests.
- JSONPlaceholder – For practising API requests using a free fake REST API.
- GitHub – For documenting and storing the project.


## 3. API Experiments

| HTTP Method | Purpose | Endpoint | Status |
|---|---|---|---|
| GET | Retrieve a post | /posts/1 | 200 OK |
| POST | Create a post | /posts | 201 Created |
| PUT | Replace a post | /posts/1 | 200 OK |
| PATCH | Update selected fields | /posts/1 | 200 OK |
| DELETE | Request deletion of a post | /posts/1 | 200 OK |
| HEAD | Retrieve response headers without the body | /posts/1 | 200 OK |
| OPTIONS | Check supported communication methods | /posts/1 | 204 No Content |

## 4. Key Observations

- GET retrieves data from the server.
- POST sends new data to the server.
- PUT replaces the existing resource data.
- PATCH updates selected fields.
- DELETE requests removal of a resource.
- API responses include HTTP status codes.
- JSON is commonly used for exchanging data between clients and servers.
-  HEAD retrieves response headers without returning a response body.
- OPTIONS helps identify the communication methods supported by an endpoint.

## 5. Frontend, Backend and Database

**Frontend:** The user interface through which users interact with an application.

**Backend:** The server-side component that processes requests and sends responses.

**Database:** Stores and manages application data.

## 6. Conclusion

Through this mini-project, I gained practical experience with REST APIs, HTTP methods, JSON request bodies, response status codes and Postman. This activity helped me understand how applications communicate with servers.

## 7. Reference

JSONPlaceholder: https://jsonplaceholder.typicode.com/

Postman: https://www.postman.com/
