package JAVA.Collections.Queue;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo 
{
    public static void main(String[] as)
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();   
        
        pq.offer(10);
        pq.offer(20);
        pq.offer(15);
        pq.offer(1);

        System.out.println(pq.peek());
        System.out.println(pq.element()); // same as peek()

        System.out.println("Elements Are : ");

        Iterator<Integer> it = pq.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
    }    
}

/*
Output :
========
1
1
Elements Are : 
1
10
15
20
*/