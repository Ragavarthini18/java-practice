import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int people=sc.nextInt();
        int candie=sc.nextInt();
        int equal=people/candie;
        int left=people%candie;
        System.out.println(equal);
        System.out.println(left);
        
        
    }
}
