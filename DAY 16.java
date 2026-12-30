class Solution {
    public int hammingWeight(int n) {
        int cnt = 0;
        while (n != 0) {
            n = n & (n - 1);
            System.out.println("n is : " + n);
            cnt++;
        }
        return cnt;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.hammingWeight(11));
    }
}

OUTPUT:
n is : 10
n is : 8
n is : 0
3
------------------------------------------------------
         >> , << - shift operator
class Main
{
public static void main(String args[])
{
byte a=64;
byte b;
int i;
System.out.println("Original Value : " + a );
i=a>>2;
b=(byte)(i>>2);
System.out.println("i : " + i );
System.out.println("b : " + b );
i=a<<2;
System.out.println("i : " + i );
} }



OUTPUT:

Original Value : 64
i : 16
b : 4
i : 256
------------------------------------------


class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shift=0;
        while(left!=right)
        {
            left=left>>1;
            right=right>>1;
            shift++;
            //System.out.println("in While : \n Left : " + left + ", right : " + right + ", shift : " + shift);
 
        }
        //System.out.println("After While : \n Left : " + left + ", right : " + right + ", shift : " + shift);
       return left<<shift;
    }
}
public class Main
{
	public static void main(String[] args) {
	    Solution s=new Solution();
		System.out.println(s.rangeBitwiseAnd(5,7));
	}
}

OUTPUT:
4
----------------------------------------------------------
			two pointer
class Main {
    public static void main(String[] args) {1`1`1`1`1`1`1`1`

        int arr[] = {1,2,3,4,5,6,7,8,9};

        int mid = arr.length / 2;

        int left = 0;
        int right = mid - 1;

 
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        left = mid + 1;
        right = arr.length - 1;

 
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}

OUTPUT:
4 3 2 1 5 9 8 7 6
-----------------------------------------------
		SEARCHING

public class Main {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5,6,7,8};
        int key=6;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==key)
            {
                System.out.println("Element found");
                break;
            }

    }
}
}
output:
Element found
------------------------------------
			LINEAR SEARCH

public class Main {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        int key=6,flag=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==key)
            {
                flag=1;
                break;
            }
            else
            flag=0;
        }
        if(flag==1) System.out.println("Element found");
        else System.out.println("Element not found");
    }
}

OUTPUT:
Element found
--------------------------------------------------
//  int arr[]={1,2,3,4,5,6,7,8,9};
//   int arr[]={4,3,2,1,5,9,8,7,6 };

public class Main
{
	public static void main(String[] args) {
		int arr[] ={1,2,3,4,5,6,7,8,9};
		int mid = arr.length /2;
		int left=0, right = mid-1;
		int l = mid+1 , r=arr.length-1;
		while(left<right ){
		    arr[left]=arr[left]+arr[right];
		    arr[right]= arr[left]- arr[right];
		    arr[left]= arr[left]-arr[right];
		    
		    arr[l]=arr[l]+arr[r];
		    arr[r]= arr[l]- arr[r];
		    arr[l]= arr[l]-arr[r];
		    l++;
		    r--;
		    left++;
		    right--;
		}
		for(int i=0;i<arr.length; i++){
		    System.out.print(arr[i]+" ");
		}
		
	}
-------------------------------------------------------

