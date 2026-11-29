package ui;

import service.AnnouncementManager;

public class ViewAnnouncementsAction implements MenuItem {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input = new ConsoleInput();

  public ViewAnnouncementsAction(AnnouncementManager announcementManager) {
    this.announcementManager = announcementManager;
  }

  @Override
  public String label() {
    return "View Announcements";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      System.out.println("ANNOUNCEMENTS");
      System.out.println("Latest Announcement:\n");
      if (announcementManager.getAll().isEmpty()) {
        System.out.println("There are no announcements yet.");
      } else {
        announcementManager.getLatest().display();
      }

      System.out.println("\n(1) View More");
      System.out.println("(2) Back");
      int choice = input.readInt();
      switch (choice) {
        case 1:
          System.out.println("Not implemented yet.");
          break;
        case 2:
          running = false;
          break;
        default:
          break;
      }
    }
  }
}
