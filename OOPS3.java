
class Shop
{
    String name;
    String Address;

    public void printname()
    {
        System.out.println("Name of Shop is : "+(this.name));
    }

    public void printAddress()
    {
        System.out.println("Address is: "+(this.Address));
    }
}

public class OOPS3
{
    public static void main(String args[])
    {
        Shop Shop1 = new Shop();
        Shop1.name = "Unique Solutions";
        Shop1.Address = "Murlipura";

        Shop Shop2 = new Shop();
        Shop2.name = "Khandelwal Granite";
        Shop2.Address = "Jhotwara";

        Shop1.printname();
        Shop1.printAddress();
        Shop2.printname();
        Shop2.printAddress();
    }

}