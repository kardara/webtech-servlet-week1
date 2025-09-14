

# Java Servlet Course - Week 1

Hello everyone! This README summarizes what we covered today and includes assignments to help you practice and reinforce your learning  

---

## Today’s Agenda

In this session, we introduced the fundamentals of Java Servlets and explored how to create a simple web application using **Eclipse IDE** and **Apache Tomcat**. Here’s a detailed breakdown:

- ✅ **Introduction to Servlets**  
  Servlets are Java programs that run on a server and handle client requests, typically HTTP requests from web browsers. They allow dynamic content generation and are a core part of Java EE web applications.

- ✅ **Eclipse IDE and Tomcat Setup**  
  We set up the Eclipse IDE and configured the Apache Tomcat server, which is required to run and test servlet applications.

- ✅ **Servlet Web Project**  
  We created a new dynamic web project in Eclipse, which includes the necessary structure for servlets, such as `WEB-INF` and `web.xml`.

- ✅ **Create a Servlet**  
  Learned how to create a Java class that extends `HttpServlet` and override methods such as `doGet` and `doPost` to handle HTTP requests.

- ✅ **HTTP Methods: doGet and doPost**  
  - `doGet`: Handles GET requests, usually for reading data or displaying forms.  
  - `doPost`: Handles POST requests, used to submit data to the server.  
  These methods allow the servlet to process different types of client requests.

- ✅ **RequestDispatcher**  
  RequestDispatcher allows forwarding a request from one servlet to another servlet or JSP page. This is useful to separate processing logic from presentation.

---

## Class Assignment

We practiced creating a basic form and servlet interaction:  

- **Form fields:** First Name, Last Name, Age  
- **Servlet task:** Display a greeting message using the submitted data.

**Example Output:**  
```text
My names are {firstName} {lastName}.
````

---

## 3-Day Project: Mini Calculator & Info App

This project allows you to apply the concepts learned today and practice some basic Java logic inside a servlet.

### Project Description

Create a web application with a form that captures user information and performs simple arithmetic calculations. Use **GET** to display the form and **POST** to handle submission. Forward the results to a separate page using **RequestDispatcher**.

### Form Fields

* First Name
* Last Name
* Age
* Two numbers for calculation
* Operation dropdown: Add, Subtract, Multiply, Divide

### Servlet Tasks

1. **GET request:** Display the input form.
2. **POST request:** Process the submitted form:

   * Perform the selected arithmetic operation on the two numbers.
   * Check if the user’s age is ≥ 18 and display “Adult” or “Minor”.
3. **Display results** on a new page using **RequestDispatcher**.

**Example Output:**

```text
Hello {firstName} {lastName}.
Age: {age} → Adult/Minor
Result of {number1} {operation} {number2} = {result}
```

### Optional Challenge

* Add a “Reset” button to return to the form.
* Display a custom message if the calculation result is greater than 100, e.g., “Big number!”

---

## Goals

* Reinforce servlet concepts: GET, POST, RequestDispatcher
* Practice Java basics inside servlets: variables, conditionals, arithmetic
* Gain experience creating dynamic web content using Java

---

## Submission

* Complete the project and submit the **project folder** including all servlet and JSP files.
* **Deadline:** 3 days from today.