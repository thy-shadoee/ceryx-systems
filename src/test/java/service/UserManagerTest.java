package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
  void registerStoresTrimmedUsername() {
    UserManager manager = new UserManager();

    assertTrue(manager.register("  spaced  ", "password"));
    assertTrue(manager.login("spaced", "password"));
    assertEquals("spaced", manager.getCurrentUser().getUsername());
  }

  @Test
  void getUsersReturnsReadOnlyList() {
    UserManager manager = new UserManager();

    assertEquals(3, manager.getUsers().size());
    assertThrows(UnsupportedOperationException.class, () -> manager.getUsers().clear());
  }

  @Test
  void changeRoleReplacesUserWithNewRole() {
    UserManager manager = new UserManager();

    assertTrue(manager.changeRole(1, Role.OFFICER));
    assertEquals(Role.OFFICER, manager.getUsers().get(0).getRole());
    assertTrue(manager.getUsers().get(0) instanceof Officer);
  }

  @Test
  void changeRoleUpdatesCurrentUser() {
    UserManager manager = new UserManager();
    manager.login("user", "password");

    assertTrue(manager.changeRole(1, Role.ADMIN));
    assertEquals(Role.ADMIN, manager.getCurrentUser().getRole());
    assertTrue(manager.getCurrentUser() instanceof Admin);
  }

  @Test
  void setPasswordChangesLoginCredentials() {
    UserManager manager = new UserManager();

    assertTrue(manager.setPassword(1, "newpassword"));
    assertFalse(manager.login("user", "password"));
    assertTrue(manager.login("user", "newpassword"));
  }

  @Test
  void setPasswordRejectsShortPasswords() {
    UserManager manager = new UserManager();

    assertFalse(manager.setPassword(1, "short"));
    assertTrue(manager.login("user", "password"));
  }

  @Test
  void removeUserDeletesAccount() {
    UserManager manager = new UserManager();

    assertTrue(manager.removeUser(1));
    assertFalse(manager.login("user", "password"));
  }

  @Test
  void removeCurrentUserLogsOut() {
    UserManager manager = new UserManager();
    manager.login("user", "password");

    assertTrue(manager.removeUser(1));
    assertNull(manager.getCurrentUser());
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
