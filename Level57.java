import java.util.*;

public class Level57
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Character: ");
        String c = sc.nextLine();

        char ch = c.charAt(0);

        if (ch == 'a' ||ch== 'i' ||ch== 'e' ||ch== 'o' || ch=='u' ||ch== 'A' ||ch== 'E' ||ch== 'I' ||ch== 'O' || ch=='U')
        {
            System.out.print("Vowel");
        }
        else
        {
            System.out.print("Consonant");
        }
    }
}