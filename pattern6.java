import java.util.Scanner;
public class pattern6 {
    //INVERTED & ROTATED HALF-PYRAMID
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
            {
                //spaces
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                //stars
                System.out.print("*"+"");
            }
            System.out.println();
        }
        sc.close();
    }
    
}
