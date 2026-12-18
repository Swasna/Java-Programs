AREA:

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
      System.out.println("enter Radius:");
      int r = sc.nextInt();
      float pi = 3.144f;
      float area = pi*r*r;
      System.out.println("Area is:"+area);
    }
}
  
OUTPUT :

enter Radius:
2
Area is:12.576

-----------------------------------------------------------------------------------

CALL BY REFERANCE 

class Swap {
    int a;
    int b;

    void method(Swap obj) { // Object reference passed by value
        int temp = obj.a;
        obj.a = obj.b;
        obj.b = temp;
    }
}

public class Main {
    public static void main(String args[]) { // Entry point
        Swap s = new Swap();
        s.a = 10;
        s.b = 5;

        s.method(s);

        System.out.println("a is : " + s.a);
        System.out.println("b is : " + s.b);
    }
}

OUTPUT :

a is : 5
b is : 10

---------------------------------------------------------------------------------------

CALL BY VALUE :

class Swap {
    void method(int a, int b) { // Parameterized method
        int temp = a;
        a = b;
        b = temp;
    }
}

public class Main {
    public static void main(String args[]) { // Entry point
        Swap s = new Swap();
        int a = 10;
        int b = 5;
        s.method(a, b);
        System.out.println("a is : " + a);
        System.out.println("b is : " + b);
    }
}

OUTPUT :

a is : 10
b is : 5

----------------------------------------------------------------------------------------------------

EMOJI 

class Main {
    public static void main(String[] args) {
        System.out.println("\uD83D\uDE00");
    }
}

OUTPUT :

THE EMOJI WILL APPEAR

--------------------------------------------------------------------------------------------------------

POWER:

class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1 / x;
            exp = -exp;
        }
        double res = 1;
        while (exp > 0) {
            if (exp % 2 == 1) {
                res = res * x;
            }
            x *= x;
            exp = exp / 2;
        }
        return res;
    }
}

class Main {
    public static void main(String args[]) {
        Solution S = new Solution();
        double res = S.myPow(2.10000, 3);
        System.out.println(res);
        res = S.myPow(2.00000, -2);
        System.out.println(res);
    }
}

OUTPUT:

9.261000000000001
0.25

---------------------------------------------------------------------------------------

PATTERN PROGRAMS :

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("enter number:");
        int no=sc.nextInt();

        for (int i=1;i<=no;i++)
            {
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(j+"");
                    }
                System.out.println();
            }
    }
}

output:
enter number:5
1
12
123
1234
12345

---------------------------------------------------------------

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("enter number:");
        int no=sc.nextInt();

        for (int i=1;i<=no;i++)
            {
                for (int j=1;j<=i;j++)
                    {
                    System.out.print("*");
                    }
                System.out.println();
            }
    }
}
output:
enter number:5
*
**
***
****
*****

-----------------------------------------------------------------------------------------------

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("enter number:");
        int no=sc.nextInt();

        for (int i=1;i<=no;i++)
            {
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(i+"");
                    }
                System.out.println();
            }
    }
}
output:
enter number:5
1
22
333
4444
55555
---------------------------------------------------------------------------------

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("enter number:");
        int no=sc.nextInt();
       int a=1;
      for (int i=no;i>1;i--)
            {
              for (int s=i;s<=no;s++)
                    {
                    System.out.print(" ");
                    }
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(j+" ");
                    }
                System.out.println();
            }
        for (int i=1;i<=no;i++)
            {
              for (int s=i;s<=no;s++)
                    {
                    System.out.print(" ");
                    }
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(j+" ");
                    }
                System.out.println();
}
 
    }
output:
enter number:5
 1 2 3 4 5 
  1 2 3 4 
   1 2 3 
    1 2 
     1 
    1 2 
   1 2 3 
  1 2 3 4 
 1 2 3 4 5 


--------------------------------------------------------------------------------------------------------


import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("enter number:");
        int no=sc.nextInt();
       int a=1;
      
        for (int i=1;i<=no;i++)
            {
              for (int s=i;s<=no;s++)
                    {
                    System.out.print(" ");
                    }
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(j+" ");
                    }
                System.out.println();
}
        for (int i=no;i>=1;i--)
            {
              for (int s=i;s<=no;s++)
                    {
                    System.out.print(" ");
                    }
                for (int j=1;j<=i;j++)
                    {
                    System.out.print(j+" ");
                    }
                System.out.println();
            }
    }
    }
output
enter number:5
     1 
    1 2 
   1 2 3 
  1 2 3 4 
 1 2 3 4 5 
 1 2 3 4 5 
  1 2 3 4 
   1 2 3 
    1 2 
     1 
-----------------------------------------------------------------------------------------
