package JAVA.Java_IO_Streams;
import java.io.*;

class Producer extends Thread
{
    OutputStream os;
    public Producer(OutputStream o)
    {
        os = o;
    }

    @Override 
    public void run()
    {
        int count = 1;
        while(true)
        {
            try
            {
                os.write(count);
                os.flush();
                System.out.println("Producer : " + count);
                System.out.flush();
                count++;

                Thread.sleep(10);
            }
            catch(Exception e) { System.out.println(e); }

        }
    }
}

class Consumer implements Runnable
{
    InputStream is;
    public Consumer(InputStream is)
    {
        this.is = is;
    }

    @Override 
    public void run()
    {
        int x;
        try
        {
            while(true)
            {
                x = is.read();
                System.out.println("Consumer : " + x);
                System.out.flush();

                Thread.sleep(10);
            }
        }
        catch(Exception e) { System.out.println(e); }
    }
}

public class PipedInputStreamDemo 
{
    public static void main(String[] as) 
    {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = new PipedOutputStream();

        try
        {
            pis.connect(pos); // pos.connect(pis) both are same no difference.
        }
        catch(Exception e) { System.out.println(e); }

        Producer p = new Producer(pos);
        Consumer c = new Consumer(pis);
        Thread th = new Thread(c);

        p.start();
        th.start();

    }
}

/*
Output : 
=========
Producer : 142
Consumer : 141
Producer : 143
Consumer : 142
Consumer : 143
Producer : 144
Producer : 145
Consumer : 144
Consumer : 145
Producer : 146
Producer : 147
Consumer : 146
Consumer : 147
Producer : 148
Consumer : 148
Producer : 149
Producer : 150
Consumer : 149
Consumer : 150
Producer : 151
Consumer : 151
Producer : 152
Producer : 153
Consumer : 152
Consumer : 153
Producer : 154
Producer : 155
Consumer : 154
Consumer : 155
Producer : 156
Producer : 157
Consumer : 156
Consumer : 157
Producer : 158
Producer : 159
Consumer : 158
Producer : 160
Consumer : 159
Producer : 161
Consumer : 160
Consumer : 161
Producer : 162
*/