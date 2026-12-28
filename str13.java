
public class str13
{
    public static void main(String args[])
    {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        //char at index 0

        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0,'S');
        System.out.println(sb);

        //Insert
        sb.insert(0,'T');
        System.out.println(sb);

        sb.insert(2,'A');
        System.out.println(sb);

        //delete the extra 'A'
        sb.delete(2,3);
        System.out.println(sb);

        sb.delete(1,2);
        sb.delete(2,3);

        System.out.println(sb);

        


        
    }
}