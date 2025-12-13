import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double r=sc.nextDouble();
        final double pie=3.14;
        double sa=4*pie*r*r;
        double vol=(4.0/3.0)*pie*r*r*r;
        System.out.println("Area:"+sa);
        System.out.println("Volume:"+vol);
        
    }
}
