import java.util.Scanner;
import java.time.LocalDate;  // For handling dates in Subprogram 1

public class miniproject {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;  // Loop control variable

        while (running) {
            System.out.println("Menu:");
            System.out.println("[1] Subprogram 1 - PastPresentFuture");
            System.out.println("[2] Subprogram 2 - AcmePay");
            System.out.println("[3] Subprogram 3 - CellPhoneService");
            System.out.println("[4] Subprogram 4 - HundredPesoBillGame");
            System.out.println("[5] Subprogram 5 - TimeCalculator");
            System.out.println("[6] Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();  // Get user choice
            
            switch (choice) {  // Switch statement to handle menu options
                case 1:
                    pastPresentFuture();
                    break;
                case 2:
                    acmePay();
                    break;
                case 3:
                    cellPhoneService();
                    break;
                case 4:
                    hundredPesoBillGame();
                    break;
                case 5:
                    timeCalculator();
                    break;
                case 6:
                    running = false;  // Exit the loop
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Subprogram 1: PastPresentFuture
    static void pastPresentFuture() {
        Scanner scanner = new Scanner(System.in);
        int today = 14;
        int currentYear = 2025;
        int currentMonth = 10; // October
        
        System.out.print("Enter the month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Enter the day: ");
        int day = scanner.nextInt();  // Not used in comparison, but prompted as per requirements
        System.out.print("Enter the year: ");
        int year = scanner.nextInt();
        
        if (year < currentYear || year > currentYear) {
            System.out.println("The entered date is not this year.");
        } else if (month < currentMonth) {
            System.out.println("The entered date is in an earlier month this year.");
        } else if (month > currentMonth) {
            System.out.println("The entered date is in a later month this year.");
        } else {
            System.out.println("The entered date is this month.");
        }
    }

    // Subprogram 2: AcmePay
    static void acmePay() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter hours worked: ");
        double hoursWorked = scanner.nextDouble();
        System.out.print("Enter shift (1, 2, or 3): ");
        int shift = scanner.nextInt();
        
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
                System.out.println("Invalid shift. Assuming shift 1.");
                hourlyRate = 17.0;
        }
        
   
    double regularHours;
    double overtimeHours;
    if (hoursWorked > 40) {
        regularHours = 40;
        overtimeHours = hoursWorked - 40;
    } else {
        regularHours = hoursWorked;
        overtimeHours = 0;
    }
    double regularPay = regularHours * hourlyRate;
    double overtimePay = overtimeHours * (1.5 * hourlyRate);
        double grossPay = regularPay + overtimePay;
        double retirementDeduction = 0;
        
        if ((shift == 2 || shift == 3) && askYesNo(scanner, "Elect retirement plan? (yes/no): ")) {
            retirementDeduction = 0.03 * grossPay;  // 3% deduction
        }
        
        double netPay = grossPay - retirementDeduction;
        
        System.out.println("Hours worked: " + hoursWorked);
        System.out.println("Shift: " + shift);
        System.out.println("Hourly pay rate: $" + hourlyRate);
        System.out.println("Regular pay: $" + regularPay);
        System.out.println("Overtime pay: $" + overtimePay);
        System.out.println("Total pay (regular + overtime): $" + grossPay);
        System.out.println("Retirement deduction: $" + retirementDeduction);
        System.out.println("Net pay: $" + netPay);
    }

    // Helper method for yes/no input
    static boolean askYesNo(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String response = scanner.next().toLowerCase();
        return response.equals("yes");
    }

    // Subprogram 3: CellPhoneService
    static void cellPhoneService() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter maximum monthly talk minutes: ");
        int minutes = scanner.nextInt();
        System.out.print("Enter maximum monthly text messages: ");
        int texts = scanner.nextInt();
        System.out.print("Enter maximum monthly gigabytes of data: ");
        double data = scanner.nextDouble();
        
        if (data > 0) {
            if (data <= 3) {
                System.out.println("Recommended Plan: E at $79 per month.");
            } else {
                System.out.println("Recommended Plan: F at $87 per month.");
            }
        } else if (minutes >= 500) {
            if (texts <= 100) {
                System.out.println("Recommended Plan: C at $61 per month.");
            } else {
                System.out.println("Recommended Plan: D at $70 per month.");
            }
        } else if (minutes < 500 && texts > 0) {
            System.out.println("Recommended Plan: B at $55 per month.");
        } else {
            System.out.println("Recommended Plan: A at $49 per month.");
        }
    }

    // Subprogram 4: HundredPesoBillGame
    static void hundredPesoBillGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of 1 Peso coins: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter number of 5 Peso coins: ");
        int num5 = scanner.nextInt();
        System.out.print("Enter number of 10 Peso coins: ");
        int num10 = scanner.nextInt();
        System.out.print("Enter number of 20 Peso coins: ");
        int num20 = scanner.nextInt();
        System.out.print("Enter number of 50 Peso bills: ");
        int num50 = scanner.nextInt();
        
        int total = (1 * num1) + (5 * num5) + (10 * num10) + (20 * num20) + (50 * num50);
        
        if (total == 100) {
            System.out.println("Congratulations! You have exactly 100 Pesos.");
        } else if (total > 100) {
            System.out.println("The amount is more than 100 Pesos.");
        } else {
            System.out.println("The amount is less than 100 Pesos.");
        }
    }

    // Subprogram 5: TimeCalculator
    static void timeCalculator() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of seconds: ");
        int seconds = scanner.nextInt();
        
        if (seconds >= 86400) {
            int days = seconds / 86400;
            System.out.println(seconds + " seconds is equal to " + days + " day(s).");
        } else if (seconds >= 3600) {
            int hours = seconds / 3600;
            System.out.println(seconds + " seconds is equal to " + hours + " hour(s).");
        } else if (seconds >= 60) {
            int minutes = seconds / 60;
            System.out.println(seconds + " seconds is equal to " + minutes + " minute(s).");
        } else {
            System.out.println(seconds + " seconds is less than a minute.");
        }
    }
} 
