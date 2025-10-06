import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Principle: ");
        int principle = scanner.nextInt();
        System.out.print("Annual Interest Rate: ");
        float interestRate = scanner.nextFloat() / 100;     // Dividing by 100 to convert the percentage into the actual rate
        System.out.print("Period(Years): ");
        int years = scanner.nextInt();

        float Mortgage = 0.0F;      //Variable to store the final value of the Mortgage
        interestRate /= 12;     //Saving the monthly interest Rate
        Mortgage = (float) (principle * (interestRate * (Math.pow(1 + interestRate, (float)years * 12))) / (Math.pow(1 + interestRate,
                years * 12) - 1));      //Formula to calculate Mortgage

        System.out.println("Mortgage: "+NumberFormat.getCurrencyInstance().format(Mortgage));  //The final value of the Mortgage
    }
}