import java.util.Scanner;
public class Main{
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    String b=(a>0)?"Positive":"Negative";
    System.out.println(b);
}
}