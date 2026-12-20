package JAVA.Generics;

@SuppressWarnings("unchecked")
class Test9<T>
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


public class WildCards 
{
    //static void show(Test9<? extends Number> obj)  Upper Bound
    //static void show(Test9<? super Number> obj)    Lower Bound
    static void show(Test9<?> obj)
    {
        obj.display();
    }

    public static void main(String[] as) 
    {
        Test9<String> obj1 = new Test9<>();
        obj1.append("A");
        obj1.append("S");

        Test9<Integer> obj2 = new Test9<>();
        obj2.append(9);
        obj2.append(17);

        show(obj1);
        show(obj2);
    }
}
