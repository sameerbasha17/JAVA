package JAVA.Collections.Queue;
import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeDemo 
{
    public static void main(String[] as) 
    {
        ArrayDeque<Integer> dq = new  ArrayDeque<>();

        // dq.removeFirst(); Throws NoSuchElementException
        dq.pollFirst(); // Doesn't throw any exception

        dq.offerFirst(9);
        dq.offerLast(17);
        
        dq.forEach((x) -> System.out.println(x));

    }    
}
