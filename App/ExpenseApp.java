package App;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ExpenseApp {
  Scanner sc = new Scanner(System.in);
  private ArrayList<Expense> expenses = new ArrayList<>();
  private HashMap<String, Double> categoryTotal = new HashMap<>();
  private static final String FILE_NAME = "Expenses.txt";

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

  //Upgrades
  public void saveToFile() {
    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for(Expense e : expenses) {
          writer.write(e.toFileString());
          writer.newLine();
        }

        writer.close();
        System.out.println("Data Saved Successfully");

    } catch (IOException e) {
      System.out.println("Error saving file");
    }
  }

  //Upgrades
  public void loadFromFile() {
    try {
      BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
      String line;

      while((line = reader.readLine()) != null) {
        String[] text = line.split(",");

        if(text.length != 3) {
          System.out.println("Skipping Invalid Line: " + line);
          continue;
        }

        try{
          String title = text[0];
          String category = text[1];
          Double cost = Double.parseDouble(text[2]);

          expenses.add(new Expense(title, category, cost));
        } 
        catch(NumberFormatException e) {
          System.out.println("Invalid Number Format in line: " + line);
        }
      }
      System.out.println("Successfully loaded the data");
      reader.close();
    } 
    catch (IOException e) {
      System.out.println("Error occured while loading");
    }
  }

  public void clearAllData() {
    expenses.clear();

    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        writer.write("");
        writer.close();

        System.out.println("All Data cleared Successfully..");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
