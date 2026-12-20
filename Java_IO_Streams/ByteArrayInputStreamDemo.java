package JAVA.Java_IO_Streams;
import java.io.*;

public class ByteArrayInputStreamDemo
{
    public static void main(String[] as) throws Exception   // not recommended, use try and catch
    {
        byte[] b = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};
        
        ByteArrayInputStream bis = new ByteArrayInputStream(b);

        // int x;
        // while((x = bis.read()) != -1)   // reads byte by byte
        // {
        //     System.out.print((char)x);
        // }

        byte[] x = bis.readAllBytes();  // reads all bytes at once
        String str = new String(x);
        System.out.println(str);

        
        bis.close();
    }    
}
