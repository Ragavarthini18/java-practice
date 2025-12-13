import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int cakes=sc.nextInt();
        int times=sc.nextInt();
        int tcakes=cakes*times;
        System.out.println(tcakes);
    }
}
