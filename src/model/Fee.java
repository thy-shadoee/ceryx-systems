package model;

import java.time.LocalDate;

public class Fee extends Announcement {
  private double fee;
  private LocalDate dueDate;

  public Fee(String title,
             String details,
             double fee,
             String dueDate) {
     super(title, details, Category.FEES);
     this.dueDate = LocalDate.parse(dueDate);
  }

  public double getFee() {
    return fee;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }
}
