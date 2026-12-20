package JAVA.Java_IO_Streams;
import java.io.CharArrayReader;  

// Same as ByteArrayInputStream

public class CharArrayReaderDemo 
{
    public static void main(String[] as) throws Exception
    {
        char[] c = {'a', 'b', 'c', 'd'};   
        CharArrayReader cr = new CharArrayReader(c);
        
        int x;
        while((x = cr.read()) != -1)
        {
            System.out.println((char)x);
        }

        cr.close();
    }    
}

/*
Output :
========
a
b
c
d
*/