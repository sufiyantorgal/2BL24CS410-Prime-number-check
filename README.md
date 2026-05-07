# Prime Number Checker

## Student Details

| Field         | Details                          |
|---------------|----------------------------------|
| Name          | Sufiyan Torgal                   |
| USN           | 2BL24CS410                       |
| Branch        | Computer Science & Engineering   |
| Semester      | VI Semester                      |
| Subject       | Advanced Java Programming        |
| Problem No.   | Problem 50                       |

## Problem Statement

This application is a Prime Number Checker developed using Java Servlets. The user provides a positive integer through an HTML form, and the Servlet determines if the number is prime, provides a technical explanation, and lists the first five prime numbers greater than the input.

## Technologies Used

- Java (Jakarta Servlets)
- HTML5, CSS3 (Internal styling)
- Apache Tomcat 10
- Eclipse IDE

## How to Run This Project

1. Import the project into Eclipse as a Dynamic Web Project.
2. Ensure Apache Tomcat 10 is configured as the target runtime.
3. Right-click the project folder → **Run As** → **Run on Server**.
4. Access the application in your browser at: `http://localhost:8080/PrimeNumberChecker/index.html`

## Screenshots

### Input Form
<img width="1920" height="1200" alt="image" src="https://github.com/user-attachments/assets/f6ec1d53-3ea6-43f1-b533-c457378fbf80" />



### Output / Result Page
<img width="1920" height="1200" alt="image" src="https://github.com/user-attachments/assets/c4b09a7c-3823-4fe8-bf61-dfe2dd03c4b4" />


## Servlet Concept Practiced

This project demonstrates the implementation of **doGet** and **doPost** methods. The form data is submitted via a POST request to the Servlet, which then dynamically generates the result page using the `PrintWriter` object, while also handling edge cases like 0 and 1.
