//creating a simple HelloWorld class to get started
import java.util.Scanner;
public class HelloWorld{
    public static void main(String[] args){
        System.out.println("Hello world");
        //now going to show some type casting
        double pi = 3.145;
        int ipi = (int)pi;

        //Going to do some user input and give a value to it
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your favorite number: ");
        double favNum = sc.nextDouble();
        System.out.println("Your favorite number is: " + favNum);
        //creating list of valid numbers
        enum ValidNames {stevie,james,doe}
        ValidNames pick;
        pick = ValidNames.stevie;
        System.out.println(pick);

    }
}
