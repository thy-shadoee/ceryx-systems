package ui;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Announcement;
import model.Deadline;
import model.Event;
import model.Fee;
import model.Questionnaire;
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

  private List<String> parseChoices(String raw) {
    List<String> choices = new ArrayList<>();
    for (String part : raw.split(",")) {
      String choice = part.trim();
      if (!choice.isEmpty() && !choices.contains(choice)) {
        choices.add(choice);
      }
    }
    return choices;
  }

  public void postNewQuestionnaire() {
    System.out.print("Enter question: ");
    String question = input.readLine();
    System.out.print("Enter choices (comma-separated): ");
    List<String> choices = parseChoices(input.readLine());

    if (question.isBlank() || choices.size() < 2) {
      System.out.println("A questionnaire needs a question and at least two choices.");
      return;
    }

    Questionnaire questionnaire = new Questionnaire(question, choices);

    System.out.println("\nNew Announcement Draft:\n");
    questionnaire.display();
    if (confirmAction("Is this correct")) {
      announcementManager.add(questionnaire);
      System.out.println("Announcement posted.");
    }
  }

  public void newAnnouncement() {
    ConsoleMenu.heading("CHOOSE A CATEGORY");
    ConsoleMenu.option(1, "EVENT");
    ConsoleMenu.option(2, "DEADLINE");
    ConsoleMenu.option(3, "FEE");
    ConsoleMenu.option(4, "QUESTIONNAIRE");
    ConsoleMenu.footer();
    ConsoleMenu.prompt();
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
      case 4:
        postNewQuestionnaire();
        break;
      default:
        ConsoleMenu.invalid();
    }
  }

  public void editAnnouncement() {
    List<Announcement> announcements = announcementManager.getAll();

    if (announcements.isEmpty()) {
      System.out.println("There are no announcements to edit.");
      return;
    }

    ConsoleMenu.heading("CHOOSE AN ANNOUNCEMENT TO EDIT");
    for (int i = 0; i < announcements.size(); i++) {
      ConsoleMenu.option(i + 1, announcements.get(i).getTitle());
    }
    ConsoleMenu.footer();
    ConsoleMenu.prompt();

    int index = input.readInt();
    if (index < 1 || index > announcements.size()) {
      ConsoleMenu.invalid();
      return;
    }

    Announcement selected = announcements.get(index - 1);
    System.out.println("Current announcement:");
    selected.display();

    String title = input.readOrKeep(selected instanceof Questionnaire
                                      ? "Enter new question (blank to keep): "
                                      : "Enter new title (blank to keep): ",
                                    selected.getTitle());
    String details = input.readOrKeep("Enter new details (blank to keep): ", selected.getDetails());

    Announcement draft;
    if (selected instanceof Deadline) {
      Deadline deadline = (Deadline) selected;
      String subject = input.readOrKeep("Enter new subject (blank to keep): ", deadline.getSubject());
      LocalDate dueDate = input.readDateOrKeep("Enter new due date (YYYY-MM-DD, blank to keep): ",
                                               deadline.getDueDate());
      draft = new Deadline(title, details, subject, dueDate);
    } else if (selected instanceof Fee) {
      Fee fee = (Fee) selected;
      double amount = input.readDoubleOrKeep("Enter new fee (blank to keep): ", fee.getAmount());
      LocalDate dueDate = input.readDateOrKeep("Enter new due date (YYYY-MM-DD, blank to keep): ",
                                               fee.getDueDate());
      draft = new Fee(title, details, amount, dueDate);
    } else if (selected instanceof Questionnaire) {
      Questionnaire questionnaire = (Questionnaire) selected;
      draft = new Questionnaire(title, questionnaire.getOptions());
    } else {
      draft = new Event(title, details);
    }

    System.out.println("\nUpdated Announcement Draft:\n");
    draft.display();

    if (confirmAction("Save changes")) {
      selected.edit(draft);
      System.out.println("Announcement updated.");
    }
  }

  public void deleteAnnouncement() {
    List<Announcement> announcements = announcementManager.getAll();

    if (announcements.isEmpty()) {
      System.out.println("There are no announcements to delete.");
      return;
    }

    ConsoleMenu.heading("CHOOSE AN ANNOUNCEMENT TO DELETE");
    for (int i = 0; i < announcements.size(); i++) {
      ConsoleMenu.option(i + 1, announcements.get(i).getTitle());
    }
    ConsoleMenu.footer();
    ConsoleMenu.prompt();

    int index = input.readInt();
    if (index < 1 || index > announcements.size()) {
      ConsoleMenu.invalid();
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
      ConsoleMenu.heading("MANAGE ANNOUNCEMENTS");
      ConsoleMenu.option(1, "New Announcement");
      ConsoleMenu.option(2, "Edit Announcement");
      ConsoleMenu.option(3, "Delete Announcement");
      ConsoleMenu.option(4, "Back");
      ConsoleMenu.footer();
      ConsoleMenu.prompt();
      int choice = input.readInt();
      switch (choice) {
        case 1:
          newAnnouncement();
          break;
        case 2:
          editAnnouncement();
          break;
        case 3:
          deleteAnnouncement();
          break;
        case 4:
          running = false;
          break;
        default:
          ConsoleMenu.invalid();
          break;
      }
    }
  }
}
