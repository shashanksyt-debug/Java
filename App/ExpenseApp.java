package App;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ExpenseApp {
  Scanner sc = new Scanner(System.in);
  private ArrayList<Expense> expenses = new ArrayList<>();
  private HashMap<String, Double> categoryTotal = new HashMap<>();

  public void addExpense() {
    System.out.println("Enter the Expense Details: ");

    System.out.print("Enter the Title: ");
    String title = sc.next();

    System.out.print("Enter the Category: ");
    String category = sc.next();

    System.out.print("Enter the Cost: ");
    double cost = sc.nextDouble();

    System.out.println();

    expenses.add(new Expense(title, category, cost));
  }

  public void getTotal() {
    double total = 0.0d;
    for(Expense e : expenses) {
      total += e.getCost();
    }

    System.out.println("Total Cost: " + total);
  }

  public void ViewExpense() {
    if(expenses.isEmpty()) {System.out.println("The list is empty.");}
    else {
      for(Expense e : expenses) {
        System.out.println(e);
      }
    }
  }

  public void showCatergorySummary() {
    HashMap<String, Double> categoryTotal = new HashMap<>();

    for (Expense e : expenses) {
        categoryTotal.put(
            e.getCategory(),
            categoryTotal.getOrDefault(e.getCategory(), 0.0) + e.getCost()
        );
    }

    for (String c : categoryTotal.keySet()) {
        System.out.println(c + ": " + categoryTotal.get(c));
    }
  }
}
