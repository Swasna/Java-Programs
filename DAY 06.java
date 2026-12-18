wrapper class la string use panni addition:
------------------------------------------
import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter a : ");
        String a = sc.next();
 
        System.out.print("Enter b : ");
        String b = sc.next();
 
        int Ans =Integer.parseInt(a)  + Integer.parseInt(b);
        System.out.println("Answer is : " + Ans);
 
        sc.close();
    }
}

output:

Enter a : 5
Enter b : 7
Answer is : 12


----------------------------------------------------------------------------------

import java.util.Scanner;

class Main {
    public static void main(String args[]) { // Step 1
        Scanner sc = new Scanner(System.in);
        System.out.println(Integer.sum(10, 20));
        System.out.println(Integer.max(10, 20));
        System.out.println(Integer.min(10, 20));
    }
}

output:


30
20
10

-------------------------------------------------------------------------------------

import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        int arr[][]={{1*1,1*2,1*3},{2*1,2*2,2*3},{3*1,3*2,3*3},{4*1,4*2,4*3}};

        System.out.println(arr[1][1]);
    }
}

output :

4

-----------------------------------------------------------------------------------------

import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        int arr[][][] = {
            {
                {1*1, 1*2, 1*3},
                {2*1, 2*2, 2*3},
                {3*1, 3*2, 3*3}
            },
            {
                {4*1, 4*2, 4*3},
                {5*1, 5*2, 5*3},
                {6*1, 6*2, 6*3},
                {7*1, 7*2, 7*3},
                {8*1, 8*2, 8*3}
            }
        };
        System.out.println(arr[1][1][1]); // Prints 5*2 -> 10
    }
}

OUTPUT:
10

----------------------------------------------------------------------------------------
				AUTOBOXING

class Main {
    public static void main(String args[]) {
        System.out.println("Auto boxing : ");

        int i = 20;
        Integer i1 = i; // Autoboxing
        System.out.println(i1);

        float f = 12.50f;
        Float f1 = f;   // Autoboxing
        System.out.println(f1);

        char c = 'N';
        Character c1 = c; // Autoboxing
        System.out.println(c1);
    }
}

OUTPUT:

Auto boxing :
20
12.5
N


=---------------------------------------------------------------------

				unboxing:

class Main {
    public static void main(String args[]) {
        System.out.println("Unboxing : ");

        Integer i1 = 20;
        int i = i1; // Unboxing
        System.out.println(i);

        Float f1 = 12.50f;
        float f = f1; // Unboxing
        System.out.println(f);

        Character c1 = 'N';
        char c = c1; // Unboxing
        System.out.println(c);
    }
}


OUTPUT:


Unboxing :
20
12.5
N


-----------------------------------------------------------------------------------------------

					NARROWING

class Main
{
    public static void main(String args[]) // args is an array object
    {
        int i = 0;
        long l = 0L;
        float f = 0.0f;
        double d = 0.0D;

        System.out.println("Narrowing");
        Float f1 = new Float("23.50"); // calling constructor
        i = f1.intValue();
        System.out.println(i);
    }
}


output :

Narrowing
23

------------------------------------------------------------------------------

			STORE A DOUBLE STRING TYPE INTO A LONG 

class Main
{
    public static void main(String args[]) // args is an array object
    {
        int i = 0;
        long l = 0L;
        float f = 0.0f;
        double d = 0.0D;
        Double d1 = new Double("23.501235"); // calling constructor
        l = d1.longValue();
        System.out.println(l);
    }
}

OUTPUT:

23

-----------------------------------------------------------------------------------
		WRapper class 

class Main {
    public static void main(String args[]) {
        Integer i1 = new Integer(100);
        Integer i2 = new Integer("100");

        Float f1 = new Float(100.50f);
        Float f2 = new Float("100.50");
        Float f3 = new Float(100.50d);

        Double d1 = new Double(100.50);
        Double d2 = new Double("100.50d");

        Character c1 = new Character('G');
        Character c22 = new Character("NGP"); //returns error

 
    }
}

OUTPUT :

Main.java:14: error: incompatible types: String cannot be converted to char
        Character c22 = new Character("NGP");
                                      ^


------------------------------------------------------------------------------------
class Main {
    public static void main(String args[]) {
        Integer i1 = new Integer(100);
        Integer i2 = new Integer("100");

        Float f1 = new Float(100.50f);
        Float f2 = new Float("100.50");
        Float f3 = new Float(100.50d);

        Double d1 = new Double(100.50);
        Double d2 = new Double("100.50d");

        Character c1 = new Character('N');
 
        Character c22 = new Character('G');

 
        System.out.println("Integers: " + i1 + ", " + i2);
        System.out.println("Floats: " + f1 + ", " + f2 + ", " + f3);
        System.out.println("Doubles: " + d1 + ", " + d2);
        System.out.println("Characters: " + c1 + ", " + c22);
    }
}

OUTPUT:
Integers: 100, 100
Floats: 100.5, 100.5, 100.5
Doubles: 100.5, 100.5
Characters: N, G

------------------------------------------------------------------------------------------------------

You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.

Increment the large integer by one and return the resulting array of digits.
Example 1:

Input: digits = [1,2,3]

Output: [1,2,4]

Explanation:

The array represents the integer 123. Incrementing by one gives 123 + 1 = 124. The last digit is less than 9, so only it changes.

class Solution {
    public int[] plusOne(int[] digits) {

        for (int i = digits.length - 1; i >= 0; i--) {

            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            digits[i] = 0;
        }

        int result[] = new int[digits.length + 1];
        result[0] = 1;

        return result;
    }
}

OUTPUT:

Input: digits = [1,2,3]

Output: [1,2,4]

---------------------------------------------------------------------------------
Exception Handling:

Types of Errors:

1. Compile

1. Missing semicolon.
2. Missing brackets in classes or methods.
3. Missing double quotes in strings.
4. Use of undeclared variables.
5. Incompatible types in assignments/initialization.
6. Bad reference to objects.
7. Use of in place of ==operator.
8. An attempt to access a nonexisting file (FileNotFoundException).

2. Runtime

Sometimes a program may compile successfully creating the .clas file but may not run properly.
Such programs may produce wrong results due to wrong logic.
1. Dividing by zero(ArithmeticException).
2. Accessing an element that is out of bounds of an array (ArrayIndexOutOfBoundsException).
3. Trying to store a value an array of an incompatible class or type(ArrayStoreException).
4. Passing a parameter that is not a valid range or value for a method.
5. Converting invalid string to a number.*/

3. Logical :

1.age>120
2.avg>100

---------------------------------------------------------------------------------

				EXCEPTION HANDLING 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
 
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter No : ");
    int a = sc.nextInt();

    int c = a / 0; // Throws ArithmeticException at runtime
    System.out.println("Ans : " + c);
    System.out.println("Hello....");
    }
}

OUTPUT :

Enter No : 3
ERROR!
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Main.main(Main.java:11)


----------------------------------------------------------------------------------------------

				program 

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int a = sc.nextInt();
 
        try {
            int c = a / 0;
            System.out.println("Ans1 : " + c);
        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // information
            int c = a / 2; // solution
            System.out.println("Ans2 : " + c);
        }
 
        System.out.println("Hello....");
        sc.close();
    }
}
//stored in java lang package
//exception pre defined

OUTPUT :

Enter No : 4
/ by zero
Ans2 : 2
Hello....

------------------------------------------------------------------------------

class Main {
    public static void main(String[] args) {
 
        int invalid = 0, valid = 0, num;
        for (int i = 0; i < args.length; i++) {
            try {
                num = Integer.parseInt(args[i]);
                valid++;
            } catch (Exception ex) {
                invalid++;
                continue;
            }
        }
        System.out.println("Valid Numbers : " + valid);
        System.out.println("Invalid Numbers : " + invalid);
    }
}

OUTPUT :

Valid Numbers : 0
Invalid Numbers : 0

---------------------------------------------------------------------------------
 			1) without finally block


class Main {
    public static void main(String args[]) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;
            System.out.println("c is : " + c);
        } catch (ArithmeticException ex) {
            System.out.println("Divide by zeroooo error");
        }
        System.out.println("After Catch Block");
    }
}

OUTPUT :

Divide by zeroooo error
After Catch Block

2)
 
			WITH FINALLY BLOCK 

class Main
{
public static void main(String args[])
{
try
{
int a=10;
int b=0;
int c=a/b;
System.out.println("c is : " + c);
}
catch(ArithmeticException ex)
{
System.out.println("Divide by zeroooo error");
}
finally
{
System.out.println("After Catch Block");
}
}
 }

output :

Divide by zeroooo error
After Catch Block

----------------------------------------------------------------------------------
				THROWS
	// Example of user defined exception

class NGPException extends Exception {
    public NGPException(String msg) {
        super(msg);+
    }
}

class Main {
    public static void main(String args[]) {
        try {
            int age = 125;
            if (age >= 120) {
                throw new NGPException("Check over age");
            } else {
                System.out.println("Valid age: " + age);
            }
        } catch (NGPException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}

OUTPUT :

Caught Exception: Check over age

--------------------------------------------------------------
class NGPException extends Exception {
    public NGPException(String msg) {
        super(msg);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            int age = 24;
            if (age >= 120) {
                throw new NGPException("Check vote age ...");
            } else {
                System.out.println("Valid Age");
            }
        } catch (NGPException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

OUITPUT :

Valid Age

----------------------------------------------------------------

class Main
{
    public static void main(String args[])
    {
        char c='A';
        System.out.println(c-'0');
        c='a';
        System.out.println(c-'0');
        c=1;
        System.out.println(c-'0');
	c='A';
        System.out.println(c-'B');
        c='a';
        System.out.println(c-'c');
    }
}

OUTPUT :
17
49
-47
-1
-2

-----------------------------------------------------------------------------------------------

RULES OF FINALLY

If method returns a value and also has try, catch and finally blocks in it, then following two rules need to follow.
1) If finally block returns a value then try and catch blocks may or may not return a value.

2) If finally block does not return a value then both try and catch blocks must return a value.

-> If try-catch-finally blocks are returning a value according to above rules, then you should not keep any statements after finally block. Because they become unreachable and in Java.

-> finally block overrides any return values from try and catch blocks.

-------------------------------------------------------------------------------------------------

		Question:

Given two non-negative integers num1 and num2 represented as strings, return the sum of num1 and num2, also represented as a string.

You must not convert the input strings directly into integers.

Example 1:
Input: num1 = "11", num2 = "123"
Output: "134"


Example 2:
Input: num1 = "456", num2 = "77"
Output: "533"


Example 3:
Input: num1 = "0", num2 = "0"
Output: "0"


		ANSWER :

class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry != 0) {
            int d1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
            int d2 = (j >= 0) ? num2.charAt(j) - '0' : 0;

            int total = d1 + d2 + carry;
            result.append(total % 10);
            carry = total / 10;

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}
------------------------------------------------------------------------------------------------------------------------

			67. Add Binary(LEETCODE)
Medium
Topics
premium lock icon
Companies
Given two binary strings a and b, return their sum as a binary string.

 

Example 1:

Input: a = "11", b = "1"
Output: "100"
Example 2:

Input: a = "1010", b = "1011"
Output: "10101"
 

Constraints:

1 <= a.length, b.length <= 104
a and b consist only of '0' or '1' characters.
Each string does not contain leading zeros except for the zero itself.

ANSWER :

class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;

        while (i >= 0 || j >= 0 || carry == 1) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum % 2);
            carry = sum / 2;
        }

        return sb.reverse().toString();
    }
}
