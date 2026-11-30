package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import model.Announcement;
import model.Deadline;
import model.Event;
import model.Fee;
import model.Questionnaire;

public class AnnouncementManager {
  private List<Announcement> announcements = new ArrayList<>();

  public AnnouncementManager() {
    announcements.add(new Event("Blood Donation Event",
                                "Students are encouraged to visit the medical office to learn more."));
    announcements.add(new Fee("Student Membership Fee",
                              "Pay the membership fees before the due date.",
                              200.00,
                              LocalDate.parse("2026-12-25")));
    announcements.add(new Deadline("OOP Final Project",
                                   "Any papers must be finalized before the upcoming due date.",
                                   "OOP 101",
                                   LocalDate.parse("2026-12-25")));
  }

  public void add(Announcement announcement) {
    announcements.add(announcement);
  }

  public void remove(int index) {
    announcements.remove(index - 1);
  }

  public List<Announcement> getAll() {
    return announcements;
  }

  public List<Announcement> search(String keyword) {
    String query = keyword.toLowerCase();
    List<Announcement> results = new ArrayList<>();

    for (Announcement announcement : announcements) {
      String title = announcement.getTitle().toLowerCase();
      String details = announcement.getDetails().toLowerCase();
      String extra = "";

      if (announcement instanceof Deadline) {
        extra = ((Deadline) announcement).getSubject().toLowerCase();
      } else if (announcement instanceof Fee) {
        extra = String.valueOf(((Fee) announcement).getAmount()).toLowerCase();
      } else if (announcement instanceof Questionnaire) {
        extra = String.join(" ", ((Questionnaire) announcement).getOptions()).toLowerCase();
      }

      if (title.contains(query) || details.contains(query) || extra.contains(query)) {
        results.add(announcement);
      }
    }

    return results;
  }

  public Announcement getLatest() {
    if (announcements.isEmpty()) {
      return null;
    }
    return announcements.getLast();
  }

  public List<Announcement> getSortedByDate(boolean newestFirst) {
    List<Announcement> sorted = new ArrayList<>(announcements);
    if (newestFirst) {
      Collections.reverse(sorted);
      sorted.sort(Comparator.comparing(Announcement::getDatePosted).reversed());
    } else {
      sorted.sort(Comparator.comparing(Announcement::getDatePosted));
    }
    return sorted;
  }
}
