ASCII PROGRAMS

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the character: ");
      int n = sc.next().charAt(0);

        if (n >= 'A' && n <= 'Z') {
            System.out.println("capital letter");
        } else if (n >= 'a' && n <= 'z') {
            System.out.println("small letter");
        } else if (n >= 0  && n <= 9) {
            System.out.println("numeric");
        } else {
            System.out.println("symbol");
        }
      
      
      sc.close();
        }
}

OUTPUT :
enter the character: a
small letter

-------------------------------------------------------------------------------------

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the character: ");
      char ch = sc.next().charAt(0);
      int a = ch;
      System.out.println(ch+ " ascii is " +a);
      sc.close();
        }
}

output :

enter the character: g
g ascii is 103

------------------------------------------------------------------------------------------

Data Types 
------------------
In Java, the data types can be categorized into two main groups: Primitive Data Types and Reference Data Types.

Primitive Data Types:
---------------------------------
byte:  Range: -128 to 127. Size - 1 byte. Default value is 0.
short: Range: -32,768 to 32,767. Size - 2 bytes. Default value is 0.
int:  Range: -2^31 to 2^31 (-2,147,483,648 to 2,147,483,647). Size - 4 bytes [214 crore, 74 83 thousand 6 hundred and 47]. Default value is 0.
long: Range: -2^63 to 2^63 (-9,223,372,036,854,775,808 to 9,223,372,036,854,775,807)  . Size 8 bytes . Default value is 0L.
                       [Nine quintillion two hundred twenty-three quadrillion three hundred seventy-two trillion thirty-six billion eight hundred fifty-four million seven hundred seventy-five thousand eight hundred seven.]
float:  It typically provides around 6-7 decimal digits of precision Example: 3.14f. Size - 4 bytes. Default value is 0.0f.
double: It typically provides around 15 decimal digits of precision. Example: 3.14. Size - 8 bytes. Default value is 0.0d.
char: 16-bit Unicode character. Size - 2 bytes.  Default value is '\u0000' (represents the null character).
boolean: Represents true or false. Not precisely defined, but it's commonly considered to be implementation-dependent. Default value is false.

Reference Data Types: [non-primitive]
------------------------------------ 
Class Types: Custom-defined data types using classes.
Array Types: Arrays that can hold multiple values of the same type.
Interface Types: Interface references.
Enum Types: Enumeration types introduced in Java 5, used to define collections of constants. 
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

ELIF

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System .in);
        System.out.println("enter the number : ");
        int no = sc.nextInt();
        {
        if (no>=0 && no<10){
            System.out.println("single digit");}
        else if (no>=10 && no<100){
            System.out.println("double digit");}
        else if (no>=100 && no<1000){
            System.out.println("triple digit");}
        else if(no>=1000 && no<10000){
            System.out.println("four digit");}
        else {
            System.out.println("out of range ");
        }
        sc.close();
            
        }
    }
}

output:

enter the number : 
2000
four digit

--------------------------------------------------------------------------------------
LIMIT VALUE:

import java .util.Scanner;
class Main {
    public static void main(String[] args) {
        int max=Integer.MAX_VALUE;
        int min=Integer.MIN_VALUE;
        System.out.println("range of upper limt :"+max);
        System.out.println("range of lower limt :"+min);
    }
}

OUTPUT:

range of upper limt :2147483647
range of lower limt :-2147483648

-----------------------------------------------------------------------------------------
LOOPING:

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the num 1 : ");
        int a = sc.nextInt();

        for (int i = 0; i <= a; i++) {
            System.out.println(i + ",");
        }

        sc.close();
    }
}

OUTPUT:
enter the num 1 : 10
0,
1,
2,
3,
4,
5,
6,
7,
8,
9,
10,

----------------------------------------------------------------------------------------------

MULTIPLICATION TABLE :

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the num 1 : ");
        int num = sc.nextInt();
        System.out.print("enter the table : ");
        int table = sc.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.println(i+ "*" +  table+ "=" + (i* table ));
        }

        sc.close();
    }
}

OUTPUT:

enter the num 1 : 6
enter the table : 7
0*7=0
1*7=7
2*7=14
3*7=21
4*7=28
5*7=35
6*7=42

-----------------------------------------------------------
TERNARY OPERATOR l:

import java.util.Scanner;

class Main {

  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("enter the num 1 : ");
    int a = sc.nextInt();
    System.out.print("enter the num 2  : ");
    int b = sc.nextInt();
    System.out.print("enter the num 3 : ");
    int c = sc.nextInt();
    String ans =a>b?(a>c?"a is bigger":"c is bigger" ):(b>c?"b is bigger":"c is bigger");
    System.out.println(" answer :"+ans);
      sc.close();
        }
}

OUTPUT :

enter the num 1 : 5
enter the num 2  : 8
enter the num 3 : 100
 answer :c is bigger
------------------------------------------------------------------------------------------

import java.util.Scanner;

class Main {

  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("enter the num 1 : ");
    int a = sc.nextInt();
    System.out.print("enter the num 2  : ");
    int b = sc.nextInt();
    String ans =a>b?"a is bigger ":"b is bigger";
    System.out.println(" answer :"+ans);
      sc.close();
        }
}

OUTPUT:

enter the num 1 : 245
enter the num 2  : 3543
 answer :b is bigger

--------------------------------------------------------------------------------

VOWEL :

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the character: ");
      char ch= sc.next().charAt(0);
      switch (ch)
        {
             case'a':
             case'e':
             case'i':
             case'o':
             case'u':
             case'A':
             case'E':
             case'I':
             case'O':
             case'U':
            System.out.println(ch + " is VOWEL ");
              break;
          default:
              {
              System.out.println(ch + " is not VOWEL ");
              break;
            }
        }
      
      
      sc.close();
        }
}

OUTPUT :

enter the character: O
O is VOWEL 

enter the character: S
S is not VOWEL 

------------------------------------------------------------------------------------------------





