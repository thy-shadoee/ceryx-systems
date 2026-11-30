package ui;

import service.UserManager;

/**
 * LoginMenu
 */
public class LoginMenu {
  private UserManager userManager;
  private final ConsoleInput input;

  public LoginMenu(UserManager userManager, ConsoleInput input) {
    this.userManager = userManager;
    this.input = input;
  }

  private void registerUser() {
    System.out.print("Enter username: ");
    String username = input.readLine();
    System.out.print("Enter password: ");
    String password = input.readLine();
    if (userManager.register(username, password)) {
      userManager.login(username, password);
      System.out.println("Registration successful. You are now logged in.");
    }
  }

  private void loginUser() {
    System.out.print("Enter username: ");
    String username = input.readLine();
    System.out.print("Enter password: ");
    String password = input.readLine();
    if (!userManager.login(username, password)) {
      System.out.println("Login failed. Username or password are incorrect.");
      return;
    }
    System.out.println("Login successful.");
  }

  public boolean display() {
    while (userManager.getCurrentUser() == null) {
      ConsoleMenu.heading("CERYX LOGIN");
      ConsoleMenu.option(1, "Register");
      ConsoleMenu.option(2, "Log In");
      ConsoleMenu.option(3, "Exit");
      ConsoleMenu.footer();
      ConsoleMenu.prompt();

      int choice = input.readInt();

      switch (choice) {
        case 1:
          registerUser();
          break;
        case 2:
          loginUser();
          break;
        case 3:
          return false;
        default:
          ConsoleMenu.invalid();
      }
    }

    return true;
  }
}
