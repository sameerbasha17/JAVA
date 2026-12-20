package JAVA.DateAndTimeAPI;
import java.util.*;

public class Demo 
{
    public static void main(String[] as) 
    {
        System.out.println("Milli Seconds from 1970 : " + (System.currentTimeMillis()));    
        System.out.println("Long Maximum Value : " + Long.MAX_VALUE);

        Date d = new Date("8/22/2006");
        System.out.println(d);
    }
}
