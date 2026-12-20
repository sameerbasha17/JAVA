package JAVA.Generics;

// Stores a group of same object types
class Test2<T>
{
    T[] obj = (T[]) new Object[10];
    int length;


    public void append(T ele)
    {
        obj[length] = ele;
        length++;
    }

    public void display()
    {
        for(T ele  : obj)
            System.out.print(ele + " ");
    }
}

public class MyArray 
{
    public static void main(String[] args) 
    {
        Test2<String> t = new Test2<>();
        t.append("South Mopur");
        t.append("Komarapudi");

        t.display();
    }
}
