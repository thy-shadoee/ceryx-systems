package ui;

import java.util.ArrayList;
import java.util.List;

import model.Announcement;
import model.Questionnaire;
import model.User;
import service.AnnouncementManager;

public class ViewAnnouncementsAction implements MenuItem {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input;
  private final User currentUser;

  public ViewAnnouncementsAction(AnnouncementManager announcementManager,
                                  ConsoleInput input,
                                  User currentUser) {
    this.announcementManager = announcementManager;
    this.input = input;
    this.currentUser = currentUser;
  }

  public void showNewestFirst() {
    for (Announcement announcement : announcementManager.getSortedByDate(true)) {
      announcement.display();
      System.out.println("---");
    }
  }

  public void showOldestFirst() {
    for (Announcement announcement : announcementManager.getSortedByDate(false)) {
      announcement.display();
      System.out.println("---");
    }
  }

  public void searchAnnouncements() {
    System.out.print("Enter keyword: ");
    String keyword = input.readLine();

    List<Announcement> results = announcementManager.search(keyword);
    if (results.isEmpty()) {
      System.out.println("No announcements match '" + keyword + "'.");
      return;
    }

    System.out.println("Search Results: \n");
    for (Announcement announcement : results) {
      announcement.display();
      System.out.println("---");
    }
  }

  public void vote() {
    List<Questionnaire> questionnaires = new ArrayList<>();
    for (Announcement announcement : announcementManager.getAll()) {
      if (announcement instanceof Questionnaire) {
        questionnaires.add((Questionnaire) announcement);
      }
    }

    if (questionnaires.isEmpty()) {
      System.out.println("There are no questionnaires to vote on.");
      return;
    }

    ConsoleMenu.heading("CHOOSE A QUESTIONNAIRE");
    for (int i = 0; i < questionnaires.size(); i++) {
      ConsoleMenu.option(i + 1, questionnaires.get(i).getTitle());
    }
    ConsoleMenu.footer();
    ConsoleMenu.prompt();

    int questionnaireIndex = input.readInt();
    if (questionnaireIndex < 1 || questionnaireIndex > questionnaires.size()) {
      ConsoleMenu.invalid();
      return;
    }

    Questionnaire selected = questionnaires.get(questionnaireIndex - 1);
    selected.display();

    List<String> options = selected.getOptions();
    ConsoleMenu.heading("CHOOSE AN OPTION");
    for (int i = 0; i < options.size(); i++) {
      ConsoleMenu.option(i + 1, options.get(i));
    }
    ConsoleMenu.footer();
    ConsoleMenu.prompt();

    int optionIndex = input.readInt();
    if (selected.vote(currentUser.getId(), optionIndex - 1)) {
      System.out.println("Vote recorded.");
      selected.display();
    } else if (selected.hasVoted(currentUser.getId())) {
      System.out.println("You already voted.");
    } else {
      ConsoleMenu.invalid();
    }
  }

  @Override
  public String label() {
    return "View More Announcements";
  }

  @Override
  public void execute() {
    boolean running = true;
    while (running) {
      ConsoleMenu.heading("ANNOUNCEMENTS");

      if (announcementManager.getAll().isEmpty()) {
        System.out.println("There are no announcements to display.");
        running = false;
        return;
      }

      ConsoleMenu.option(1, "Newest First");
      ConsoleMenu.option(2, "Oldest First");
      ConsoleMenu.option(3, "Search");
      ConsoleMenu.option(4, "Vote");
      ConsoleMenu.option(5, "Back");
      ConsoleMenu.footer();
      ConsoleMenu.prompt();
      int choice = input.readInt();
      switch (choice) {
        case 1:
          showNewestFirst();
          break;
        case 2:
          showOldestFirst();
          break;
        case 3:
          searchAnnouncements();
          break;
        case 4:
          vote();
          break;
        case 5:
          running = false;
          break;
        default:
          ConsoleMenu.invalid();
      }
    }
  }
}
