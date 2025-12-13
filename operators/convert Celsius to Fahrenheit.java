import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double cel=sc.nextInt();
        double far=(cel*9/5)+32;
        System.out.println(far);
        
    }
}