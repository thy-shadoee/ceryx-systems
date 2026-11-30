package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Fee extends Announcement {
  private double amount;
  private LocalDate dueDate;

  public Fee(String title,
             String details,
             double amount,
             LocalDate dueDate) {
     super(title, details, Category.FEE);
     this.amount = amount;
     this.dueDate = dueDate;
  }

  public double getAmount() {
    return amount;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  @Override
  public void edit(Announcement draft) {
    Fee source = (Fee) draft;
    super.edit(draft);
    this.amount = source.getAmount();
    this.dueDate = source.getDueDate();
  }

  @Override
  public void display() {
    super.display();
    System.out.println("Amount: " + amount);
    System.out.println("Due Date: " + dueDate);
    long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    if (daysLeft < 0) {
      System.out.println("Overdue by " + Math.abs(daysLeft) + " day(s).");
    } else if (daysLeft == 0) {
      System.out.println("Due today.");
    } else {
      System.out.println("Days Left: " + daysLeft);
    }
  }
}
