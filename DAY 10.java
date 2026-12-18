				NORMAL CLASS

class Emp {
    void display() {
        System.out.println("From method");
    }
}

class Main {
    public static void main(String args[]) {
        Emp e = new Emp();
        e.display();
    }
}

OUTPUT:
From method

-----------------------------------------------------
				ABSTRACT CLASS
abstract class Emp {
    void display() {
        System.out.println("From method");
    }
}
                                                 // in abstract class we cannot create object we can inherits
                                                    them
class Manger extends Emp{}
class Main{


    public static void main(String args[]) {
        Emp e = new Manger();
        e.display();
    }
}

OUTPUT:
From method

-------------------------------------------------------
    				FINAL CLASS

final class Emp {
    void display() {
        System.out.println("From method");
    }
}

class Manger {}
class Main{


    public static void main(String args[]) {
        Emp e = new Emp();
        e.display();
    }
}

OUTPUT:

final class Emp {
    void display() {
        System.out.println("From method");
    }
}

class Manger {}
class Main{


    public static void main(String args[]) {
        Emp e = new Emp();
        e.display();
    }
}

838 ms
From method
--------------------------------------------------------
				SINGLETON CLASS

class Emp
{
    private static Emp e = new Emp(); // creating reference
    public static Emp getReference() // Emp is a return type - it can return a object / reference va[lue]
    {
        System.out.println("Reference : " + e);
        return e;
    }
    public static void method(String dept)
    {
        System.out.println(" Method for singleton - Dept : " + dept);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Emp e = Emp.getReference();
        e.method("Sales Dept");

         Emp e1 = Emp.getReference();
        e1.method("purchase  Dept");
    }
}

OUTPUT:
Reference : Emp@1dbd16a6
 Method for singleton - Dept : Sales Dept
Reference : Emp@1dbd16a6
 Method for singleton - Dept : purchase  Dept

---------------------------------------------------------
			ANONYMOUS CLASS
class Emp
{
    void method()
    {
        System.out.println(" From Anonymous class");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        new Emp().method(); // No need to create reference variable. but can use only once.
    }
}

OUTPUT:
From Anonymous class
----------------------------------------
			NESTED CLASS
	
class Dept // Nested class - Dept - Outer class
{
    private class Stu // Inner class
    {
        public void print()
        {
            System.out.println("Student details");
        }
    }
    void display_stu()
    {
        Stu s = new Stu();
        s.print();
    }
}

public class Main
{
    public static void main(String args[]) {
        Dept d = new Dept();
        d.display_stu();
    }
}
OUTPUT:
Student details
---------------------------------------------------
   		STATIC CLASS

	
class Dept {

    private static String msg = "Static msg";
    private String msg1 = "Non Static and Static msg";

    public static class Manager {

        public void printMessage() {
            System.out.println(msg + " from Manager");
        }
    }

    public class Emp {

        public void display() {
            System.out.println(msg + " from Emp");
            System.out.println(msg1 + " from Emp");
        }
    }
}

class Main {
    public static void main(String args[]) {

        Dept.Manager m = new Dept.Manager();
        m.printMessage();

        Dept d = new Dept();
        Dept.Emp e = d.new Emp();
        e.display();
    }
}

OUTPUT:
Static msg from Manger
Static msg from Emp
Non Static and Static msg from Emp
-------------------------------------------------------
			ACCESS SPECIFIRES(ALL ARE IN SAME CLASS)
class A
{
    int def1 = 100;
    private int pri1 = 100;
    protected int pro1 = 100;
    public int pub1 = 100;

    void displayA()
    {
        System.out.println("Default : " + def1);
        System.out.println("Private : " + pri1);
        System.out.println("Protected : " + pro1);
        System.out.println("Public : " + pub1);
    }
}

class Main
{
    public static void main(String args[])
    {
        A a = new A();
        a.displayA();
    }
}
 OUTPUT:
Default : 100
Private : 100
Protected : 100
Public : 100
-----------------------------------------------------------
			access specifiers(SAME PACKAGE NON SUBCLASS)

class A
{
    int def1 = 100;
    private int pri1 = 100;
    protected int pro1 = 100;
    public int pub1 = 100;

    void displayA()
    {
        System.out.println("Default : " + def1);
        System.out.println("Private : " + pri1);
        System.out.println("Protected : " + pro1);
        System.out.println("Public : " + pub1);
    }
}
class C{
  void displayC()
    {
      A obja = new A();//NON SUBCLASS
        System.out.println("Default : " +obja. def1);
        //System.out.println("Private : " +obja. pri1);
        System.out.println("Protected : " +obja. pro1);
        System.out.println("Public : " + obja.pub1);
    }
}
class B {
    void displayB() {
        A obja = new A();

        System.out.println("Default : " + obja.def1);
        // System.out.println("Private : " + obja.pri1);
        System.out.println("Protected : " + obja.pro1);
        System.out.println("Public : " + obja.pub1);
    }
}

class Main
{
    public static void main(String args[])
    {
        A a = new A();
        a.displayA();
         B b= new B();
        b.displayB();
         C c= new C();
        c.displayC();
    }
}
OUTPUT:

Default : 100
Private : 100
Protected : 100
Public : 100
Default : 100
Protected : 100
Public : 100
Default : 100
Protected : 100
Public : 100
---------------------------------
			GETTER AND SETTER

class Student {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

class Main {
    public static void main(String args[]) {
        Student s = new Student();
        s.setName("Rohit");
        s.setAge(19);
        System.out.println("Name is : " + s.getName());
        System.out.println("Age is : " + s.getAge());
    }
}

OUTPUT:
Name is : Rohit
Age is : 19
-------------------------------------------

import java.util.Scanner;

class Student {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
       System.out.println("Enter number of students:");
        int n = sc.nextInt();
         Student s[] = new Student[n];

        for (int i = 0; i < n; i++) {
        s[i] = new Student();
        System.out.println("Enter student name:");
        String name = sc.next();
        System.out.println("Enter student age:");
        int age = sc.nextInt();

         s[i].setName(name);
         s[i].setAge(age);
        }
         System.out.println("\nStudent Details:");

        for (int i = 0; i < n; i++) {
          System.out.println("Name is : " + s[i].getName());
         System.out.println("Age is : " + s[i].getAge());
        }
        sc.close();
    }
}

OUTPUT:
Enter number of students:
2
Enter student name:
swas
Enter student age:
19
Enter student name:
ravi
Enter student age:
16

Student Details:
Name is : swas
Age is : 19
Name is : ravi
Age is : 16
--------------------------------------------------------
						ROMAN TO INTEGER 
import java.util.Scanner;


public class RomanNumbers

{

public static void main(String[] args)

{

String[] romanSymbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

int[] digi = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

Scanner sc = new Scanner(System.in);


System.out.println("Enter The Number Between 1 and 3999");


int No = sc.nextInt();

int CNo = No;

String roman = "";


if (No >= 1 && No <= 3999)

{

for (int i = 0; i < 13; i++)

{

while(No >= digi[i])

{

No = No - digi[i];

roman = roman + romanSymbols[i];

}

}


System.out.println("Roman Equivalent Of "+CNo+" is : "+roman);

}

else

{

System.out.println("Invalid Number");

}

}

}

OUTPUT:
Enter The Number Between 1 and 3999
89
Roman Equivalent Of 89 is : LXXXIX




	
	

	
