package JAVA.Generics;

public class GenericMethods 
{
    static <T> void show(T obj)
    {
        System.out.println(obj);
    }

    public static void main(String[] args) 
    {
        show("hi");
        show(97);
        show(false);
    }
}
