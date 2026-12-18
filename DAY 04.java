HALLOW PATTERN:


import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= no; j++) {
                if (i == 1 || j == 1 || i == no || j == no) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
output:
Enter No : 7
* * * * * * * 
*           * 
*           * 
*           * 
*           * 
*           * 
* * * * * * * 


--------------------------------------------------------------------------------
X

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= no; j++) {
                if (i == j ||(i+j)==no +1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

output:

Enter No : 7
*           * 
  *       *   
    *   *     
      *       
    *   *     
  *       *   
*           *

-------------------------------------------------------------------------------------
import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= no; j++) {
                if (i == j ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
output:

Enter No : 8
*               
  *             
    *           
      *         
        *       
          *     
            *   
              *                                                                                                              

---------------------------------------------------------------------------------------------
import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int a =65;
        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= i; j++) {
                 System.out.print((char)a+" ");
                a++;
            }
            System.out.println(  );
        }
    }
}

output:

Enter No : 5
A 
B C 
D E F 
G H I J 
K L M N O 

---------------------------------------------------------------------------------------------
output :

Enter No : 5
A 
A B 
A B C 
A B C D 
A B C D E 


import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        
        for (int i = 1; i <= no; i++) {
            int a =65;
            for (int j = 1; j <= i; j++) {
                 System.out.print((char)a+" ");
                a++;
            }
            System.out.println(  );
        }
    }
}

---------------------------------------------------------------------------------------------------

output  :

A 
B B 
C C C 
D D D D 
E E E E E


import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        char ch ='A';
        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= i; j++) {
                 System.out.print(ch+" ");
            }
            System.out.println(  );
            ch++; 
        }
    }
}

-------------------------------------------------------------------------------------------------------

Enter No : 5
    1 
   1 1 
  1 2 1 
 1 3 3 1 
1 4 6 4 1 


1)

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++) {
            int c = 1;
            for (int s = 1; s <= no - i; s++) {
        System.out.print(" ");
           }

            for (int j = 1; j <= i; j++) {
                System.out.print(c + " ");
                c = c * (i - j) / j;
            }

            System.out.println();
        }
    }
}

2)

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int c=1;
        for (int i = 0; i <= no; i++) {
            for (int s = 1; s <= no - i; s++) {
        System.out.print(" ");
           }

            for (int j = 0; j <= i; j++) {
                if(j==0){
                    c=1;
                }
                else{
                c= c * (i - j +1 ) / j;
            }
            System.out.print(c + " ");
        }
            System.out.println();
        }
    }
}
---------------------------------------------------------------------------

Enter No : 5
1 
1 1 
1 2 1 
1 3 3 1 
1 4 6 4 1 

1)

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++) {
            int c = 1;
            
            for (int j = 1; j <= i; j++) {
                System.out.print(c + " ");
                c = c * (i - j) / j;
            }

            System.out.println();
        }
    }
}



2)

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int c=1;
        for (int i = 0; i <= no; i++) {

            for (int j = 0; j <= i; j++) {
                if(j==0){
                    c=1;
                }
                else{
                c= c * (i - j +1 ) / j;
            }
            System.out.print(c + " ");
        }
            System.out.println();
        }
    }
}

-------------------------------------------------------------------------

ARRAY:

SINGLE DIMENSION ARRAY:
import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int arr[]=new int[no];
        for (int i = 0; i < no; i++) {
            System.out.println("enter element "+i+":");
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < no; i++) {
            System.out.println(+arr[i]+"");

        }
    }
}

OUTPUT :

Enter No : 4
enter element 0:
1
enter element 1:
2
enter element 2:
3
enter element 3:
4
1
2
3
4


----------------------------------------------------------------------------------------------------

TWO DIMENSIONAL ARRAY:

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int a=1;
        int arr[][]=new int[no][no];
        for (int i = 0; i < no; i++) {
        
        for (int j = 0; j < no; j++) {
            arr[i][i]=a++;
            System.out.print(arr[i][i]+"  ");
            }
        System.out.println(" ");
        }
    }
}

OUTPUT:

Enter No : 3
1 2 3  
4 5 6  
7 8 9  

--------------------------------------------------------------------------------------------------     
THREE DIMENSIONAL ARRAY:


import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int a=1;
        int arr[][][]=new int[no][no][no];
        for (int m = 0; m < no; m++) {
            System.out.println(" matrix: "+m);//matrix
        for (int i = 0; i < no; i++) {
        //row
        for (int j = 0; j < no; j++) {
//column
            arr[m][i][j]=a++;
            System.out.print(arr[m][i][j]+"  ");
            }
        System.out.println(" ");
        }
            System.out.println("\n");
    }
 }
}

OUTPUT :


Enter No : 4
 matrix: 0
1  2  3  4   
5  6  7  8   
9  10  11  12   
13  14  15  16   


 matrix: 1
17  18  19  20   
21  22  23  24   
25  26  27  28   
29  30  31  32   


 matrix: 2
33  34  35  36   
37  38  39  40   
41  42  43  44   
45  46  47  48   


 matrix: 3
49  50  51  52   
53  54  55  56   
57  58  59  60   
61  62  63  64   


-------------------------------------------------------------------------

question : array 1 vanthu auto generated ,arr 2 vanthu get from arr 1 ,
array 3 vanthu sum of arr1 and arr2 and print only arr 3   

sol:

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        int a=10;
        int arr1[][][]=new int[no][no][no];
        int arr2[][][]=new int[no][no][no];
        int arr3[][][]=new int[no][no][no];
        for (int m = 0; m < no; m++) {
            System.out.println(" matrix: "+m);//matrix
        for (int i = 0; i < no; i++) {
        //row
        for (int j = 0; j < no; j++) {
            arr1[m][i][j]=a;
            arr2[m][i][j]=arr1[m][i][j];
            arr3[m][i][j]=arr2[m][i][j]+arr1[m][i][j];
//column
            a=a+10;
            System.out.print(arr3[m][i][j]+"  ");
            }
        System.out.println(" ");
        }
            System.out.println("\n");
    }
 }
}

output:

Enter No : 2
 matrix: 0
20  40   
60  80   


 matrix: 1
100  120   
140  160   


---------------------------------------------------------------------------                                                                                                                                                                              
import java.util.Scanner;

public class JaggedArrayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Row Size : ");
        int no = sc.nextInt();

        int a;
        int arr[][] = new int[no][]; // Size entered only to row

        // Getting column size for each row
        for (int i = 0; i < no; i++) {
            System.out.print("Enter Col " + i + " Size : ");
            arr[i] = new int[sc.nextInt()]; // To create col size
        }
// Assigning values and printing the jagged array
        for (int i = 0; i < no; i++) {
            a = 101;
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = a++;
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

output:

Enter Row Size : 4
Enter Col 0 Size : 15
Enter Col 1 Size : 8
Enter Col 2 Size : 9
Enter Col 3 Size : 6
101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 
101 102 103 104 105 106 107 108 
101 102 103 104 105 106 107 108 109 
101 102 103 104 105 106 


----------------------------------------------------------------------------------

JAGGED ARRAY:

import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) { // Step 1
        int d1[] = {101, 102, 103, 104, 105, 106, 107, 108, 109, 110}; // dense array
        int d2[] = {101, 102, 103, 104, 105};
        int d3[] = {101, 102, 103};
        
        int twodim[][] = {d1, d2, d3};
        
        for (int i = 0; i < twodim.length; i++) { // twodim.length - to get row count
            for (int j = 0; j < twodim[i].length; j++) { // twodim[i].length - to get column count
                System.out.print(twodim[i][j] + " ");
            }
            System.out.println(); // Moves to the next line after each row
        }
    }
}


OUTPUT:

101 102 103 104 105 106 107 108 109 110 
101 102 103 104 105 
101 102 103 

EG PRGM :

class Main {
    public static void main(String args[]) {

        int a[][] = {
            {10, 20},
            {30, 40, 50},
            {60}
        };

        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}

OUTPUT:

10 20
30 40 50
60

---------------------------------------------------------------------------------------------------------



