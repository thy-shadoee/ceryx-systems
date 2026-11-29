package ui;

import service.AnnouncementManager;

public class ManageAnnouncementsAction implements MenuItem {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input = new ConsoleInput();

  public ManageAnnouncementsAction(AnnouncementManager announcementManager) {
    this.announcementManager = announcementManager;
  }

  @Override
  public String label() {
    return "Manage Announcements";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      System.out.println("MANAGE ANNOUNCEMENTS");
      System.out.println("\n(1) New Announcement");
      System.out.println("(2) Edit Announcement");
      System.out.println("(3) Archive Announcement");
      System.out.println("(4) Back");
      int choice = input.readInt();
      switch (choice) {
        case 1:
        case 2:
        case 3:
          System.out.println("Not implemented yet.");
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
