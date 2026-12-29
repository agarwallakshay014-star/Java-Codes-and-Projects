import java.util.*;
public class Level519 
{
    public static void main(String args[])
    {
        String validuser = "admin123";
        String validpass = "adminJi";

        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if ((validuser.equals(username))  && (validpass.equals(password)) )
        {
            System.out.print("Login Successful!!");
        }
        else
        {
            System.out.print("Enter Correct Credentials!!");
        }
    }
}

