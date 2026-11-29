package model;

import java.time.LocalDate;

public class Announcement {
   private String title;
   private String details;
   private LocalDate date;
   private Category category;

   public Announcement(String title,
                       String details,
                       Category category) {
     this.title = title;
     this.details = details;
     this.date = LocalDate.now();
     this.category = category;
   }

   public String getTitle() {
      return this.title;
   }

   public Category getCategory() {
      return this.category;
   }

   public String getDetails() {
      return this.details;
   }

   public LocalDate getDatePosted() {
      return this.date;
   }
}
