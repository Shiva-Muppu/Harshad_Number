import java.util.Scanner;
public class harshad
{
    public static void main(String args[])
    {
        int t,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value:");
        int x=sc.nextInt();
        int y=x;
        while(x>0)
        {
            t=x%10;
            x=x/10;
            sum += t;

        }
        System.out.println(sum);
        if(y%sum==0)
        {
            System.out.println("it is harshad number");
        }
        else
        {
            System.out.println("it is not a harshad number");
        }

    }
}