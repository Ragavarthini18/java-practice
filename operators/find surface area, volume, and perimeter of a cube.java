import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        final double pie=3.14;
        int a=sc.nextInt();
        double sa=6*a*a;
        double v=a*a*a;
        double p=12*a;
        System.out.println("Surface area:"+sa);
        System.out.println("Volume:"+v);
        System.out.println("Perimeter:"+p);
        
        
    }
}