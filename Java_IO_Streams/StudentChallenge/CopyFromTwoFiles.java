package JAVA.Java_IO_Streams.StudentChallenge;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.SequenceInputStream;


public class CopyFromTwoFiles 
{
    public static void main(String[] as) 
    {
        try
        {
            FileInputStream fis1 = new FileInputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/source1.txt");
            FileInputStream fis2 = new FileInputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/source2.txt");
            FileOutputStream fos = new FileOutputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/destination.txt");
            SequenceInputStream sis = new SequenceInputStream(fis1, fis2);

            int x;
            while((x = sis.read()) != -1)
            {
                fos.write((char)x);
            }

            fis1.close();
            fis2.close();
            fos.close();
            sis.close();
        }    
        catch(Exception e)
        {
            System.out.println(e);
        }
    }    
}
