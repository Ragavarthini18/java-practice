import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();
        int days=sc.nextInt();;
        int salary=amount*days;
        System.out.println(salary);
    }
}
