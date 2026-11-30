package ui;

import java.util.List;

import model.User;
import service.UserManager;

public class ViewMembersAction implements MenuItem {
  private final UserManager userManager;

  public ViewMembersAction(UserManager userManager) {
    this.userManager = userManager;
  }

  @Override
  public String label() {
    return "View Members";
  }

  @Override
  public void execute() {
    List<User> members = userManager.getUsers();

    ConsoleMenu.heading("MEMBERS");
    if (members.isEmpty()) {
      ConsoleMenu.line("There are no members yet.");
      ConsoleMenu.footer();
      return;
    }

    ConsoleMenu.tableRow("ID", "USERNAME", "ROLE");
    ConsoleMenu.separator();
    for (User member : members) {
      ConsoleMenu.tableRow(String.valueOf(member.getId()),
                           member.getUsername(),
                           member.getRole().label());
    }
    ConsoleMenu.footer();
  }
}
