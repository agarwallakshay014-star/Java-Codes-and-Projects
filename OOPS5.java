
class Cloths
{
    String Type;
    String Brand;
    double Price;

    public void Details()
    {
        System.out.println("Type of Cloth: "+(this.Type));
        System.out.println("Brand of Cloth: "+(this.Brand));
        System.out.println("Price of Cloth: "+(this.Price));
        System.out.println();
    }
}

public class OOPS5
{
    public static void main(String args[])
    {
        Cloths shop1 = new Cloths();
        shop1.Type ="Ladies";
        shop1.Brand = "Dollar";
        shop1.Price = 375;

        Cloths shop2 = new Cloths();
        shop2.Type = "Gents";
        shop2.Brand = "Rupa";
        shop2.Price = 300;

        shop1.Details();
        shop2.Details();


    }
}