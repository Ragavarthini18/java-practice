import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double r=sc.nextDouble();
        double h=sc.nextDouble();
        final double pie=3.14;
        double sa=2*pie*r*(h+r);
        double vol=pie*r*r*h;
        System.out.println("Area:"+sa);
        System.out.println("Volume:"+vol);
        
    }
}
