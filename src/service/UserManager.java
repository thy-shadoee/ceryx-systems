package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Admin;
import model.Officer;
import model.Role;
import model.Student;
import model.User;

/**
 * UserManager
 */
public class UserManager {
  private final CredentialsValidator validator = new CredentialsValidator();
  private final List<User> users = new ArrayList<>();
  private int nextId = 1;
  private User currentUser;

  public UserManager() {
    // Demo Accounts
    users.add(new Student(nextId++, "user", "password"));
    users.add(new Officer(nextId++, "officer", "officer1234"));
    users.add(new Admin(nextId++, "admin", "admin1234"));
  }

  public User getCurrentUser() {
    return currentUser;
  }

  public List<User> getUsers() {
    return Collections.unmodifiableList(users);
  }

  private User findUserByUsername(String username) {
    for (User user : users) {
      if (user.getUsername().equals(username)) {
        return user;
      }
    }
    return null;
  }

  private User findUserById(int id) {
    for (User user : users) {
      if (user.getId() == id) {
        return user;
      }
    }
    return null;
  }

  public boolean register(String username, String password) {
    String cleanUsername = validator.cleanUsername(username);
    if (!validator.isValidUsername(cleanUsername)) {
      System.out.println("Registration failed: Username must not be empty.");
      return false;
    }

    if (!validator.isValidPassword(password)) {
      System.out.println("Registration failed: Password must have at least eight (8) characters.");
      return false;
    }

    if (findUserByUsername(cleanUsername) != null) {
      System.out.println("Registration failed: This username is already taken.");
      return false;
    }

    users.add(new Student(nextId, cleanUsername, password));
    nextId++;
    return true;
  }

  public boolean login(String username, String password) {
    User user = findUserByUsername(validator.cleanUsername(username));
    if (user != null && user.matchesPassword(password)) {
      currentUser = user;
      return true;
    }

    return false;
  }

  public boolean changeRole(int id, Role role) {
    if (role == null) {
      return false;
    }

    for (int i = 0; i < users.size(); i++) {
      User user = users.get(i);
      if (user.getId() == id) {
        User updated = user.withRole(role);
        users.set(i, updated);
        if (currentUser != null && currentUser.getId() == id) {
          currentUser = updated;
        }
        return true;
      }
    }
    return false;
  }

  public boolean setPassword(int id, String password) {
    if (!validator.isValidPassword(password)) {
      return false;
    }

    User user = findUserById(id);
    if (user == null) {
      return false;
    }

    user.setPassword(password);
    return true;
  }

  public boolean removeUser(int id) {
    User user = findUserById(id);
    if (user == null) {
      return false;
    }

    users.remove(user);
    if (currentUser != null && currentUser.getId() == id) {
      currentUser = null;
    }
    return true;
  }

  public void logout() {
    this.currentUser = null;
  }
}
