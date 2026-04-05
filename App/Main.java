package App;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ExpenseApp app = new ExpenseApp();
      app.loadFromFile();

      System.out.println("Expense Tracker App");
      while (true) { 
          System.out.println("1. Add Expense");
          System.out.println("2. View Expense");
          System.out.println("3. Total Spending");
          System.out.println("4. View Category Total");
          System.out.println("5. Clear Data");
          System.out.println("6. Exit");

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
            case 5: app.clearAllData();
                    break;
            case 6: app.saveToFile();
                    System.out.println("Data Saved to file..\nExiting..");
                    System.exit(0);
          }
      }
  }
}
