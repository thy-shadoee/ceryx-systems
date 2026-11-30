package ui;

import java.util.List;

import model.User;
import service.AnnouncementManager;
import service.UserManager;

public class Dashboard {
  private final AnnouncementManager announcementManager;
  private final UserManager userManager;
  private final ConsoleInput input;

  public Dashboard(AnnouncementManager announcementManager,
                   UserManager userManager,
                   ConsoleInput input) {
    this.announcementManager = announcementManager;
    this.userManager = userManager;
    this.input = input;
  }

  public void greetUser() {
    User currentUser = userManager.getCurrentUser();
    if (currentUser == null) {
      return;
    }
    System.out.printf("\nWelcome, %s!\n", currentUser.getUsername());
  }

  public void showLatestAnnouncement() {
    System.out.println("Latest Announcement:\n");
    if (announcementManager.getAll().isEmpty()) {
      System.out.println("There are no announcements yet.");
    } else {
      announcementManager.getLatest().display();
    }
  }

  public void showMenu() {
    User currentUser = userManager.getCurrentUser();
    if (currentUser == null) {
      return;
    }

    MenuActionFactory factory = new MenuActionFactory(announcementManager, input, currentUser, userManager);
    List<MenuItem> menuItems = factory.createMenuFor(currentUser);

    showLatestAnnouncement();

    ConsoleMenu.heading("MAIN MENU");
    for (int i = 0; i < menuItems.size(); i++) {
      ConsoleMenu.option(i + 1, menuItems.get(i).label());
    }
    ConsoleMenu.footer();
    ConsoleMenu.prompt();

    int choice = input.readInt();
    if (choice >= 1 && choice <= menuItems.size()) {
      menuItems.get(choice - 1).execute();
    } else {
      ConsoleMenu.invalid();
    }
  }
}
