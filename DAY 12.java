				
				METHOD OVERLOADING

// Method Overloading
class Emp
{
    String name;
    int sal, regno;

    public void display()
    {
        System.out.println("From default function");
    }

    public void display(String name)
    {
        this.name = name;
    }

    public void display(int regno, int sal)
    {
        this.regno = regno;
        this.sal = sal;
        System.out.println("Reg no : " + this.regno);
        System.out.println("Name : " + this.name);
        System.out.println("Salary : " + this.sal);
    }
}

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp();
        e.display();
        e.display("ABC");
        e.display(1001, 200000);
    }
}

/*
Method signature - Method name, no of parameter, types of parameter.
If a class has more than method in same name, its called method overloading.
*/

OUTPUT:
From default function
Reg no : 1001
Name : ABC
Salary : 200000
--------------------------------------------------------
			STATIC FUNCTION OVERLOADING

class Emp
{
     static String name;
     static int sal, regno;

    static void display()
    {
        System.out.println("From default function");
    }

    static void display(String name)
    {
        Emp.name=name;
    }

    static void display(int regno, int sal)
    {
        Emp.regno = regno;
        Emp.sal = sal;
        System.out.println("Reg no : " + regno);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + sal);
    }
}

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp();
        e.display();
        e.display("ABC");
        e.display(1001, 200000);
    }
}
OUTPUT:


    static void display(String name)
    {
        Emp.name=name;
    }

    static void display(int regno, int sal)
    {
        Emp.regno = regno;
        Emp.sal = sal;

1.0s
From default function
Reg no : 1001
Name : ABC
Salary : 200000
--------------------------------------------
			CONSTRUCTOR OVERLOADING

class Emp {

    String name;
    int sal, regno;

    // Default constructor
    public Emp() {
        System.out.println("From default constructor");
    }

    // Parameterized constructor 1
    public Emp(String name) {
        this.name = name;
        System.out.println("Name : " + name);
    }

    // Parameterized constructor 2
    public Emp(int regno, int sal) {
        this.regno = regno;
        this.sal = sal;

        System.out.println("Reg no : " + regno);
        System.out.println("Salary : " + sal);
    }
}

class Main {
    public static void main(String args[]) {

        Emp e1 = new Emp();

        Emp e2 = new Emp("ABC");

        Emp e3 = new Emp(1001, 200000);
    }
}
OUTPUT:
From default constructor
Name : ABC
Reg no : 1001
Salary : 200000
--------------------------------------------------
		METHOD OVERRIDING		

class Emp
{
  String Empname;
  void display()
  {
    this.Empname="Mr." + Empname;
  }
}
class Manager extends Emp
{
  String Manname;
  @Override
  void display()
  {
    System.out.println("Employee name : " + Empname);
    System.out.println("Manager Name : " + Manname);
  }
}

class main{
  public static void main(String[] args){
    Manager m = new Manager();
    m.Empname = "Arun";
    m.Manname = "XYZ";
    m.display();
  }
}
output:
Employee name :Arun
Manager Name :XYZ
-------------------------------------------------------
lass Emp
{
    public Emp()
    {
        System.out.println("From base class constructor");
    }
}
class Manager extends Emp
{
    public Manager()
    {
        System.out.println("Sub class Constructor");
    }
}
class Main
{
    public static void main(String args[])
    {
        Manager m = new Manager();
    }
}
OUTPUT:
From base class constructor
Sub class Constructor
----------------------------------------------
class Emp
{
String name;
    public Emp(String name)
    {
this.name=name;

    }
}
class Manager extends Emp
{
    String mname;
    public Manager(String ename, String mname)
    {
        super(ename);
        this.mname=mname;
        System.out.println("Emp Name : " + name);
        System.out.println("Manager Name : " + mname);
    }
}

class Main
{
    public static void main(String args[])
    {
        Manager m = new Manager("ABC","XYZ");
    }
}

OUTPUT:
Emp Name : ABC
Manager Name : XYZ
------------------------------------------
class A { int i, j; }
class B { int i, j; }
class C extends A { int k; }
class D extends A { int k; }

class Main {
    public static void main(String args[]) {
        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();

        if (a instanceof A)
            System.out.println("a is instance of A");
        if (b instanceof B)
            System.out.println("b is instance of B");
        if (c instanceof C)
            System.out.println("c is instance of C");
        if (c instanceof A)
            System.out.println("c can be cast to A");
        if (a instanceof C) {
            System.out.println("a can be cast to C");
        } else {
            System.out.println("a can not be cast to C");
        }
        System.out.println();
    }
OUTPUT:
a is instance of A
b is instance of B
c is instance of C
c can be cast to A
a can not be cast to C
----------------------------------------------
			toString() METHOD
class Test
{
public String toString()
{
String s="This is from Test classsss";
return s;
}
}
class Main {
public static void main(String args[]) {
Test t=new Test();
System.out.println(t);
}
}

OUTPUT:
This is from Test classsss
--------------------------------------------	
class Main {
    public static void main(String args[]) {
        int arr1[] = {10, 20, 30, 40, 50};
        int arr2[] = arr1;
        int arr3[] = arr1.clone();

        System.out.println("Ref of arr1 : " + arr1);
        System.out.println("Ref of arr2 : " + arr2);
        System.out.println("Ref of arr3 : " + arr3);

        System.out.println("");
        for (int i1 : arr1)
            System.out.print("  " + i1);

        System.out.println("");
        for (int i2 : arr2)
            System.out.print("  " + i2);

        System.out.println("");
        for (int i3 : arr3)
            System.out.print("  " + i3);
    }
}
OUTPUT:

            System.out.print("  " + i3);
    }
}

1.0s
Ref of arr1 : [I@2b2fa4f7
Ref of arr2 : [I@2b2fa4f7
Ref of arr3 : [I@7ad041f3

  10  20  30  40  50
  10  20  30  40  50
  10  20  30  40  50
--------------------------------------------
class Main {
  public static void main(String args[]) {
    int arr1[]={10,20,30,40,50};
    int hold[]={100,90,80,70,60,50,40,30,20,10};

    System.arraycopy(arr1,0,hold,0,arr1.length-1);

    System.out.println("");
    for(int i:hold)
      System.out.print(" " + i);
  }
}
OUTPUT:
 10 20 30 40 60 50 40 30 20 10
-----------------------------
  			System.arraycopy
class Main {
    public static void main(String args[]) {
        int arr1[] = {10, 20, 30, 40, 50};
        int hold[] = {100, 90, 80, 70, 60, 50, 40, 30, 20, 10};
        //System.arraycopy(source array, source array index, target array,
        // target array index , number of element
        System.arraycopy(arr1, 0, hold, 0, arr1.length);

        System.out.println("");
        for (int i : hold) {
            System.out.print(" " + i);
        }
    }
}
OUTPUT:
 10 20 30 40 50 50 40 30 20 10
-------------------------------------
  			System.arraycopy
class Main {
    public static void main(String args[]) {
        int arr1[] = {10, 20, 30, 40, 50};
        int hold[] = {100, 90, 80, 70, 60, 50, 40, 30, 20, 10};
        System.arraycopy(arr1, 0, hold, 5, arr1.length);

        System.out.println("");
        for (int i : hold) {
            System.out.print(" " + i);
        }
    }
}
OUTPUT:
 100 90 80 70 60 10 20 30 40 50
------------------------------------

			
				