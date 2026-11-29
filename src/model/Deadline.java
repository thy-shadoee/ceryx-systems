package model;

import java.time.LocalDate;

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
}
