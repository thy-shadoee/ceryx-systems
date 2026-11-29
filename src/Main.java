import service.AnnouncementManager;
import service.UserManager;
import ui.ConsoleInput;
import ui.Dashboard;
import ui.LoginMenu;

public class Main {
  public static void main(String[] args) {
    AnnouncementManager announcementManager = new AnnouncementManager();
    UserManager userManager = new UserManager();
    ConsoleInput input = new ConsoleInput();
    LoginMenu loginMenu = new LoginMenu(userManager, input);
    Dashboard db = new Dashboard(announcementManager, userManager, input);
    while (loginMenu.display()) {
      db.greetUser();
      while (userManager.getCurrentUser() != null) {
        db.showMenu();
      }
    }
  }
}
