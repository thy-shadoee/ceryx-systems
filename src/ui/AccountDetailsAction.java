package ui;

import model.User;

public class AccountDetailsAction implements MenuItem {
  private final User user;

  public AccountDetailsAction(User user) {
    this.user = user;
  }

  @Override
  public String label() {
    return "Account Details";
  }

  @Override
  public void execute() {
    ConsoleMenu.heading("ACCOUNT DETAILS");
    ConsoleMenu.detail("ID", String.valueOf(user.getId()));
    ConsoleMenu.detail("Username", user.getUsername());
    ConsoleMenu.detail("Role", user.getRole().label());
    ConsoleMenu.footer();
  }
}
