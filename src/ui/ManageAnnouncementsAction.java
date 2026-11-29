package ui;

import java.time.LocalDate;
import java.util.List;

import model.Announcement;
import model.Deadline;
import model.Event;
import model.Fee;
import service.AnnouncementManager;

public class ManageAnnouncementsAction implements MenuItem {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input;

  public ManageAnnouncementsAction(AnnouncementManager announcementManager,
                                   ConsoleInput input) {
    this.announcementManager = announcementManager;
    this.input = input;
  }

  public boolean confirmAction(String question) {
    System.out.println();
    System.out.print(question + "? (Y/n): ");
    char choice = input.readChar();
    if (choice == 'N' || choice == 'n') {
      return false;
    }
    return true;
  }

  public void postNewEvent() {
    String title;
    String details;
    System.out.print("Enter title: ");
    title = input.readLine();
    System.out.print("Enter details: ");
    details = input.readLine();

    System.out.println("\nNew Announcement Draft:\n");
    Event event = new Event(title, details);
    event.display();
    if (confirmAction("Is this correct")) {
      announcementManager.add(event);
      System.out.println("Announcement posted.");
    }
  }

  public void postNewDeadline() {
    String title;
    String details;
    String subject;
    LocalDate dueDate;

    System.out.print("Enter title: ");
    title = input.readLine();
    System.out.print("Enter details: ");
    details = input.readLine();
    System.out.print("Enter subject: ");
    subject = input.readLine();
    System.out.print("Enter due date (YYYY-MM-DD): ");
    dueDate = input.readDate();

    System.out.println("\nNew Announcement Draft:\n");
    Deadline deadline = new Deadline(title, details, subject, dueDate);
    deadline.display();
    if (confirmAction("Is this correct")) {
      announcementManager.add(deadline);
      System.out.println("Announcement posted.");
    }

  }

  public void postNewFee() {
    double amount;
    String title;
    String details;
    LocalDate dueDate;

    System.out.print("Enter title: ");
    title = input.readLine();
    System.out.print("Enter details: ");
    details = input.readLine();
    System.out.print("Enter fee: ");
    amount = input.readDouble("Invalid input. Enter a price (ex. 10.50)");
    System.out.print("Enter due date (YYYY-MM-DD): ");
    dueDate = input.readDate();

    System.out.println("\nNew Announcement Draft:\n");
    Fee fee = new Fee(title, details, amount, dueDate);
    fee.display();
    if (confirmAction("Is this correct")) {
      announcementManager.add(fee);
      System.out.println("Announcement posted.");
    }

  }

  public void newAnnouncement() {
    System.out.println("Choose a category:");
    System.out.println("(1) NEWS / EVENT");
    System.out.println("(2) DEADLINE");
    System.out.println("(3) FEE");
    System.out.print(": ");
    int choice = input.readInt();
    switch (choice) {
      case 1:
        postNewEvent();
        break;
      case 2:
        postNewDeadline();
        break;
      case 3:
        postNewFee();
        break;
      default:
        System.out.println("Invalid option.");
    }
  }

  public void deleteAnnouncement() {
    List<Announcement> announcements = announcementManager.getAll();

    if (announcements.isEmpty()) {
      System.out.println("There are no announcements to delete.");
      return;
    }

    System.out.println("Choose an announcement to delete:");
    for (int i = 0; i < announcements.size(); i++) {
      System.out.printf("(%d) %s%n", i + 1, announcements.get(i).getTitle());
    }
    System.out.print(": ");

    int index = input.readInt();
    if (index < 1 || index > announcements.size()) {
      System.out.println("Invalid choice.");
      return;
    }

    if (confirmAction("Delete '" + announcements.get(index - 1).getTitle() + "'")) {
      announcementManager.remove(index);
      System.out.println("Announcement deleted.");
    }
  }

  @Override
  public String label() {
    return "Manage Announcements";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      System.out.println("MANAGE ANNOUNCEMENTS");
      System.out.println("\n(1) New Announcement");
      System.out.println("(2) Edit Announcement");
      System.out.println("(3) Delete Announcement");
      System.out.println("(4) Back");
      int choice = input.readInt();
      switch (choice) {
        case 1:
          newAnnouncement();
          break;
        case 2:
          System.out.println("Not implemented yet.");
          break;
        case 3:
          deleteAnnouncement();
          break;
        case 4:
          running = false;
          break;
        default:
          System.out.println("Invalid option.");
          break;
      }
    }
  }
}
