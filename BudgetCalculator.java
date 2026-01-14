import java.util.Scanner;
public class BudgetCalculator {
 public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  double income = 0;
  while (income <= 0) {
   try { income = Double.parseDouble(scanner.nextLine()); }
   catch (NumberFormatException e) { System.out.println("Invalid input"); }
  }
 }
}
