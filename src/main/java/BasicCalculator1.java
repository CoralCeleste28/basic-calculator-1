import java.util.Scanner;
public class BasicCalculator1 {
    public static void main(String[] args) {

        // Declare variables
        double num1;
        double num2;
        double finalCalculation;

        Scanner scanner = new Scanner(System.in);
        // making a scanner named scanner = makes a scanner that can read lines

        System.out.print("Enter first number: ");
        num1 = Double.parseDouble(scanner.nextLine());
        // variable = Getting the double format of the scanner that is reading the next line
        // (the next line is being scanned and turned into a double)
        // THE ABOVE TWO LINES MEAN THE SAME THING BUT IN A DIFFERENT ORDER

        System.out.print("Enter second number: ");
        num2 = Double.parseDouble(scanner.nextLine());

        System.out.print(""" 
        Possible Calculations:
                (A)dd
                (S)ubtract
                (M)ultiply
                (D)ivide
                Please select an option:  """); // You can make a multi-line String with """
        char formulaChoice = scanner.nextLine().charAt(0);
        // Read the next line and convert index 0 into a char
        finalCalculation = num1 * num2;
        // Sets a variable to the result of num1 * num2
        System.out.println("Answer: " + finalCalculation);
        // Show final calculation
    }

}
