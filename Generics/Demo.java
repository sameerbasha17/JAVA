package JAVA.Generics;
public class Demo
{
    Object[] obj = new Object[5];
    
    public static void main(String[] as)
    {
        Demo d = new Demo();
        d.obj[0] = "Sameer";
        d.obj[1] = false;
        d.obj[2] = 22;
        d.obj[3] = 'c';
        d.obj[4] = null;

        for(Object ob : d.obj)
            System.out.println(ob);
    }
}

// public class Demo<T>
// {
//     T[] obj = (T[])new Object[5];
    
//     public static void main(String[] as)
//     {
//         Demo<String> d = new Demo();
//         d.obj[0] = "Sameer";
//         // d.obj[1] = false;
//         // d.obj[2] = 22;
//         // d.obj[3] = 'c';
//         //d.obj[4] = null;

//         for(String ob : d.obj)
//             System.out.println(ob);
//     }
// }
