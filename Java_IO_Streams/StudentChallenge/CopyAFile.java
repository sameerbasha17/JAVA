package JAVA.Java_IO_Streams.StudentChallenge;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CopyAFile 
{
    public static void main(String[] as) 
    {
        try
        {
            FileInputStream fis = new FileInputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/source1.txt");
            FileOutputStream fos = new FileOutputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/source2.txt");

            int x;
            while((x = fis.read()) != -1)
            {
                fos.write(Character.toLowerCase(x));
            }
            fis.close();
            fos.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
