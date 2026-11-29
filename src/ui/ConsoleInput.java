package ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleInput {
  private final Scanner input = new Scanner(System.in);

  public String readLine() {
    return input.nextLine();
  }

  public char readChar() {
    String line = input.nextLine();
    if (line.isBlank()) {
      return 'Y';
    }
    return line.charAt(0);
  }

  public LocalDate readDate() {
    while (true) {
      try {
        return LocalDate.parse(readLine());
      } catch (DateTimeParseException e) {
        System.out.println("Invalid date. Use YYYY-MM-DD.");
      }
    }
  }

  public double readDouble(String errorMessage) {
    while (!input.hasNextDouble()) {
      System.out.println(errorMessage);
      input.nextLine();
    }

    double value = input.nextDouble();
    input.nextLine();
    return value;
  }

  public int readInt() {
    while (!input.hasNextInt()) {
      System.out.println("Invalid input. Please enter a number.");
      input.nextLine();
    }

    int value = input.nextInt();
    input.nextLine();
    return value;
  }

  public String readOrKeep(String prompt, String currentValue) {
    System.out.print(prompt);
    String value = readLine();
    return value.isBlank() ? currentValue : value;
  }

  public LocalDate readDateOrKeep(String prompt, LocalDate currentValue) {
    while (true) {
      System.out.print(prompt);
      String value = readLine();
      if (value.isBlank()) {
        return currentValue;
      }
      try {
        return LocalDate.parse(value);
      } catch (DateTimeParseException e) {
        System.out.println("Invalid date. Use YYYY-MM-DD.");
      }
    }
  }

  public double readDoubleOrKeep(String prompt, double currentValue) {
    while (true) {
      System.out.print(prompt);
      String value = readLine();
      if (value.isBlank()) {
        return currentValue;
      }
      try {
        return Double.parseDouble(value);
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Enter a price (ex. 10.50)");
      }
    }
  }
}
