package model;

import java.time.LocalDate;

public abstract class Announcement {
  private String title;
  private String details;
  private LocalDate date;
  private Category category;

  protected void printWrapped(String label, String text) {
    final int width = 52;
    final String prefix = String.format("%-11s", label + ":");
    final String blankPrefix = " ".repeat(prefix.length());
    String[] words = text.split("\\s+");
    String line = prefix;

    for (String word : words) {
      if (line.equals(prefix)) {
        line = line + word;
      } else if (line.length() + 1 + word.length() <= width) {
        line = line + " " + word;
      } else {
        System.out.println(line);
        line = blankPrefix + word;
      }
    }

    if (!line.equals(prefix)) {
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
    printWrapped("Title", title);
    System.out.printf("%-11s%s%n", "Date:", date);
    printWrapped("Details", details);
  }
}
