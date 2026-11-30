package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Deadline extends Announcement {
  private String subject;
  private LocalDate dueDate;

  public Deadline(String title,
                  String details,
                  String subject,
                  LocalDate dueDate) {
     super(title, details, Category.DEADLINE);
     this.subject = subject;
     this.dueDate = dueDate;
  }

  public String getSubject() {
     return this.subject;
  }

  public LocalDate getDueDate() {
     return this.dueDate;
  }

  @Override
  public void edit(Announcement draft) {
     Deadline source = (Deadline) draft;
     super.edit(draft);
     this.subject = source.getSubject();
     this.dueDate = source.getDueDate();
  }

  @Override
  public void display() {
    super.display();
    System.out.printf("%-11s%s%n", "Subject:", subject);
    System.out.printf("%-11s%s%n", "Due Date:", dueDate);
    long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    if (daysLeft < 0) {
      System.out.printf("%-11s%s%n", "Days Left:", "Overdue by " + Math.abs(daysLeft) + " day(s).");
    } else if (daysLeft == 0) {
      System.out.printf("%-11s%s%n", "Days Left:", "Due today.");
    } else {
      System.out.printf("%-11s%s%n", "Days Left:", daysLeft);
    }
  }
}
