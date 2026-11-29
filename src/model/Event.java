package model;

public class Event extends Announcement {
   public Event(String title,
                String details) {
      super(title, details, Category.EVENT);
   }
}
