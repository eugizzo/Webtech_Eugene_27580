# Servlet Assignments

This project contains two servlet-based web applications for learning servlet fundamentals.

## Project Structure

```
servlet-assignments/
├── pom.xml                          
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── servlets/
│   │   │       ├── LoginServlet.java        # Assignment 1
│   │   │       └── RedirectServlet.java     # Assignment 2
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml                  # Servlet mappings
│   │       ├── login.html                   # Assignment 1 form
│   │       └── redirect.html                # Assignment 2 form
```

## Assignments Overview

### Assignment 1: Login Servlet

**File:** [LoginServlet.java](src/main/java/servlets/LoginServlet.java)

- **Form:** [login.html](src/main/webapp/login.html)
- **Endpoint:** `POST /login`
- **Functionality:**
  - Accepts username and password
  - If password length < 8 characters: displays "Hello {username}, your password is weak. Try a strong one."
  - Otherwise: displays "Welcome {username}"

### Assignment 2: Send Redirect

**File:** [RedirectServlet.java](src/main/java/servlets/RedirectServlet.java)

- **Form:** [redirect.html](src/main/webapp/redirect.html)
- **Endpoint:** `POST /redirect`
- **Functionality:**
  - Accepts a search query input
  - Uses `sendRedirect()` to redirect to Google Search with the query
  - URL: `https://www.google.com/search?q={encodedQuery}`

## Prerequisites

- **Java 11 or later**
- **Maven 3.6 or later**
- **Apache Tomcat 9 or later** (for running the application)

## Build Instructions

1. **Navigate to the project directory:**
   ```bash
   cd c:\Users\PC\Desktop\eugene-27580
   ```

2. **Build the project using Maven:**
   ```bash
   mvn clean package
   ```

3. **The WAR file will be created at:**
   ```
   target/servlet-assignments.war
   ```

## Running the Application

### Option 1: Using Tomcat Maven Plugin

Run the application directly with Maven:

```bash
mvn tomcat7:run
```

2. Access the application:
   - `http://localhost:8080/servlet-assignments/login.html` (Assignment 1)
   - `http://localhost:8080/servlet-assignments/redirect.html` (Assignment 2)


## Testing the Assignments

### Testing Assignment 1 (Login Servlet)

1. Navigate to: `http://localhost:8080/servlet-assignments/login.html`
2. Enter a username (e.g., "john")
3. Try two scenarios:
   - **Weak password:** Enter a password with less than 8 characters (e.g., "pass123")
     - Expected response: "Hello john, your password is weak. Try a strong one."
   - **Strong password:** Enter a password with 8 or more characters (e.g., "myPassword123")
     - Expected response: "Welcome john"

     <img width="1920" height="1080" alt="Screenshot (664)" src="https://github.com/user-attachments/assets/31a35c86-861b-4b67-aa39-0f49fc7e0745" />


### Testing Assignment 2 (Redirect Servlet)

1. Navigate to: `http://localhost:8080/servlet-assignments/redirect.html`
2. Enter a search query (e.g., "Java servlets")
3. Click the "Fetch (Redirect to Google)" button
4. Expected behavior: Browser redirects to Google Search with your query
   - Example: `https://www.google.com/search?q=Java+servlets`

