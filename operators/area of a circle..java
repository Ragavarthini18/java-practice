import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        final double pie=3.14;
        int r=sc.nextInt();
        double circle=(pie*r*r);
        System.out.println(circle);
    }
}