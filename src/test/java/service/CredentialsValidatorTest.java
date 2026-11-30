package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CredentialsValidatorTest {
  private final CredentialsValidator validator = new CredentialsValidator();

  @Test
  void cleanUsernameTrimsWhitespace() {
    assertEquals("user", validator.cleanUsername("  user  "));
  }

  @Test
  void cleanUsernameReturnsEmptyForNull() {
    assertEquals("", validator.cleanUsername(null));
  }

  @Test
  void usernameMustNotBeBlank() {
    assertTrue(validator.isValidUsername("user"));
    assertFalse(validator.isValidUsername(""));
    assertFalse(validator.isValidUsername(null));
  }

  @Test
  void passwordMustHaveAtLeastEightCharacters() {
    assertFalse(validator.isValidPassword(null));
    assertFalse(validator.isValidPassword("1234567"));
    assertTrue(validator.isValidPassword("12345678"));
  }
}
