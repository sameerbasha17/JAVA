package JAVA.Java_IO_Streams;
import java.io.BufferedInputStream;
import java.io.FileInputStream;


// BufferedReader is also same like this.

public class BufferedInputStreamDemo 
{
    public static void main(String[] as) 
    {
        try
        {
            FileInputStream fis = new FileInputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/sample.txt");
            BufferedInputStream bis = new BufferedInputStream(fis);

            System.out.println("fis Mark Supported? " + fis.markSupported());
            System.out.println("bis Mark Supported? " + bis.markSupported());

            //int x;
            // while((x=bis.read()) != -1)
            // {
            //     System.out.print((char)x);
            // }

           System.out.print((char)bis.read()); 
           System.out.print((char)bis.read());

           bis.mark(17);
           System.out.print((char)bis.read()); 
           System.out.print((char)bis.read());

           bis.reset();
           System.out.print((char)bis.read());
           System.out.print((char)bis.read()); 


            fis.close();
        }    
        catch(Exception e)
        {
            System.out.println(e);
        }
    }    
}
