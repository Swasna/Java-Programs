				STREAMS

class Main
{
public static void main(String args[])
{
int arr[]={10,20,30,40,50};
Arrays.stream(arr).forEach(System.out::println);
}
}

OUTPUT:
10
20
30
40
50
---------------------------------------------
			// Generate Numbers dynamically


import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - packages , IntStream - predefined class

class Main
{
    public static void main(String args[])
    {
        int arr[] = IntStream.range(1, 50).toArray();
        System.out.println(Arrays.toString(arr));
    }

OUTPUT:
[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49]

-------------------------------------------------
		TO FIND EVEN NUMBERS IN STREAM

import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
    public static void main(String args[])
    {
        int arr[]=IntStream.range(1,50).toArray();
        int res[]=Arrays.stream(arr).filter(n->n%2==0).toArray();
        System.out.println(Arrays.toString(res));

 
    }
}

OUTPUT:
[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48]
----------------------------------------------
   		  TO FING ODD NUMBERS IN STREAM

import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
    public static void main(String args[])
    {
        int arr[]=IntStream.range(1,50).toArray();
        int res[]=Arrays.stream(arr).filter(n->n%2==0).toArray();
        System.out.println(Arrays.toString(res));

        // For Odd Number
        Arrays.stream(arr).filter(n->n%2!=0).forEach(System.out::println);
    }
}
OUTPUT:
[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48]
1
3
5
7
9
11
13
15
17
19
21
23
25
27
29
31
33
35
37
39
41
43
45
47
49

--------------------------------------------------------------
			SUM IN STREAM
import java.util.Arrays;
import java.util.stream.IntStream;

class Main
{
public static void main(String args[])
{
System.out.println("Sum is : " + Arrays.stream(IntStream.range(1,10).toArray()).sum());
}

OUTPUT:
Sum is : 45

------------------------------------------------------------
			STREAM(SUM AND MAX)

class Main
{
    public static void main(String args[])
    {
        System.out.println("Sum is : " + Arrays.stream(IntStream.range(1,10).toArray()).sum());
        System.out.println("Max is : " + Arrays.stream(IntStream.range(1,50).toArray()).max().getAsInt());
    }
}

OUTPUT:
Sum is : 45
Max is : 49
--------------------------------------------------
			STREAM(MAP FUNCTION)
	
import java.util.Arrays;
import java.util.stream.IntStream;

class Main
{
public static void main(String args[])
{
int[] arr={2,3,4,5,6};
Arrays.stream(arr).map(n-> n*n).forEach(System.out::println);
}
}

OUTPUT:
4
9
16
25
36
-----------------------------------------------------------------
			DISTINCT NUMBERS(UNQUIE NUMBERS)

import java.util.Arrays;
import java.util.stream.IntStream;
class Main
{
public static void main(String args[])
{
int[] arr={10,20,30,10,50,10};
Arrays.stream(arr).distinct()
.forEach(e->System.out.print(e+" "));
}
}

OUTPUT:
10 20 30 50
------------------------------------------------------
			OOPS

Class Emp
{
    void display()
    {
        System.out.println("From method");
    }
}

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp();
        e.display();
    }
}
OUTPUT:
From Method
------------------------------------------------------
			EMPLOYEE DETAILS
	
class Emp // Emp - name of class
{
    int eno, sal; // instance variable
    String ename; // instance variable

    void input(int e, int s, String na)
    {
        eno = e;
        sal = s;
        ename = na;
    }

    void display()
    {
        System.out.println("Emp No : " + eno);
        System.out.println("Emp Sal : " + sal);
        System.out.println("Emp Name : " + ename);
    }
}

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp(); // new operator keyword create an instance
        e.input(4001, 200000, "ARULNEETHI");
        e.display();
    }
}

OUTPUT:
Emp No : 4001
Emp Sal : 200000
Emp Name : ARULNEETHI
-----------------------------------------------------
			GETING FROM USER EMPLOYEE DETAILS

import java.util.Scanner;

class Emp
{
    int eno;
    double sal;
    String ename;

    void input(int e, double s, String na)
    {
        eno = e;
        sal = s;
        ename = na;
    }

    void display()
    {
        System.out.println("Emp No : " + eno);
        System.out.println("Emp Sal : " + sal);
        System.out.println("Emp Name : " + ename);
    }
}

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No : ");
        int no = sc.nextInt();
        sc.nextLine();

        Emp e[] = new Emp[no];

        for(int i = 0; i < no; i++)
        {
            e[i] = new Emp();

            System.out.print("Enter Emp No : ");
            int eno = sc.nextInt();

            System.out.print("Enter Salary : ");
            double s = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Name : ");
            String na = sc.nextLine();

            e[i].input(eno, s, na);
            e[i].display();
        }

        sc.close();
    }
}

OUTPUT:
Enter No : 1
Enter Emp No : 123
Enter Salary : 240988
Enter Name : ravi
Emp No : 123
Emp Sal : 240988.0
Emp Name : ravi
------------------------------------------------------------
	
