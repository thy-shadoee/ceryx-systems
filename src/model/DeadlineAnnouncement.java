package model;

public class DeadlineAnnouncement extends Announcement {
   private String subject;
   private String dueDate;

   public DeadlineAnnouncement(String title,
                               String details,
                               String date,
                               String subject,
                               String dueDate) {
      super(title, details, date, AnnouncementCategory.DEADLINE);
      this.subject = subject;
      this.dueDate = dueDate;
   }

   public String getSubject() {
      return this.subject;
   }

   public String getDueDate() {
      return this.dueDate;
   }
   @Override 
   public void displayAnnouncement() {
      super.displayAnnouncement();
      System.out.println("Subject: " + this.subject);
      System.out.println("Due Date: " + this.dueDate);
   }
}
