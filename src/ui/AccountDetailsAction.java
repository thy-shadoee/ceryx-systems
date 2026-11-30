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
    System.out.printf("ID: %d%n", user.getId());
    System.out.printf("Username: %s%n", user.getUsername());
    System.out.printf("Role: %s%n", user.getRole().label());
  }
}
