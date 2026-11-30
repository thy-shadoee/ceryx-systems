package ui;

public final class ConsoleMenu {
  private static final int WIDTH = 52;

  private ConsoleMenu() {
  }

  public static void heading(String title) {
    System.out.println();
    String label = " " + title + " ";
    System.out.println("┌" + label + "─".repeat(Math.max(0, WIDTH - label.length() - 2)) + "┐");
  }

  public static void line(String text) {
    String content = text == null ? "" : text;
    int max = WIDTH - 4;
    if (content.length() > max) {
      content = content.substring(0, max);
    }
    System.out.printf("│ %-" + max + "s │%n", content);
  }

  public static void separator() {
    line("─".repeat(WIDTH - 4));
  }

  public static void option(int number, String label) {
    line("(" + number + ") " + label);
  }

  public static void tableRow(String first, String second, String third) {
    line(String.format("%-4s %-16s %-16s", first, second, third));
  }

  public static void detail(String label, String value) {
    line(String.format("%-10s %s", label + ":", value));
  }

  public static void prompt() {
    System.out.print(": ");
  }

  public static void invalid() {
    System.out.println("Invalid option.");
  }

  public static void footer() {
    System.out.println("└" + "─".repeat(WIDTH - 2) + "┘");
  }
}
