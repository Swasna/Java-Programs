//DECLARATION OF MATRIX

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No;");
        int n = sc.nextInt();
        int matrix[][]=new int[n][n];
        int r,c;
        //Display matix
        for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                    {
                    System.out.print(matrix[i][j]+" ");
                    }
                System.out.println();
            }
        
    }
}

OUTPUT:
Enter No;
5
0 0 0 0 0 
0 0 0 0 0 
0 0 0 0 0 
0 0 0 0 0 
0 0 0 0 0 

--------------------------------------------------------------------------------
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No;");
        int n = sc.nextInt();
        int matrix[][]=new int[n][n];
        int r,c,num=1;
        for(r=0;r<(n+1)/2;r++)
            {
                for(c=r;c<n-r;c++)
                    {
                        matrix[r][c]=num++;
                    }
            }
        
        //Display matix
        for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                    {
                    System.out.print(matrix[i][j]+" ");
                    }
                System.out.println();
            }
        
    }
}

//OUTPUT
Enter No;
5
1 2 3 4 5 
0 6 7 8 0 
0 0 9 0 0 
0 0 0 0 0 
0 0 0 0 0 

STEP 2:

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No;");
        int n = sc.nextInt();
        int matrix[][]=new int[n][n];
        int r,c,num=1;
        for(r=0;r<(n+1)/2;r++)
            {
                for(c=r;c<n-r;c++)
                    {
                        matrix[r][c]=num++;
                    }
                
                for(c=r+1;c<n-r;c++)
                    {
                        matrix[c][n-r-1]=num++;
            }
            }
        
        //Display matix
        for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                    {
                    System.out.print(matrix[i][j]+"\t ");
                    }
                System.out.println("\n");
            }
        
    }
}

OUTPUT:
Enter No;
5
1	 2	 3	 4	 5	 

0	 10	 11	 12	 6	 

0	 0	 15	 13	 7	 

0	 0	 0	 14	 8	 

0	 0	 0	 0	 9	 

LAST STEP

class Solution {
    public int[][] generateMatrix(int n) {
        int matrix[][] = new int[n][n];
        int r, c, num = 1;

        for(r = 0; r < (n+1)/2; r++)
        {
            // Fill top row
            for(c = r; c < n-r; c++)
            {
                matrix[r][c] = num++;
            }

            // Fill right column
            for(c = r+1; c < n-r; c++)
            {
                matrix[c][n-r-1] = num++;
            }

            // Fill bottom row
            for(c = n-r-2; c >= r; c--)
            {
                matrix[n-r-1][c] = num++;
            }

            // Fill left column
            for(c = n-r-2; c > r; c--)
            {
                matrix[c][r] = num++;
            }
        }

        // Display matrix
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
            
        }
          return matrix;
    }
}

OUTPUT:
1	2	3	
8	9	4	
7	6	5	



