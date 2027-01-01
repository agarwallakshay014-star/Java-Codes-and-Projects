class A
{
    public void hi()
    {
        System.out.print("Hi...");
    }
}
class B
{
    public void hi()
    {
        System.err.println("Hi... Class B");
    }
}
public class OOPS13
{
    public static void main(String args[])
    {
        B p = new B();
        p.hi();
        A q = new A();
        q.hi();
    }
}