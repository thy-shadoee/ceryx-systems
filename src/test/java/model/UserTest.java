package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UserTest {
  @Test
  void exposesIdentityAndRole() {
    Student student = new Student(7, "student", "password");

    assertEquals(7, student.getId());
    assertEquals("student", student.getUsername());
    assertEquals(Role.STUDENT, student.getRole());
  }

  @Test
  void passwordCanBeCheckedAndChanged() {
    Student student = new Student(1, "student", "password");

    assertTrue(student.matchesPassword("password"));
    assertFalse(student.matchesPassword("wrong"));

    student.setPassword("newpassword");

    assertTrue(student.matchesPassword("newpassword"));
    assertFalse(student.matchesPassword("password"));
  }

  @Test
  void withRolePreservesIdentityAndPassword() {
    Student student = new Student(4, "student", "password");

    User promoted = student.withRole(Role.OFFICER);

    assertTrue(promoted instanceof Officer);
    assertEquals(4, promoted.getId());
    assertEquals("student", promoted.getUsername());
    assertEquals(Role.OFFICER, promoted.getRole());
    assertTrue(promoted.matchesPassword("password"));
  }
}
