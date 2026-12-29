     				DSA

              Example - O(1) - Constant time
class Main
{
static void meth(int[] nums)
{
System.out.println(nums[3]);
}
public static void main(String args[])
{
int[] nums={10,20,30,40,50,60,70};
meth(nums);
}
}

OUTPUT:
40
------------------------------------
             Example - O(n) - Linear time
class Main
{
static void meth(int[] nums)
{
for(int i=0;i<nums.length;i++)
System.out.print(nums[i]+" ");
}
public static void main(String args[])
{
int[] nums={10,20,30,40,50,60,70};
meth( nums);
}
}

OUTPUT:
10 20 30 40 50 60 70

------------------------------------------------------------
			Example - O(log n) - Logarithmic time
class Main
{
static void meth(int num)
{
int cnt=0;
    while(num>1)
    {
    num=num/2;
    cnt++;
    System.out.println("Step "+ cnt + " -> num = " + num);
    }
}

public static void main(String args[])
{
meth(16);
}
}

OUTPUT:
Step 1 -> num = 8
Step 2 -> num = 4
Step 3 -> num = 2
Step 4 -> num = 1
--------------------------------------------------------

			Example - O(n log n) - Log-Linear time
class Main
{
static void meth(int num)
{
for(int i=1;i<=num;i++) // O(n) time complexity
{
int n=i;
int cnt=0;
while(n>=1) // O(log n) time complexity
{
n=n/2;
cnt++;
System.out.println("i = " + i + " | Step " + cnt + " -> n = " + n);
}
}
}
public static void main(String args[])
{
meth(16);
}}

OUTPUT:
i = 1 | Step 1 -> n = 0
i = 2 | Step 1 -> n = 1
i = 2 | Step 2 -> n = 0
i = 3 | Step 1 -> n = 1
i = 3 | Step 2 -> n = 0
i = 4 | Step 1 -> n = 2
i = 4 | Step 2 -> n = 1
i = 4 | Step 3 -> n = 0
i = 5 | Step 1 -> n = 2
i = 5 | Step 2 -> n = 1
i = 5 | Step 3 -> n = 0
i = 6 | Step 1 -> n = 3
i = 6 | Step 2 -> n = 1
i = 6 | Step 3 -> n = 0
i = 7 | Step 1 -> n = 3
i = 7 | Step 2 -> n = 1
i = 7 | Step 3 -> n = 0
i = 8 | Step 1 -> n = 4
i = 8 | Step 2 -> n = 2
i = 8 | Step 3 -> n = 1
i = 8 | Step 4 -> n = 0
i = 9 | Step 1 -> n = 4
i = 9 | Step 2 -> n = 2
i = 9 | Step 3 -> n = 1
i = 9 | Step 4 -> n = 0
i = 10 | Step 1 -> n = 5
i = 10 | Step 2 -> n = 2
i = 10 | Step 3 -> n = 1
i = 10 | Step 4 -> n = 0
i = 11 | Step 1 -> n = 5
i = 11 | Step 2 -> n = 2
i = 11 | Step 3 -> n = 1
i = 11 | Step 4 -> n = 0
i = 12 | Step 1 -> n = 6
i = 12 | Step 2 -> n = 3
i = 12 | Step 3 -> n = 1
i = 12 | Step 4 -> n = 0
i = 13 | Step 1 -> n = 6
i = 13 | Step 2 -> n = 3
i = 13 | Step 3 -> n = 1
i = 13 | Step 4 -> n = 0
i = 14 | Step 1 -> n = 7
i = 14 | Step 2 -> n = 3
i = 14 | Step 3 -> n = 1
i = 14 | Step 4 -> n = 0
i = 15 | Step 1 -> n = 7
i = 15 | Step 2 -> n = 3
i = 15 | Step 3 -> n = 1
i = 15 | Step 4 -> n = 0
i = 16 | Step 1 -> n = 8
i = 16 | Step 2 -> n = 4
i = 16 | Step 3 -> n = 2
i = 16 | Step 4 -> n = 1
i = 16 | Step 5 -> n = 0
---------------------------------------------
			Example - O(n^2) - Quadratic time
class Main
{
static void meth(int[] nums)
{
for(int i:nums)
{
  for(int j:nums)
  {
  System.out.print("i = "+i + "|j = "+j);
  }
  System.out.println();
}
}
public static void main(String args[])
{
int nums[]={1,2,3,4,5};
meth(nums);
}}

OUTPUT:
i = 1|j = 1i = 1|j = 2i = 1|j = 3i = 1|j = 4i = 1|j = 5
i = 2|j = 1i = 2|j = 2i = 2|j = 3i = 2|j = 4i = 2|j = 5
i = 3|j = 1i = 3|j = 2i = 3|j = 3i = 3|j = 4i = 3|j = 5
i = 4|j = 1i = 4|j = 2i = 4|j = 3i = 4|j = 4i = 4|j = 5
i = 5|j = 1i = 5|j = 2i = 5|j = 3i = 5|j = 4i = 5|j = 5
--------------------------------------------------------------------

			Example - O(2^n) - Exponential time
class Main
{
static int meth(int n )
{
if(n<=1) return n;

return meth(n-1)+meth(n-2);
}
public static void main(String args[])
{
System.out.println(meth(5));
} }

// We will Explore in dynamic programming
//Algorithm

OUTPUT:
5
----------------------------------------
k