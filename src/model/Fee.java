package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Fee extends Announcement {
  private double amount;
  private LocalDate dueDate;

  public Fee(String title,
             String details,
             double amount,
             String dueDate) {
     super(title, details, Category.FEES);
     this.amount = amount;
     this.dueDate = LocalDate.parse(dueDate);
  }

  public double getAmount() {
    return amount;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  @Override
  public void display() {
    super.display();
    System.out.println("Amount: " + amount);
    System.out.println("Due Date: " + dueDate);
    System.out.println("Days Left: " + ChronoUnit.DAYS.between(LocalDate.now(), dueDate));
  }
}
