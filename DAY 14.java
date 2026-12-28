         		REGEX

class Main
{
    public static void main(String args[])
    {
        String s="123A45";
        if(s.matches("[0-9]+"))
            System.out.println("Only Numbers");
        else
            System.out.println("Contains characters or Symbols");
    }
}

OPUTPUT:
Contains characters or Symbols
---------------------------------------------------------
			INVALID NUMBER
class Main
{
    public static void main(String args[])
    {
        String s="912345634789";
        if(s.matches("[0-9]{10}"))
            System.out.println("Valid Mobile Number");
        else
            System.out.println("Invalid Mobile Number");
    }
}
OUTPUT:
Invalid Mobile Number
-------------------------------------------
			ENUM
enum OrderStatus
{
    PLACED, SHIPPED, DELIVERED, CANCELLED
}

class Main{
    public static void main(String args[])
    {
        OrderStatus s = OrderStatus.SHIPPED;
        switch(s)
        {
            case PLACED:
                System.out.println("Order Placed");
                break;
            case SHIPPED:
                System.out.println("Order Shipped");
                break;
            case DELIVERED:
                System.out.println("Order Delivered");
                break;
            case CANCELLED:
                System.out.println("Order Cancelled");
                break;
        }
    }
}
OUTPUT:
Order Shipped
---------------------------------
import java.io.*;

class Main
{
    public static void main(String args[])
    {
        File inFile = new File("Stu.txt");
        File outFile = new File("NewStu.txt");
        try
        {
            FileReader ins = new FileReader(inFile);
            FileWriter outs = new FileWriter(outFile);

            int ch;
            while ((ch = ins.read()) != -1)
            {
                outs.write(ch);
            }

            ins.close();
            outs.close();
        }
        catch (Exception ex)
        {
        }
        System.out.println("Done");
    }
}

OUTPUT:
Suppose Stu.txt-la nee type pannirukka:

Name: Swasna
Age: 19
Department: CSBS
---------------------------------------
			MEMORY SPACE
import java.io.*;
import javax.swing.filechooser.FileSystemView;

class Main {
    public static void main(String args[]) {
        try {
            FileSystemView fsv = FileSystemView.getFileSystemView();
            File[] drives = File.listRoots();

            if (drives.length > 0 && drives != null) {
                for (File drive : drives) {
                    System.out.println("---------------");
                    System.out.println("Drive Name : " + drive);
                    System.out.println("Type of Drive : " + fsv.getSystemTypeDescription(drive));
                    System.out.println(" Total Space : " + drive.getTotalSpace() / (1024 * 1024 * 1024) + " GB");
                    System.out.println(" Free Space : " + drive.getFreeSpace() / (1024 * 1024 * 1024) + " GB");
                    System.out.println(" Usable Space : " + drive.getUsableSpace() / (1024 * 1024 * 1024) + " GB");
                }
            }
        } catch (Exception e) {
        }
    }
}

OUTPUT:
Drive Name : /
Type of Drive : null
 Total Space : 95 GB
 Free Space : 60 GB
 Usable Space : 60 GB
--------------------------------------------------------
	
import java.io.File;
class Main
{
    public static void main(String args[])
    {
        try
        {
            File folder=new File("C:\\NGP");
            File[] files=folder.listFiles();

            for(File f:files)
            {
                if(f.isFile())
                    System.out.println("File : "+f.getName());
                else if(f.isDirectory())
                    System.out.println("Folder : "+f.getName());
            }
        }
        catch(Exception e) {}
    }
}

OUTPUT:
Suppose un computer-la C:\NGP folder inside:
NGP

Java.txt

Python.txt

Programs

Notes
File : Java.txt
File : Python.txt
Folder : Programs
Folder : Notes
---------------------------------------------
		 Serialization
import java.io.*;

class Main
{
    public static void main(String args[])
    {
        try
        {
            Employee e = new Employee(1001, "Vidhul");
            // Serialization
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Employee.txt"));
            out.writeObject(e);
            out.close();
            System.out.println("Written successfully");
        }
        catch(Exception e) {}
    }
}
 OUTPUT:
Written successfully
------------------------------------------
		Deserialization

import java.io.*;
class Main1
{
    public static void main(String args[])
    {
        try
        {
            // Deserialization
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("Employee.txt"));
            Employee e = (Employee) in.readObject();
            System.out.println("Emp ID : " + e.id);
            System.out.println("Emp Name : " + e.name);
            in.close();
        }
        catch(Exception e) {}
    }
}

OUTPUT:
Emp ID : 1001
Emp Name : Vidhul
-----------------------------------------------------



 
