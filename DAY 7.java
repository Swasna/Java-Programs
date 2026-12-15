			ARRAY LIST


import java.util.ArrayList;
import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        ArrayList lst = new ArrayList();
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for(int i = 1; i <= no; i++)
        {
            System.out.print("Enter Elements " + i + " : ");
            lst.add(sc.next());
        }

        for(Object o : lst)
            System.out.println(o.toString());
    }
}

OUTPUT:
Enter No : 3
Enter Elements 1 : Java
Enter Elements 2 : Python
Enter Elements 3 : Java
Java
Python

------------------------------
			HASHSET

import java.util.HashSet;
import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        HashSet lst = new HashSet();
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for(int i = 1; i <= no; i++)
        {
            System.out.print("Enter Elements " + i + " : ");
            lst.add(sc.next());
        }

        for(Object o : lst)
            System.out.println(o.toString());
    }
}

OUTPUT:
Enter No : 3
Enter Elements 1 : 3
Enter Elements 2 : 4
Enter Elements 3 : 3
3
4

-----------------------------------------------

			ARRAYLIST(BOTH INTEGER AND STRING)

import java.util.*;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lst = new ArrayList<>();
        System.out.print("Enter No : ");
        int no = sc.nextInt();

        for (int i = 1; i <= no; i++)
        {
            System.out.print("Enter Elements " + i + " : ");
            lst.add(sc.nextInt());
        }

        ArrayList<String> lst1 = new ArrayList<>();
        System.out.print("Enter No : ");
        no = sc.nextInt();

        for (int i = 1; i <= no; i++)
        {
            System.out.print("Enter Elements " + i + " : ");
            lst1.add(sc.next());
        }

        List obj = new ArrayList();
        obj.add(lst);
        obj.add(lst1);

        for (Object o : obj)
        {
            System.out.println(o.toString());
        }
    }
}

OUTPUT:
Enter No : 3
Enter Elements 1 : 6
Enter Elements 2 : 8
Enter Elements 3 : 9
Enter No : 2
Enter Elements 1 : apple
Enter Elements 2 : gem
[6, 8, 9]
[apple, gem]
-----------------------------------
			ARRAYLIST(REVERSE AND GET)

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        sc.nextLine(); // Clears the leftover newline character

        ArrayList<String> lst1 = new ArrayList<>();
        for (int i = 1; i <= no; i++) {
            System.out.print("Enter Name " + i + " : ");
            lst1.add(sc.nextLine());
        }

        System.out.println("Students List : " + lst1); // display list as Python list
        System.out.print("Enter name to remove : ");
        lst1.remove(sc.nextLine());
        System.out.println("List after removed students : " + lst1);

        Collections.sort(lst1);
        System.out.println("List after Sorted students : " + lst1);

        Collections.reverse(lst1);
        System.out.println("List after reversed students : " + lst1);

        System.out.println("Total students : " + lst1.size());

        System.out.print("Enter Index to get Student : ");
        int idx = sc.nextInt();
        if (idx >= 0 && idx < lst1.size()) {
            System.out.println("Student at index " + idx + " : " + lst1.get(idx));
        } else {
            System.out.println("Invalid index!");
        }
        
        sc.close();
    }
}

OUTPUT:
Enter No : 3
Enter Name 1 : josh
Enter Name 2 : gops
Enter Name 3 : swas
Students List : [josh, gops, swas]
Enter name to remove : gops
List after removed students : [josh, swas]
List after Sorted students : [josh, swas]
List after reversed students : [swas, josh]
Total students : 2
Enter Index to get Student : 1
Student at index 1 : josh

----------------------------------------------
		ARRAYLIST(SUFFLE)	


import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        sc.nextLine();

        ArrayList<String> lst1 = new ArrayList<>();
        for (int i = 1; i <= no; i++) {
            System.out.print("Enter Name " + i + " : ");
            lst1.add(sc.nextLine());
        }

        System.out.println("Students List : " + lst1);

        for (int i = 1; i <= 5; i++) {
            Collections.shuffle(lst1);
            System.out.println("List after Shuffle : " + lst1);
        }
    }
}

OUTPUT:
Enter No : 2
Enter Name 1 : ert
Enter Name 2 : tyyu
Students List : [ert, tyyu]
List after Shuffle : [ert, tyyu]
List after Shuffle : [tyyu, ert]
List after Shuffle : [tyyu, ert]
List after Shuffle : [tyyu, ert]
List after Shuffle : [tyyu, ert]


------------------------------------
    		ARRAYLIST(SORT AND SUFFLE)

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.Arrays;

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String[] s = {"CC", "BB", "AA", "DD", "EE"};

        ArrayList<String> lst = new ArrayList<>(Arrays.asList(s)); // Converting an String Array as ArrayList
        Collections.sort(lst);
        System.out.println("List after Shuffle : " + lst);
        Collections.reverse(lst);
        System.out.println("List after Sort : " + lst);
    }
}

OUTPUT:
List after Shuffle : [AA, BB, CC, DD, EE]
List after Sort : [EE, DD, CC, BB, AA]
------------------------------------

			CONVERT ARRAYLIST INTO ARRAY(ARRAYLIST)

import java.util.Scanner;
import java.util.ArrayList;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lst = new ArrayList<>();
        lst.add("AA");
        lst.add("BB");
        lst.add("CC");
        lst.add("DD");

        String[] arr = new String[lst.size()];
        lst.toArray(arr); // Converting ArrayList to Array
        String[] s = {"CC", "BB", "AA", "DD", "EE"};

        for (String a : arr)
            System.out.println("Name : " + a);
    }
}

OUTPUT:
Name : AA
Name : BB
Name : CC
Name : DD

----------------------------------------------------------------
      			HASHMAP
import java.util.HashMap;
import java.util.Scanner;
class Main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
// HashMap<Key,Value>
HashMap<Integer,String> stu=new HashMap<>();
stu.put(4001,"ARULNEETHI");
stu.put(4002,"AGHIL SIVASAMY");
stu.put(4004,"ASHWIN");
stu.put(4005,"BAVATHARSHINI");
stu.put(4006,"BHARATHISHANMUGAM");
System.out.println("Student Details : "+stu );
System.out.println("Student Keys : "+stu.keySet() );
System.out.println("Student Values : "+stu.values() );
System.out.println("Contains Reg No : "+stu.containsKey(4004) );
}
}

OUTPUT:
Student Details : {4001=ARULNEETHI, 4002=AGHIL SIVASAMY, 4004=ASHWIN, 4005=BAVATHARSHINI, 4006=BHARATHISHANMUGAM}
Student Keys : [4001, 4002, 4004, 4005, 4006]
Student Values : [ARULNEETHI, AGHIL SIVASAMY, ASHWIN, BAVATHARSHINI, BHARATHISHANMUGAM]
Contains Reg No : true

----------------------------------------------------
				ANAGRAM
*SAME LETTER BUT DIFFERENT WORDS*

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        char[] s1 = s.toCharArray();
        char[] t1 = t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(t1);
        return Arrays.equals(s1, t1);
    }
}

OUTPUT:
Example 1:

Input: s = "anagram", t = "nagaram"

Output: true

Example 2:

Input: s = "rat", t = "car"

Output: false
------------------------------------------------
			LIST<STRING>
			
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        List<String> csbs = new ArrayList<>();
        csbs.add("VIDHYA VARSINI A");
        csbs.add("VIDUL S");
        csbs.add("VISHNU KARTHIKEYAN G");
        csbs.add("VISITHRA R");
        csbs.add("RAHUL D L");

        List<String> ece = new ArrayList<>();
        ece.add("BAAVANA SREE K S");
        ece.add("BALA CHITRA V");
        ece.add("DANUSHREE S");
        ece.add("DHARANI N");
        ece.add("DHARSHANA K G");

        System.out.println("CSBS List : " + csbs);
        System.out.println("ECE List : " + ece);
        List<List<String>> dept = new ArrayList<>();

        dept.add(csbs);
        dept.add(ece);
        System.out.println("All List : " + dept);
    }
}

OUTPUT:
CSBS List : [VIDHYA VARSINI A, VIDUL S, VISHNU KARTHIKEYAN G, VISITHRA R, RAHUL D L]
ECE List : [BAAVANA SREE K S, BALA CHITRA V, DANUSHREE S, DHARANI N, DHARSHANA K G]
All List : [[VIDHYA VARSINI A, VIDUL S, VISHNU KARTHIKEYAN G, VISITHRA R, RAHUL D L], [BAAVANA SREE K S, BALA CHITRA V, DANUSHREE S, DHARANI N, DHARSHANA K G]]

----------------------------------------------------
			
