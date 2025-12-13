import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int mp=sc.nextInt();
        int tm=sc.nextInt();
        int ta=mp*(tm-(tm/4));
        System.out.println(ta);
    }
}
