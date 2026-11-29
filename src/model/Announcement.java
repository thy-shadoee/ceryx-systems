package model;

public class Announcement {
   private String title;
   private String details;
   private String date;
   private AnnouncementCategory category;

   public Announcement(String title,
                       String details,
                       String date,
                       AnnouncementCategory category) {
     this.title = title;
     this.details = details;
     this.date = date;
     this.category = category;
   }

   public String getTitle() {
      return this.title;
   }

   public AnnouncementCategory getCategory() {
      return this.category;
   }

   public String getDetails() {
      return this.details;
   }

   public String getDatePosted() {
      return this.date;
   }

   public void displayAnnouncement() {
      System.out.println("Title: " + this.title);
      System.out.println("Category: " + String.valueOf(this.category));
      System.out.println("Date Posted: " + this.date);
      System.out.println("Details: " + this.details);
   }
}
