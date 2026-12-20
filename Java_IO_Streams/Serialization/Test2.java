package JAVA.Java_IO_Streams.Serialization;
import java.io.*;

class Student
{
    int rollno;
    String name;
    String dept;
}

public class Test2
{
    public static void main(String[] as) throws Exception
    {
        FileOutputStream fos = new FileOutputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test.txt"); 
        DataOutputStream dos = new DataOutputStream(fos);

        Student s = new Student();
        s.rollno = 17;
        s.name = "Sameer";
        s.dept = "CSE";

        dos.writeInt(s.rollno);
        dos.writeUTF(s.name);
        dos.writeUTF(s.dept);

        fos.close();
        dos.close();

        FileInputStream fis = new FileInputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test.txt");
        DataInputStream dis = new DataInputStream(fis);

        int rollno = dis.readInt();
        String name = dis.readUTF();
        String dept = dis.readUTF();

        System.out.println("Name : " + name + "\nRoll no : " + rollno + "\nDept : " + dept);

        fis.close();
        dis.close();
    }
}

