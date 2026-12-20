package JAVA.Java_IO_Streams;
import java.io.*;

public class RandomAccessFileDemo 
{
    public static void main(String[] as)  throws Exception
    {
        RandomAccessFile ra = new RandomAccessFile("C:/Users/Sameer/OneDrive/Desktop/Courses/java/JAVA/Java_IO_Streams/source1.txt", "rw");

        System.out.print((char)ra.read());
        System.out.print((char)ra.read());
        System.out.print((char)ra.read());
        ra.write('d');
        System.out.print((char)ra.read());
        System.out.print((char)ra.read());
        ra.seek(0);
        System.out.print((char)ra.read());
        System.out.print((char)ra.read());    
        
        ra.skipBytes(3);
        System.out.println((char)ra.read());

        System.out.println("Current position of file pointer : " + ra.getFilePointer());

        ra.close();
    }
}
