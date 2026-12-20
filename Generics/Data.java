package JAVA.Generics;

// Stores any object type
class Test1<T>
{
    T obj;

    public void set(T obj)
    {
        this.obj = obj;
    }

    public T get()
    {
        return obj;
    }
}

public class Data 
{
    public static void main(String[] as) 
    {
        Test1<Integer> t = new Test1<>();
        t.set(12);
        // t.set(new Integer(11));

        System.out.println(t.get());
    }
}
