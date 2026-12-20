package JAVA.Generics;

// 4. We can limit the generics by extending them in declaration.

class Test6<T extends Number>{} // we can create objects of Number or it's subclasses(Integer,Byte,Short,Float, Long, Double).

class A{}
class B extends A{}
class C extends A{}

class Test7<T extends A>{} // we can create objects of A,B,C.

class Test2<T, S>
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

// 3. If a generic class is extended by a subclass, then by default Object class is used,otherwise if you specify then specified class is used.

class Test3 extends Test2{}
class Test4 extends Test2<Boolean, String>{}
class Test5<A,B> extends Test2<A,B>{} 

public class Demo2
{
    public static void main(String[] as) 
    {
        // 1. If no parameters are passed, then by default Object class is used
        Test2 t2 = new Test2();

        // 2. We can send multiple parameters in generics.
        Test2<Integer, String> t = new Test2<>();
        t.set(12);
        // t.set(new Integer(11));

        System.out.println(t.get());
    }
}
