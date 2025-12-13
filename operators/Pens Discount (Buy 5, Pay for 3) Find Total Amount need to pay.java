import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int pp=sc.nextInt();
        int tp=sc.nextInt();
        int ta=pp*(tp-(tp/5)*2);
        System.out.println(ta);
    }
}
