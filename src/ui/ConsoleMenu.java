package ui;

public final class ConsoleMenu {
  private ConsoleMenu() {
  }

  public static void heading(String title) {
    System.out.println();
    System.out.println(title);
  }

  public static void option(int number, String label) {
    System.out.printf("(%d) %s%n", number, label);
  }

  public static void prompt() {
    System.out.print(": ");
  }

  public static void invalid() {
    System.out.println("Invalid option.");
  }
}
