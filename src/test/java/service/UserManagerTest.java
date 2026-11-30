package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import model.Admin;
import model.Officer;
import model.Role;
import model.Student;
import org.junit.jupiter.api.Test;

class UserManagerTest {
  @Test
  void demoAccountsLogInWithExpectedRoles() {
    UserManager manager = new UserManager();

    assertTrue(manager.login("user", "password"));
    assertTrue(manager.getCurrentUser() instanceof Student);
    assertEquals(Role.STUDENT, manager.getCurrentUser().getRole());

    assertTrue(manager.login("officer", "officer1234"));
    assertTrue(manager.getCurrentUser() instanceof Officer);
    assertEquals(Role.OFFICER, manager.getCurrentUser().getRole());

    assertTrue(manager.login("admin", "admin1234"));
    assertTrue(manager.getCurrentUser() instanceof Admin);
    assertEquals(Role.ADMIN, manager.getCurrentUser().getRole());
  }

  @Test
  void loginFailsForWrongCredentials() {
    UserManager manager = new UserManager();

    assertFalse(manager.login("user", "wrong"));
    assertFalse(manager.login("missing", "password"));
    assertNull(manager.getCurrentUser());
  }

  @Test
  void registerCreatesStudentAndAllowsLogin() {
    UserManager manager = new UserManager();

    assertTrue(manager.register("newuser", "password"));
    assertTrue(manager.login("newuser", "password"));
    assertEquals("newuser", manager.getCurrentUser().getUsername());
    assertEquals(Role.STUDENT, manager.getCurrentUser().getRole());
  }

  @Test
  void registerRejectsDuplicateUsername() {
    UserManager manager = new UserManager();

    assertFalse(manager.register("user", "password"));
  }

  @Test
  void registerRejectsInvalidCredentials() {
    UserManager manager = new UserManager();

    assertFalse(manager.register("", "password"));
    assertFalse(manager.register("newuser", "short"));
    assertFalse(manager.login("newuser", "short"));
  }

  @Test
  void logoutClearsCurrentUser() {
    UserManager manager = new UserManager();
    manager.login("user", "password");

    manager.logout();

    assertNull(manager.getCurrentUser());
  }
}
