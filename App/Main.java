package App;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ExpenseApp app = new ExpenseApp();

      System.out.println("Expense Tracker App");
      while (true) { 
          System.out.println("1. Add Expense");
          System.out.println("2. View Expense");
          System.out.println("3. Total Spending");
          System.out.println("4. View Category Total");
          System.out.println("5. Exit");

          System.out.print("Enter the choice: ");
          int choice = sc.nextInt();

          switch(choice) {
            case 1: app.addExpense();
                    break;
            case 2: app.ViewExpense();
                    break;
            case 3: app.getTotal();
                    break;
            case 4: app.showCatergorySummary();
                    break;
            case 5: System.exit(0);
          }
      }
  }
}
