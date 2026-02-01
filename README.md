# Servlet Assignments

This project contains two servlet-based web applications for learning servlet fundamentals.

## Project Structure

```
servlet-assignments/
├── pom.xml                          # Maven configuration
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

The application will be available at: `http://localhost:8080/servlet-assignments`

### Option 2: Manual Deployment

1. Deploy the WAR file to Tomcat:
   - Copy `target/servlet-assignments.war` to `$CATALINA_HOME/webapps/`
   - Restart Tomcat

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

### Testing Assignment 2 (Redirect Servlet)

1. Navigate to: `http://localhost:8080/servlet-assignments/redirect.html`
2. Enter a search query (e.g., "Java servlets")
3. Click the "Fetch (Redirect to Google)" button
4. Expected behavior: Browser redirects to Google Search with your query
   - Example: `https://www.google.com/search?q=Java+servlets`

## Key Implementation Details

### LoginServlet
- Uses `doPost()` method to handle form submissions
- Validates password length (< 8 characters)
- Returns HTML response with appropriate message
- `doGet()` redirects to login.html

### RedirectServlet
- Uses `doPost()` method to handle form submissions
- Encodes search query for URL safety using `URLEncoder`
- Uses `sendRedirect()` to redirect to Google Search
- `doGet()` redirects to redirect.html

### web.xml
- Maps `/login` URL pattern to `LoginServlet`
- Maps `/redirect` URL pattern to `RedirectServlet`

## Troubleshooting

**Build fails with Maven:**
- Ensure Java 11+ is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Run: `mvn clean install` (with internet connection for downloading dependencies)

**Application won't start:**
- Check if port 8080 is available
- Verify Tomcat is running (if using manual deployment)
- Check Tomcat logs for errors

**Forms not submitting:**
- Ensure JavaScript is enabled in browser
- Check browser console for errors
- Verify servlet mappings in web.xml are correct

## Learning Outcomes

After completing these assignments, you will understand:
- How to create servlet classes extending `HttpServlet`
- Handling HTTP POST requests with `doPost()` method
- Getting request parameters with `getParameter()`
- Generating HTML responses with `PrintWriter`
- Using `sendRedirect()` for client-side redirects
- URL encoding query parameters
- Configuring servlets in web.xml
- Building and deploying WAR files with Maven

