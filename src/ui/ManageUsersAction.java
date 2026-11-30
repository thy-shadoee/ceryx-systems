package ui;

import java.util.List;

import model.Role;
import model.User;
import service.UserManager;

public class ManageUsersAction implements MenuItem {
  private final UserManager userManager;
  private final ConsoleInput input;

  public ManageUsersAction(UserManager userManager, ConsoleInput input) {
    this.userManager = userManager;
    this.input = input;
  }

  private boolean confirmAction(String question) {
    System.out.print(question + "? (Y/n): ");
    char choice = input.readChar();
    return choice != 'N' && choice != 'n';
  }

  private boolean isCurrentUser(User user) {
    User currentUser = userManager.getCurrentUser();
    return currentUser != null && currentUser.getId() == user.getId();
  }

  private void printUsers(List<User> users) {
    for (User user : users) {
      System.out.printf("(%d) %s - %s%n",
                        user.getId(),
                        user.getUsername(),
                        user.getRole().label());
    }
  }

  private User selectUser(String question) {
    List<User> users = userManager.getUsers();
    if (users.isEmpty()) {
      System.out.println("There are no users to select.");
      return null;
    }

    System.out.println(question);
    printUsers(users);
    System.out.print(": ");

    int choice = input.readInt();
    if (choice < 1 || choice > users.size()) {
      System.out.println("Invalid choice.");
      return null;
    }
    return users.get(choice - 1);
  }

  private Role selectRole() {
    System.out.println("Choose a role:");
    System.out.println("(1) Student");
    System.out.println("(2) Officer");
    System.out.println("(3) Admin");
    System.out.print(": ");

    return switch (input.readInt()) {
      case 1 -> Role.STUDENT;
      case 2 -> Role.OFFICER;
      case 3 -> Role.ADMIN;
      default -> null;
    };
  }

  private void viewUsers() {
    System.out.println("USERS");
    printUsers(userManager.getUsers());
  }

  private void changeUserRole() {
    User selected = selectUser("Choose a user to change role:");
    if (selected == null) {
      return;
    }

    if (isCurrentUser(selected)) {
      System.out.println("You cannot change your own role.");
      return;
    }

    Role role = selectRole();
    if (role == null) {
      System.out.println("Invalid option.");
      return;
    }

    if (selected.getRole() == role) {
      System.out.println("The user already has that role.");
      return;
    }

    if (userManager.changeRole(selected.getId(), role)) {
      System.out.println("Role updated.");
    } else {
      System.out.println("Could not update role.");
    }
  }

  private void resetUserPassword() {
    User selected = selectUser("Choose a user to reset password:");
    if (selected == null) {
      return;
    }

    System.out.print("Enter new password: ");
    String password = input.readLine();

    if (userManager.setPassword(selected.getId(), password)) {
      System.out.println("Password updated.");
    } else {
      System.out.println("Password must have at least eight (8) characters.");
    }
  }

  private void deleteUser() {
    User selected = selectUser("Choose a user to delete:");
    if (selected == null) {
      return;
    }

    if (isCurrentUser(selected)) {
      System.out.println("You cannot delete your own account.");
      return;
    }

    if (confirmAction("Delete '" + selected.getUsername() + "'")) {
      if (userManager.removeUser(selected.getId())) {
        System.out.println("User deleted.");
      } else {
        System.out.println("Could not delete user.");
      }
    }
  }

  @Override
  public String label() {
    return "Manage Users";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      System.out.println("MANAGE USERS");
      System.out.println("\n(1) View Users");
      System.out.println("(2) Change Role");
      System.out.println("(3) Reset Password");
      System.out.println("(4) Delete User");
      System.out.println("(5) Back");
      System.out.print(": ");

      switch (input.readInt()) {
        case 1 -> viewUsers();
        case 2 -> changeUserRole();
        case 3 -> resetUserPassword();
        case 4 -> deleteUser();
        case 5 -> running = false;
        default -> System.out.println("Invalid option.");
      }
    }
  }
}
