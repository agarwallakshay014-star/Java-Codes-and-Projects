import java.util.*;

public class str12
{
    public static void main(String args[])
    {
        Scanner  sc = new Scanner (System.in);
        System.out.print("Enter Sentence of atleast 10 words: ");
        String sentence = sc.nextLine();

        String name = sentence.substring(8,sentence.length());
        System.out.print("The Substring is: ");
        System.out.print(name);
    }
}