package JAVA.Java_IO_Streams.StudentChallenge;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Customer implements Serializable
{
    private String name;
    private String custId;
    private String phno;

    private static int counter = 0;

    public Customer()
    {

    }

    public Customer(String name, String phno)
    {
        counter++;
        this.name = name;
        this.phno = phno;
        custId = "Cust" + counter;
    }

    @Override 
    public String toString()
    {
        return "Name : " + name + 
                "\nCustomer Id : " + custId + 
                "\nPhno No : " + phno;
    }
}
public class CustomerSerialization 
{
    /* For writing
    public static void main(String[] as) throws Exception
    {
        Customer c1 = new Customer("Vishnu", "9776783290");
        Customer c2 = new Customer("Tharun", "1234567890");
        Customer c3 = new Customer("Sister", "9087654321");
        
        FileOutputStream fos = new FileOutputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\studentchallenge\\sample2.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        int n = 3;
        oos.writeInt(n);

        Customer[] cArray = {c1, c2, c3};
        
        for(int i = 0; i < n; i++)
        {
            oos.writeObject(cArray[i] + " ");
        }

        oos.close();
        fos.close();
        
    } */

    // For Reading
    public static void main(String[] as) throws Exception 
    {
        FileInputStream fis = new FileInputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\studentchallenge\\sample2.txt"); 
        ObjectInputStream ois = new ObjectInputStream(fis);
        
        int length = ois.readInt();

        for(int i = 0; i < length; i++)
        {
            System.out.println(ois.readObject().toString() + "\n");
        }

        ois.close();
        fis.close();
    }
}
