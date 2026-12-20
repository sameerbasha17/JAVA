package JAVA.Java_IO_Streams.StudentChallenge;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class StoreAndRetriveObject 
{
    public static void main(String[] as) 
    {
        int n = 6; // No of values of float array
        float[] arr = {12.6f, 9.9f, 17.21f, 3897.23f, 34.343f, 34.2f };
        
        try
        {
            FileOutputStream fos = new FileOutputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\studentchallenge\\sample1.txt");
            DataOutputStream dos = new DataOutputStream(fos);

            dos.writeInt(n);

            for(int i = 0; i < n; i++)
            {
                dos.writeFloat(arr[i]);
            }

            dos.close();
            fos.close();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }


        // Reading from the file
        try
        {
            FileInputStream fis = new FileInputStream("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\java_io_streams\\studentchallenge\\sample1.txt");
            DataInputStream dis = new DataInputStream(fis);

            int temp = dis.readInt();
            System.out.println(temp + " ");

            for(int i = 0; i < temp; i++)
            {
                System.out.println(dis.readFloat() + " ");
            }

            dis.close();
            fis.close();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }

    }
}
