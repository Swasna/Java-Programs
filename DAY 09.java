Object instantiation, Heap vs Stack references, Instance vs Local variables, Garbage Collection basics.
Default vs Parameterized constructors, Constructor chaining (this()), Instance & Static initializer blocks
------------------------------------------------------------------------------------------------------
import java.util.*;

class Main {
    public static void main(String[] args) {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        names.add("Arun");
        names.add("Bala");
        names.add("Charan");
        names.add("Arun"); // Duplicate
        names.add("David");

        System.out.println(names);
        for(String s : names)
            System.out.print(s + " ");
    }
}

OUTPUT :

[Arun, Bala, Charan, David]
Arun Bala Charan David
-----------------------------------------------
	operator instantiation

 example:

class Main
{
    public static void main(String args[])
    {
        Emp e = new Emp(); // e - reference variable
        System.out.println(e);

        Emp e1 = new Emp(); // Added 'Emp' type declaration
        System.out.println(e1);
    }
}
class Emp
{

}

output:

Emp@2bea5ab4
Emp@3d8314f0
----------------------------------------------------------------------------------
 

FEATURE		   STACK MEMORY	        	HEAP MEMORY

STORES			Local variables,		Objects, instance variables
			method calls

ACCESS			Only current thread		Shared among all threads

SPEED			Fast				Slower

SIZE			Smaller				Larger

LIFE			Ends when method ends		Exists until GC removes it
------------------------------------------------------------------------------------------
 class Emp {
    int empno = 1001;
    String ename = "XYZ";
}

class Main {
    public static void main(String args[]) {
        Emp e = new Emp();
        System.out.println(e);
        System.out.println(e.empno);
        System.out.println(e.ename);
        System.out.println(e);
        System.out.println(new Emp().empno);
        System.out.println(new Emp().ename);
        System.out.println(new Emp());
        System.out.println(new Emp());
    }
}
output:
Emp@2a139a55
1001
XYZ
Emp@2a139a55
1001
XYZ
Emp@15db9742
Emp@6d06d69c
 
-------------------------------------------------------------------------------
	constructor

class Emp {
    int empno;//instance variable
    String ename;//instance variable
    public Emp() {//default constructor
        System.out.println("From Default constructor");
    }

    // Parameterized constructor
    public Emp(int empno, String ename)//parameterized constructor
    {
        this.empno = empno;
        this.ename = ename;
    }
}

class Main {
    public static void main(String args[]) {
        Emp e1 = new Emp();
        Emp e2 = new Emp(101, "Alice");
        System.out.println(e2.empno + " " + e2.ename);
    }
}
output:

From Default constructor
101 Alice
------------------------------------------------------------------------------------
 In c lang - auto, static, extern, register
 > storage classes based on memory.
 > can use to any datatype
---------------------------------------------------------------------------
       static
> java supports only static
> we can use static before a variable, a method, a class and before a block
> static allows to retain a value or method throughout the program.

--------------------------------------------------------------------------------

class Main {
    static int i = 100;

    static void meth() { // user static method
        System.out.println("i is : " + i);
    }

    static {
        System.out.println("Static block");
    }

    public static void main(String args[]) { // predefined static method
        meth();
    }
}
output:
 
Static block
i is : 100
------------------------------------------------------------------------------
Why do we use static in the main method?

Java program execute aagumbothu, JVM main method ah call pannum. Main method ah call panna JVM ku object create panna thevai irukka koodathu. So static use pannrom.
-------------------------------------------------------------------------------

class Main {
 
    public static void main(String args[]) { // predefined static method
       int i=100;
        System.out.println("default i is : " + i);
    }

}

output:
default i is : 100
---------------------------------------------------------
  for int:
class Main {
    static int i;

    public static void main(String args[]) { // predefined static int i=100;
        System.out.println("default i is : " + i);
    }

}

output:
default i is : 0
------------------------------------------------------------
class Main {
    static char i;

    public static void main(String args[]) { // predefined static int i=100;
        System.out.println("default i is : " + i);
    }

}

output:
default i is :
------------------------------------------------------------
for float:

class Main {
    static float i;

    public static void main(String args[]) { // predefined static int i=100;
        System.out.println("default i is : " + i);
    }

}

output:
default i is :0.0

-------------------------------------------------------------------
class Emp {
    String ename;
    int eno;

    public Emp() {
        this(1001, "ABC");
        System.out.println("From default constructor");
    }

    public Emp(int eno, String ename) {
        this(200000);
        this.eno = eno;
        this.ename = ename;
    }

    public Emp(int sal) {
        System.out.println("Emp No : " + eno);
        System.out.println("Emp Name : " + ename);
        System.out.println("Sal : " + sal);
    }
}

public class Main {
    public static void main(String[] args) {
        Emp e = new Emp();
    }
}
output:

Emp No : 0
Emp Name : null
Sal : 200000
From default constructor

---------------------------------------------------------------------------
constructor :import java.util.*;

class ATM {
    static int p;
    static ATM d;
    static int n, P = 0;

    public ATM() {
        System.out.print("Welcome Ur Name .... ");
    }

    public ATM(int p) {
        ATM.p = p;
    }

    public ATM(int Amt, char T) {
        if (T == 'W') {
            if (Amt > ATM.p) {
                System.out.println("Insufficient Balance!");
            } else {
                ATM.p = ATM.p - Amt;
                System.out.println("You have Withdrawn : " + Amt + " Rs/-");
            }
        } else if (T == 'D') {
            ATM.p = ATM.p + Amt;
            System.out.println("You have Deposited: " + Amt + " Rs/-");
        }
    }

    public ATM(char T) {
        System.out.println("Balance Amount is : " + ATM.p);
    }

    static void options(Scanner sc) {
        while (true) {
            System.out.println("\n\t Select One Option : \n\t 1. Deposit \n\t 2. Withdraw  \n\t 3. Balance \n\t 4. Quit");
            n = sc.nextInt();

            if (n == 1) {
                System.out.print("\nEnter Amount to Deposit  :  ");
                P = sc.nextInt();
                d = new ATM(P, 'D');
            } else if (n == 2) {
                System.out.print("\nEnter Amount to Withdraw : ");
                P = sc.nextInt();
                d = new ATM(P, 'W');
            } else if (n == 3) {
                d = new ATM('B');
            } else if (n == 4) {
                System.out.println("Thank you!");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        d = new ATM();

        System.out.print("\nEnter Principle Amount  : ");
        P = sc.nextInt();
        d = new ATM(P);

        options(sc);
        sc.close();
    }
}
 
output:

Welcome Ur Name ....
Enter Principle Amount  : 678090

	 Select One Option :
	 1. Deposit
	 2. Withdraw
	 3. Balance
	 4. Quit
2

Enter Amount to Withdraw : 3456
You have Withdrawn : 3456 Rs/-

	 Select One Option :
	 1. Deposit
	 2. Withdraw
	 3. Balance
	 4. Quit
3
Balance Amount is : 674634

	 Select One Option :
	 1. Deposit
	 2. Withdraw
	 3. Balance
	 4. Quit
1

Enter Amount to Deposit  :  23456
You have Deposited: 23456 Rs/-

	 Select One Option :
	 1. Deposit
	 2. Withdraw
	 3. Balance
	 4. Quit
3
Balance Amount is : 698090

	 Select One Option :
	 1. Deposit
	 2. Withdraw
	 3. Balance
	 4. Quit
4
Thank you!
---------------------------------------------------------------------------------
class Emp {
    String ename;
    int sal;

    // Two-parameter constructor
    public Emp(String ename, int sal) {
        this.ename = ename;
        this.sal = sal;
    }

    // Copy constructor (object as parameter)
    public Emp(Emp obj) {
        ename = "Mr. " + obj.ename;
        sal = obj.sal + 5000;
    }

    void showData() {
        System.out.println("Emp Name :" + ename);
        System.out.println("Salary :" + sal);
    }
}

public class Main {
    public static void main(String[] args) {
        Emp e1 = new Emp("ABC", 150000);
        e1.showData();

        Emp e2 = new Emp(e1);
        e2.showData();
    }
}
output:

Emp Name :ABC
Salary :150000
Emp Name :Mr. ABC
Salary :155000
--------------------------------------------------------------------------------------
