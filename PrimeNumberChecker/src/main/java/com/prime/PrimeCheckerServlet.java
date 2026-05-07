package com.prime;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * PrimeCheckerServlet handles the logic for checking if a given number is prime.
 * It also finds the next 5 prime numbers greater than the input.
 * 
 * Concept Practiced: doGet/doPost, Servlet Lifecycle, and Basic Algorithm Implementation.
 */
@WebServlet("/check-prime")
public class PrimeCheckerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles POST requests from the HTML form.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Retrieve the input number from the request
        String numStr = request.getParameter("number");
        
        // Start generating HTML response
        out.println("<html><head><title>Prime Checker Result</title>");
        out.println("<style>body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 50px; text-align: center; background-color: #f4f7f6; }");
        out.println(".result { border: 1px solid #ddd; padding: 30px; display: inline-block; border-radius: 12px; background-color: white; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }");
        out.println("h2 { color: #2c3e50; margin-bottom: 10px; } .prime { color: #27ae60; } .not-prime { color: #c0392b; }");
        out.println("p { color: #34495e; line-height: 1.6; }");
        out.println("a { display: inline-block; margin-top: 25px; padding: 10px 20px; background-color: #3498db; color: white; text-decoration: none; border-radius: 5px; transition: background 0.3s; }");
        out.println("a:hover { background-color: #2980b9; }</style>");
        out.println("</head><body>");
        out.println("<div class='result'>");

        try {
            int n = Integer.parseInt(numStr);
            
            // Validation: Ensure the number is positive
            if (n < 0) {
                out.println("<h2>Error</h2><p>Please enter a positive integer.</p>");
            } else {
                // Check if the number is prime
                boolean prime = isPrime(n);
                String resultStr = prime ? "is a Prime Number" : "is NOT a Prime Number";
                String cssClass = prime ? "prime" : "not-prime";
                
                out.println("<h2>Number: " + n + "</h2>");
                out.println("<h3 class='" + cssClass + "'>" + resultStr + "</h3>");
                
                // Get a short explanation based on the primality
                String explanation = getExplanation(n, prime);
                out.println("<p><strong>Explanation:</strong> " + explanation + "</p>");
                
                // Find and display the next 5 prime numbers
                List<Integer> nextPrimes = findNextPrimes(n, 5);
                out.println("<p><strong>First 5 prime numbers greater than " + n + ":</strong></p>");
                out.println("<p style='font-size: 1.2em; font-weight: bold; color: #3498db;'>" + 
                            nextPrimes.toString().replaceAll("[\\[\\]]", "") + "</p>");
            }
        } catch (NumberFormatException e) {
            // Handle cases where input is not a valid integer
            out.println("<h2>Error</h2><p>Invalid input detected. Please enter a valid integer.</p>");
        }
        
        out.println("<a href='index.html'>Go Back</a>");
        out.println("</div></body></html>");
    }

    /**
     * Delegates GET requests to doPost for consistent behavior.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    /**
     * Core logic to check if a number is prime.
     * Implements the optimization of checking divisors up to the square root of n.
     * Edge cases 0 and 1 are handled explicitly.
     */
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        // Loop from 2 up to the square root of n as per the optimization hint
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false; // If divisible, it's not prime
        }
        return true; // No divisors found, it's prime
    }

    /**
     * Provides a short explanation for why a number is or isn't prime.
     */
    private String getExplanation(int n, boolean prime) {
        if (n == 0 || n == 1) return n + " is not a prime number by definition. Prime numbers must be greater than 1.";
        if (prime) {
            return n + " is prime because it is only divisible by 1 and itself.";
        } else {
            // Find the first divisor for the explanation
            int firstFactor = 2;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    firstFactor = i;
                    break;
                }
            }
            return n + " is not prime because it has at least one divisor other than 1 and itself, such as " + firstFactor + ".";
        }
    }

    /**
     * Finds a specified number of primes greater than the given number.
     */
    private List<Integer> findNextPrimes(int n, int count) {
        List<Integer> primes = new ArrayList<>();
        int current = n + 1;
        while (primes.size() < count) {
            if (isPrime(current)) {
                primes.add(current);
            }
            current++;
        }
        return primes;
    }
}
