package JAVA_IMP.Finals.Fundamentals;
import java.util.Scanner;

import Questions.greatest;

public class Main1 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // 1. Write a program to demonstrate data type overflow (e.g., assigning a value beyond Byte.MAX_VALUE to a byte).

        // 2. Swap two numbers using arithmetic operators without introducing a third variable.

        // int num1 = 10, num2 = 20;
        // num1 = num1 + num2;
        // num2 = num1 - num2;
        // num1 = num1 - num2;
        // System.out.println("num1 : " + num1 + " & num2 : " + num2);

        // 3. Swap two numbers using the bitwise XOR (^) operator.
        // 4. Check whether a given integer is even or odd using only the bitwise AND (&) operator.
        // 5. Multiply an integer by 8 and divide an integer by 4 using bitwise shift operators.
        // 6. Evaluate expressions demonstrating operator precedence and short-circuit evaluation with logical operators (&&, ||).
        // 7. Convert an explicit integer value into binary, octal, and hexadecimal strings using core Java logic (without Integer.toHexString/toBinaryString).
        // 8. Calculate simple interest and compound interest taking inputs via Scanner.

        // 9. Calculate the sum of all digits of an integer taken from user input.

        // int num = scanner.nextInt();
        // int digit = 0, sum = 0;

        // while(num > 0)
        // {
        //     digit = num % 10; // digit ko use krke sum me add krte jao jab tk num > 0 hai
        //     sum += digit;
        //     num /= 10;
        // }

        // System.out.println(sum);

        // 10. Extract and print the first and last digit of an integer without converting it to a string.

        int num = 10094;
        int firstDigit = 0;

        num = Math.abs(num);

        int lastDigit = num % 10;

        while(num > 0)
        {
            num = num / 10;
        }
        

        System.out.println("first digit: " + firstDigit + " & lastdigit: " + lastDigit);












        // **************************************************************************************************************************








        // IF - ELSE


        // 11. Determine whether a given year is a leap year according to Gregorian calendar rules.




        // 12. Find the largest among three numbers using nested if-else statements.

        int num1 = 100, num2 = 43, num3 = 194;

        if(num1 > num2)
        {
            if(num1>num3)
            {
                System.out.println("greatest num : " + num1);
            }
            else if(num1 < num3 && num2 < num3)
            {
                System.out.println("greatest num: " + num3);
            }
        }
        else if()
        {

        }
        // 13. Find the second largest of three distinct integers using nested conditionals.
        // 14. Check if an inputted character is a vowel, consonant, digit, or special character using if-else.
        // 15. Implement a menu-driven arithmetic calculator using the enhanced switch statement.
        // 16. Determine the number of days in a month given the month number (1-12) and year using a switch statement.
        // 17. Validate whether a triangle is valid, equilateral, isosceles, or scalene based on three side lengths.
        // 18. Calculate a tiered income tax bill based on dynamic salary slabs using ladder if-else.
        // 19. Convert a numeric percentage mark into a letter grade (O, A, B, C, F) using switch.
        // 20. Check if a quadratic equation has real, equal, or complex roots and display the roots.




        // **************************************************************************************************************************

        // LOOPS

        // 21. Print all natural numbers from N down to 1 using a while loop.
        // 22. Find the sum of all even numbers from 1 to N using a for loop.
        // 23. Calculate the factorial of a given number without using recursion.
        // 24. Generate the Fibonacci series up to N terms.
        // 25. Reverse a given integer and check if the number is a Palindrome.
        // 26. Check whether a given integer is an Armstrong number (for arbitrary digit length N).
        // 27. Print all Armstrong numbers falling within a range [1, 1000].
        // 28. Check whether an inputted number is a Prime number.
        // 29. Print all prime numbers between two given numbers L and R.
        // 30. Check if a number is a Perfect number (sum of proper divisors equals the number).
        // 31. Check if a number is a Strong/Krishnamurthy number (sum of factorials of digits equals the number).
        // 32. Find the Greatest Common Divisor (GCD) of two numbers using the Euclidean algorithm loop.
        // 33. Find the Least Common Multiple (LCM) of two numbers using their GCD.
        // 34. Print a right-angled numbered pyramid pattern (e.g., row 1: 1; row 2: 1 2; etc.).
        // 35. Print Pascal's Triangle up to N rows using nested loops.
        // 36. Print a hollow diamond pattern using stars (*) with dimension N.
        // 37. Write a method to test whether an integer is prime; call it from main() to count primes in an array.
        // 38. Demonstrate that Java is strictly Pass-by-Value when passing primitive types and object references.
        // 39. Write an overloaded method `calculateArea` that computes the area of a circle, rectangle, and triangle.
        // 40. Write a recursive method to calculate the power of a base number: power(base, exp).


        scanner.close();
    }
}
