package JAVA.Java_IO_Streams.Serialization;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Serialization means storing the state of the object and retriving the object.
// methods are not serializable because they are the behaviour, not the state. 
class Student implements Serializable  // must implement Serializable class(but they are no abstract methods in it).
{
    // Must have no-arg constructor
    String name;
    transient int rollno; // Doesn't serializable
    int age;
    static String dept = "EEE"; // Doesn't serializable

    Student()
    {

    }
    Student(String name, int rollno, int age, String dept)
    {
        this.name = name;
        this.rollno = rollno;
        this.age = age;
        this.dept = dept;
    }

    @Override 
    public String toString()
    {
        return "Name : " + name +
                "\nRoll no : " + rollno +
                "\nDept : " + dept + 
                "\nAge : " + age;
    }
}

public class SerializationDemo 
{
    public static void main(String[] as) throws Exception
    {
        FileOutputStream fos = new FileOutputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test2.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);  

        Student s = new Student("Sameer", 17, 21,"CSE");

        oos.writeObject(s);

        fos.close();
        oos.close();

        // Reading Object from the file
        FileInputStream fis = new FileInputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\serialization\\test2.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Student st;
        st = (Student) ois.readObject();

        System.out.println("Name : " + st.name + "\nRoll no : " + st.rollno + "\nDept : " + st.dept + "\nAge : " + st.age);
        System.out.println(s);

        fis.close();
        ois.close();
    }
}

/*
Output :
========
Name : Sameer
Roll no : 17
Dept : CSE
Age : 21

*/