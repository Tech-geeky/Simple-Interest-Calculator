import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the principal amount: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter the time in years: ");
        double time = scanner.nextDouble();

        double interestRate;
        if (principal > 10000) 
        {
            interestRate = 0.10; 
        } 
        else if (principal >= 5000) 
        { 
            interestRate = 0.08; 
        } 
        else 
        {
            interestRate = 0.05; 
        }

        
        double simpleInterest = principal * time * interestRate;
        System.out.println("The calculated simple interest is: " + simpleInterest);
        scanner.close();
    }
}
