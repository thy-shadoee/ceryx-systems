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
      System.out.println("There are no members yet.");
      return;
    }

    for (User member : members) {
      System.out.printf("(%d) %s - %s%n",
                        member.getId(),
                        member.getUsername(),
                        member.getRole().label());
    }
  }
}
