package model;

import java.time.LocalDate;

public abstract class Announcement {
  private String title;
  private String details;
  private LocalDate date;
  private Category category;

  protected void printWrapped(String text) {
    final int width = 72;
    String[] words = text.split("\\s+");
    String line = "";

    for (String word : words) {
      if (line.isEmpty()) {
        line = word;
      } else if (line.length() + 1 + word.length() <= width) {
        line = line + " " + word;
      } else {
        System.out.println(line);
        line = word;
      }
    }

    if (!line.isEmpty()) {
      System.out.println(line);
    }
  }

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

  public void edit(Announcement draft) {
     this.title = draft.getTitle();
     this.details = draft.getDetails();
  }

  public void display() {
    printWrapped("Title: " + title);
    System.out.println("Date Posted: " + date);
    printWrapped("Details: " + details);
  }
}
