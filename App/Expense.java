package App;

public class Expense {
  final private String title;
  final private String category;
  final private double cost;

  public Expense(String title, String category, double cost) {
    this.title = title;
    this.category = category;
    this.cost = cost;
  }

  double getCost() { return cost; }
  String getCategory() { return category; }
  String getTitle() { return title; }

  @Override
  public String toString() {
    return "Title: " + title + "\n" +
           "Category: " + category + "\n" +
           "Cost: " + cost + "\n";
  }

  //Upgrades
  public String toFileString() {
    return title + "," + category + "," + cost;
  }
}
