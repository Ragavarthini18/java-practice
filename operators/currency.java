import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();
        int n500,n200,n100;
        n500 = amount / 500;
        amount = amount % 500;
        n200 = amount / 200;
        amount = amount % 200;
        n100 = amount / 100;
        amount = amount % 100;
        System.out.println("500 Notes : " + n500);
        System.out.println("200 Notes : " + n200);
        System.out.println("100 Notes : " + n100);

        
    }
}