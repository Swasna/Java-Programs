				INTERFACE
interface Calculation
{
    int salcal(int sal);
}

class Emp implements Calculation
{
    public int salcal(int sal)
    {
        return sal + (sal * 50 / 100);
    }
}

class Manager implements Calculation
{
    public int salcal(int sal)
    {
        return sal + (sal * 20 / 100);
    }
}

class Main
{
    public static void main(String[] args)
    {
        Calculation c;

        c = new Emp();
        System.out.println("Employee salary: " + c.salcal(10000));

        c = new Manager();
        System.out.println("Manager salary: " + c.salcal(10000));
    }
}
OUTPUT:
Employee salary: 15000
Manager salary: 12000
-----------------------------------------------------
class student
{
int rollnumber;
void getnumber(int n)
{
rollnumber=n;
}
void putnumber()
{
System.out.println("Roll Number : "+rollnumber);
}
}
class Test extends student
{
float part1,part2;
void getmarks(float m1,float m2)
{
part1=m1;
part2=m2;
}
void putmarks()
{
System.out.println("Mark obtained");
System.out.println("Part 1 = "+part1);
System.out.println("Part 2 = "+part2);
}
}
interface Sports
{
float sportwt=6.0F;
//void putwt();
}
class Result extends Test implements Sports
{
float total;
public void putwt()
{
System.out.println("Sport Wt = "+sportwt);
}
void display()
{
total=part1+part2+sportwt;
putnumber();
putmarks();
putwt();
System.out.println("Total Score = "+total);
}
}

class Interface2
{
public static void main(String  args[])
{
Result stu1=new Result();
stu1.getnumber(1234);
stu1.getmarks(27.5F,33.0F);
stu1.display();
}
}
OUTPUT:
Roll Number : 1234
Mark obtained
Part 1 = 27.5
Part 2 = 33.0
Sport Wt = 6.0
Total Score = 66.5
----------------------------------------------------------------

interface Addition
{
    int sum(int a,int b);
}

interface Subtraction
{
    int sub(int a,int b);
}

class Emp implements Addition, Subtraction
{
    public int sum(int a,int b)
    {
        return a+b;
    }

    public int sub(int a,int b)
    {
        return a-b;
    }
}

class Manager implements Addition, Subtraction
{
    public int sum(int a,int b)
    {
        return a+b+500;
    }

    public int sub(int a,int b)
    {
        return a-b-200;
    }
}

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp();

        System.out.println("Employee Addition = " + e.sum(100,50));
        System.out.println("Employee Subtraction = " + e.sub(100,50));

        Manager m = new Manager();

        System.out.println("Manager Addition = " + m.sum(100,50));
        System.out.println("Manager Subtraction = " + m.sub(100,50));
    }
}

OUTPUT:
Employee Addition = 150
Employee Subtraction = 50
Manager Addition = 650
Manager Subtraction = -150
----------------------------------------------------------

interface Addition
{
int sum(int a,int b);
}
interface Subtraction
{
int sub(int a,int b);
}
class Emp implements Addition, Subtraction
{
public int sum(int a,int b)
{
return a+b;
}
public int sub(int a,int b)
{
return a-b;
}
}
class Manager implements Addition, Subtraction
{
public int sum(int a,int b)
{
return a+b+500;
}
public int sub(int a,int b)
{
return a-b-200;
}
}
class Main
{
    public static void main(String args[])
    {
        Manager obj = new Manager();
        
        int additionResult = obj.sum(10, 5);
        int subtractionResult = obj.sub(10, 5);
        
        System.out.println("Sum result: " + additionResult);
        System.out.println("Sub result: " + subtractionResult);
    }
}
OUTPUT:
Sum result: 515
Sub result: -195
---------------------------------------------------------


import java.util.*;
public class Lambda5
{
    public static void main(String[] args) {
        List<String> list=new ArrayList<String>();
        list.add("Kala");
        list.add("Mala");
        list.add("Vimala");
        list.add("Nithya");
        list.add("Seetha");
        list.forEach(
            (names)->System.out.println(names)
        );
    }
}


OUTPUT:
Kala
Mala
Vimala
Nithya
Seetha
---------------------------------	
		FUNCTIONAL INTERFACE

interface StringConcate
{
public String con(String a,String b);
}
class MyClass1
{
void display()
{
StringConcate s=(s1,s2) -> s1+s2;
System.out.println("Ans : " + s.con("Hello...", "World"));
}
}
class MyClass2
{
void display()
{
StringConcate s=(s1,s2) -> "Mr."+s1+s2;
System.out.println("Ans : " + s.con("Hello...", "World"));
}
}
class Main
{
public static void main(String args[])
{
MyClass1 m1=new MyClass1();
MyClass2 m2=new MyClass2();
m1.display();
m2.display();
}
}

OUTPUT:
Ans : Hello...World
Ans : Mr.Hello...World
---------------------------------------------
		DEFAULT METHOD DECLARATION
	
interface Test
{
    void meth(); // method declaration
    default void meth1() // default method implementation
    {
        System.out.println("From default method");
    }
}

class Emp implements Test
{
    public void meth()
    {
        System.out.println("From interface method");
    }
}

class Main
{
    public static void main(String args[])
    {
        Test t;
        Emp e=new Emp();
        t=e;
        t.meth();
        t.meth1();
    }
}

OUTPUT:
From interface method
From default method
-------------------------------------------------------

			
			
