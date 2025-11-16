import java.util.Scanner;
public class PastPresentFuture{
    public static void main(String[] args){
    // create a Scanner to read user input from the console
    Scanner input = new Scanner(System.in);
            // program selection variable
            int program;
            // Print a decorative boxed menu for clarity
            System.out.println("+-------------------------------------------+");
            System.out.println("|              Choose a program             |");
            System.out.println("+-------------------------------------------+");
            System.out.println("| 1) PastPresentFuture                      |");
            System.out.println("| 2) AcmePay                                |");
            System.out.println("| 3) CellPhoneService                       |");
            System.out.println("| 4) HundredPesoBillGame                    |");
            System.out.println("| 5) TimeCalculator                         |");
            System.out.println("+-------------------------------------------+");
            System.out.print("Enter choice (1-5): ");
            program = input.nextInt();

            switch(program){
            case 1: 
                // Subprogram 1: Past/Present/Future date checker
                int year; // user-entered year
                int month; // user-entered month
                int day; // user-entered day
                System.out.println("Enter a year");
                year = input.nextInt();
                System.out.println("Enter a month [1-12]");
                month = input.nextInt();
                System.out.println("Enter a day [1-31]");
                day = input.nextInt();
                // compare year and month to hard-coded current values (2025, month 10)
                if(year==2025){
                    System.out.println("its the current year");
                } else{
                    System.out.println("not this year");
                }
                if(month==10){
                    System.out.println("its the current month");
                } else if(month>10){
                    System.out.println("in a later month this year");
                } else if(month<10){
                    System.out.println("in an earlier month");
                }
                
                break;
                // end of PastPresentFuture

          case 2:
             // Subprogram 2: AcmePay payroll calculator
                System.out.print("Enter hours worked: ");
                double hoursWorked = input.nextDouble(); // total hours worked
                System.out.print("Enter shift (1, 2, or 3): ");
                int shift = input.nextInt(); // shift determines hourly rate
        
                double hourlyRate = 0;
                switch (shift) {
                case 1:
                    hourlyRate = 17.0;
                    break;
                case 2:
                    hourlyRate = 18.50;
                    break;
                case 3:
                    hourlyRate = 22.0;
                    break;
                    default:
                    System.out.println("Invalid shift. Please enter 1, 2, or 3.");
            }
        
   
                // calculate regular and overtime hours
                double regularHours;
                double overtimeHours;
                if (hoursWorked > 40) {
                    // first 40 hours are regular, rest are overtime
                    regularHours = 40;
                    overtimeHours = hoursWorked - 40;
                } else {
                    regularHours = hoursWorked;
                    overtimeHours = 0;
                }
                // compute pay amounts
                double regularPay = regularHours * hourlyRate;
                double overtimePay = overtimeHours * (1.5 * hourlyRate);
                double grossPay = regularPay + overtimePay;
                double retirementDeduction = 0; // default no deduction
                // for shifts 2 and 3, offer retirement plan contribution
                if (shift == 2 || shift == 3){
                    System.out.println("Do you want to contribute 3% of your gross pay to retirement? ([1]yes/[2]no)");
                    int contribute = input.nextInt();
                    if (contribute == 1) {
                        retirementDeduction = 0.03 * grossPay;
                    } else {
                        retirementDeduction = 0;
                    }
                    double netPay = grossPay - retirementDeduction;

                    // print the payroll summary
                    System.out.println("Hours worked: " + hoursWorked);
                    System.out.println("Shift: " + shift);
                    System.out.println("Hourly pay rate: $" + hourlyRate);
                    System.out.println("Regular pay: $" + regularPay);
                    System.out.println("Overtime pay: $" + overtimePay);
                    System.out.println("Total pay (regular + overtime): $" + grossPay);
                    System.out.println("Retirement deduction: $" + retirementDeduction);
                    System.out.println("Net pay: $" + netPay);
                }
                break;
            
            case 3:
                System.out.print("Enter maximum monthly talk minutes: ");
                int minutes = input.nextInt();
                System.out.print("Enter maximum monthly text messages: ");
                int texts = input.nextInt();
                System.out.print("Enter maximum monthly gigabytes of data: ");
                double data = input.nextDouble();
        
                if (data > 0) {
                    if (data <= 3) {
                    System.out.println("Recommended Plan: E at $79 per month.");
                    } 
                    else {
                    System.out.println("Recommended Plan: F at $87 per month.");
                    }
                } 
                else if (minutes >= 500) {
                    if (texts <= 100) {
                        System.out.println("Recommended Plan: C at $61 per month.");
                    } 
                    else {
                        System.out.println("Recommended Plan: D at $70 per month.");
                    }
                } 
                else if (minutes < 500 && texts > 0) {
                    System.out.println("Recommended Plan: B at $55 per month.");
                } 
                else {
                    System.out.println("Recommended Plan: A at $49 per month.");
                }
                break;

            case 4:
                System.out.print("Enter number of 1 Peso coins: ");
                int num1 = input.nextInt();
                System.out.print("Enter number of 5 Peso coins: ");
                int num5 = input.nextInt();
                System.out.print("Enter number of 10 Peso coins: ");
                int num10 = input.nextInt();
                System.out.print("Enter number of 20 Peso coins: ");
                int num20 = input.nextInt();
                System.out.print("Enter number of 50 Peso bills: ");
                int num50 = input.nextInt();
        
                int total = (1 * num1) + (5 * num5) + (10 * num10) + (20 * num20) + (50 * num50);
        
                if (total == 100) {
                    System.out.println("Congratulations! You have exactly 100 Pesos.");
                } 
                else if (total > 100) {
                    System.out.println("The amount is more than 100 Pesos.");
                } 
                else {
                System.out.println("The amount is less than 100 Pesos.");
                }
                break;
                
            case 5:
                System.out.print("Enter the number of seconds: ");
                int seconds = input.nextInt();
        
                if (seconds >= 86400) {
                int days = seconds / 86400;
                System.out.println(seconds + " seconds is equal to " + days + " day(s).");
                } 
                else if (seconds >= 3600) {
                int hours = seconds / 3600;
                System.out.println(seconds + " seconds is equal to " + hours + " hour(s).");
                } 
                else if (seconds >= 60) {
                int Minutes = seconds / 60;
                System.out.println(seconds + " seconds is equal to " + Minutes + " minute(s).");
                } 
                else {
                System.out.println(seconds + " seconds is less than a minute.");
                }
                break;
            default:
                System.out.println("Invalid program selection.");
                break;
        }
    }
}
