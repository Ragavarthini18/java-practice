import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double far=sc.nextInt();
        double cel=(far-32)*5/9;
        System.out.println(cel);
        
    }
}