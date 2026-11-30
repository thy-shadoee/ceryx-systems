package model;

public enum Role {
  STUDENT(1, "Student"), OFFICER(2, "Officer"), ADMIN(3, "Admin");

  private final int level;
  private final String label;

  Role(int level, String label) {
    this.level = level;
    this.label = label;
  }

  public boolean hasAtLeast(Role other) {
    return this.level >= other.level;
  }

  public String label() {
    return label;
  }
}
