package JAVA.Java_IO_Streams;
import java.io.*;

public class ByteArrayOutputStreamDemo 
{
    public static void main(String[] as) throws Exception
    {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        bos.write('a');
        bos.write('b');
        
        byte[] b = {'c', 'd', 'e'};
        bos.write(b);

        // byte[] output = bos.toByteArray();
        // String str = new String(output);
        // System.out.println(str);

        bos.writeTo(new FileOutputStream("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/StudentChallenge/destination2.txt"));
    }    
}
