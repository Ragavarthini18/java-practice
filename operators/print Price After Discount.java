import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double price=sc.nextDouble();
        double discount=sc.nextDouble();
        double a=price-(price*discount/100);
        System.out.println(a);
        
        
    }
}
