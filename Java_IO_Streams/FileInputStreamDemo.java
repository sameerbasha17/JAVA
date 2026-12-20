package JAVA.Java_IO_Streams;
import java.io.FileInputStream;

public class FileInputStreamDemo 
{
    public static void main(String[] as) 
    {
        try
        {
            FileInputStream fis = new FileInputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/sample.txt");
            // int b = fis.read();
            // System.out.println((char)b);

            // byte[] b = new byte[fis.available()];
            // fis.read(b);
            // for(byte x : b)
            //     System.out.print((char)x);

            // byte[] b = new byte[fis.available()];
            // fis.read(b, 0, 2);
            // for(byte x : b)
            //     System.out.print((char)x);

            int x;
            while((x=fis.read()) != -1)
            {
                System.out.print((char)x);
            }


            fis.close();
        }    
        catch(Exception e)
        {
            System.out.println(e);
        }
    }    
}
