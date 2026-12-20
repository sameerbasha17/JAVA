package JAVA.Java_IO_Streams;
import java.io.*;

public class FileOutputStreamDemo 
{
    public static void main(String[] as) 
    {
        try
        {
            FileOutputStream fos = new FileOutputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/sample.txt");
            // String str = "Java Programming";
            // fos.write(str.getBytes());

            // String str = "Java Programming";
            // byte[] b = str.getBytes();
            // fos.write(b);

            // String str = "Computer";
            // byte[] b = str.getBytes();
            // for(byte x : b)
            //     fos.write((char)x);

            String str = "Computer";
            byte[] b = str.getBytes();
            fos.write(b, 3, str.length() - 3);

            fos.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
