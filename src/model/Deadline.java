package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Deadline extends Announcement {
   private String subject;
   private LocalDate dueDate;

   public Deadline(String title,
                   String details,
                   String subject,
                   String dueDate) {
      super(title, details, Category.DEADLINE);
      this.subject = subject;
      this.dueDate = LocalDate.parse(dueDate);
   }

   public String getSubject() {
      return this.subject;
   }

   public LocalDate getDueDate() {
      return this.dueDate;
   }

   @Override
   public void display() {
     super.display();
     System.out.println("Subject: " + subject);
     System.out.println("Due Date: " + dueDate);
     System.out.println("Days Left: " + ChronoUnit.DAYS.between(LocalDate.now(), dueDate));
   }
}
