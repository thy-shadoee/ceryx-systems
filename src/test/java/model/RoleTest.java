package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RoleTest {
  @Test
  void higherRolesIncludeLowerRoles() {
    assertTrue(Role.ADMIN.hasAtLeast(Role.OFFICER));
    assertTrue(Role.ADMIN.hasAtLeast(Role.STUDENT));
    assertTrue(Role.OFFICER.hasAtLeast(Role.OFFICER));
  }

  @Test
  void lowerRolesDoNotIncludeHigherRoles() {
    assertFalse(Role.STUDENT.hasAtLeast(Role.OFFICER));
    assertFalse(Role.OFFICER.hasAtLeast(Role.ADMIN));
  }

  @Test
  void rolesHaveDisplayLabels() {
    assertEquals("Student", Role.STUDENT.label());
    assertEquals("Officer", Role.OFFICER.label());
    assertEquals("Admin", Role.ADMIN.label());
  }
}
