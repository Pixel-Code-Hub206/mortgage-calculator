import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final byte MONTHS_IN_YEAR = 12;     //Constants with clear names for fixed values - Months and percentage
        final byte PERCENT = 100;

        Scanner scanner = new Scanner(System.in);       //Scanner for User-Input

        System.out.print("Principle: ");
        int principle = scanner.nextInt();

        System.out.print("Annual Interest Rate: ");
        float annualInterestRate = scanner.nextFloat();
        float monthlyInterest = annualInterestRate / MONTHS_IN_YEAR / PERCENT;     // Dividing by 100 to convert the percentage into the actual rate

        System.out.print("Period(Years): ");
        byte years = scanner.nextByte();
        int numberOfPayments = years * MONTHS_IN_YEAR;      //The total/overall number of payments to be done

        double Mortgage = (principle *
                (monthlyInterest * (Math.pow(1 + monthlyInterest, numberOfPayments))) /
                (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));      //Formula to calculate Mortgage

        String mortgageFormated = NumberFormat.getCurrencyInstance().format(Mortgage);
        System.out.println("Mortgage: " + mortgageFormated);  //The final value of the Mortgage
    }
}