				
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

				