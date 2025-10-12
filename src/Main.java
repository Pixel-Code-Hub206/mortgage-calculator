import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final byte MONTHS_IN_YEAR = 12;     //Constants with clear names for fixed values - Months and percentage
        final byte PERCENT = 100;

        Scanner scanner = new Scanner(System.in);       //Scanner for User-Input

        int principle = 0;

        while(true){
            System.out.print("Principle ($1K - $1M): ");
            principle = scanner.nextInt();
            if(principle >= 1000 && principle <= 1_000_000)     //If the correct amount is entered
                break;
            System.out.println("Enter a value between 1000 and 1000000.");
        }

        float annualInterestRate = 0.0F;
        while (true){
            System.out.print("Annual Interest Rate: ");
            annualInterestRate = scanner.nextFloat();
            if(annualInterestRate > 0 && annualInterestRate <= 30)
                break;
            System.out.println("Enter a value greater than 0 and less than or equals to 30");
        }
        float monthlyInterest = annualInterestRate / MONTHS_IN_YEAR / PERCENT;     // Dividing by 100 to convert the percentage into the actual rate

        byte years = 0;
        while(true){
            System.out.print("Period(Years): ");
            years = scanner.nextByte();
            if(years > 0 && years <= 30)
                break;
            System.out.println("Enter a value between 1 and 30");
        }
        int numberOfPayments = years * MONTHS_IN_YEAR;      //The total/overall number of payments to be done

        double Mortgage = (principle *
                (monthlyInterest * (Math.pow(1 + monthlyInterest, numberOfPayments))) /
                (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));      //Formula to calculate Mortgage

        String mortgageFormated = NumberFormat.getCurrencyInstance().format(Mortgage);
        System.out.println("Mortgage: " + mortgageFormated);  //The final value of the Mortgage
    }
}