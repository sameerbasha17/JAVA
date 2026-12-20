package JAVA.Java_IO_Streams.Serialization;
// Writing the object members in a file.
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

class Student
{
    int rollno;
    String name;
    String dept;
}

public class Test1 
{
    public static void main(String[] as) throws Exception
    {
        FileOutputStream fos = new FileOutputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test.txt"); 
        PrintStream ps = new PrintStream(fos);

        Student s = new Student();
        s.rollno = 17;
        s.name = "Sameer";
        s.dept = "CSE";

        ps.println(s.rollno);
        ps.println(s.name);
        ps.println(s.dept);

        fos.close();
        ps.close();

        FileInputStream fis = new FileInputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test.txt");
        BufferedReader bis = new BufferedReader(new InputStreamReader(fis));

        int rollno = Integer.valueOf(bis.readLine());
        String name = bis.readLine();
        String dept = bis.readLine();

        System.out.println("Name : " + name + "\nRoll no : " + rollno + "\nDept : " + dept);

        fis.close();
        bis.close();
    }
}
