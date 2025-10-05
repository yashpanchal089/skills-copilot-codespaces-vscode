import java.util.Scanner;

public class EvenOdd{
    public static void main(String[] args){
       

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if (age%2==0){
            System.out.println("You're Adult");
        } else {
            System.out.println("You're in minor");
        }
        sc.close();
    }
}