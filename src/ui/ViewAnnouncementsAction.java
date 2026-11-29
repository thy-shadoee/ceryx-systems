package ui;

import java.util.List;

import model.Announcement;
import service.AnnouncementManager;

public class ViewAnnouncementsAction implements MenuItem {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input;

  public ViewAnnouncementsAction(AnnouncementManager announcementManager,
                                 ConsoleInput input) {
    this.announcementManager = announcementManager;
    this.input = input;
  }

  public void showNewestFirst() {
    for (Announcement announcement : announcementManager.getSortedByDate(true)) {
      announcement.display();
      System.out.println("---");
    }
  }

  public void showOldestFirst() {
    for (Announcement announcement : announcementManager.getSortedByDate(false)) {
      announcement.display();
      System.out.println("---");
    }
  }

  public void searchAnnouncements() {
    System.out.print("Enter keyword: ");
    String keyword = input.readLine();

    List<Announcement> results = announcementManager.search(keyword);
    if (results.isEmpty()) {
      System.out.println("No announcements match '" + keyword + "'.");
      return;
    }

    System.out.println("Search Results: \n");
    for (Announcement announcement : results) {
      announcement.display();
      System.out.println("---");
    }
  }

  @Override
  public String label() {
    return "View More Announcements";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      System.out.println("ANNOUNCEMENTS");

      if (announcementManager.getAll().isEmpty()) {
        System.out.println("There are no announcements to display.");
        running = false;
        return;
      }

      System.out.println("(1) Newest First");
      System.out.println("(2) Oldest First");
      System.out.println("(3) Search");
      System.out.println("(4) Back");
      System.out.print(": ");
      int choice = input.readInt();
      switch (choice) {
        case 1:
          showNewestFirst();
          break;
        case 2:
          showOldestFirst();
          break;
        case 3:
          searchAnnouncements();
          break;
        case 4:
          running = false;
          break;
        default:
          break;
      }
    }
  }
}
