package service;

import java.util.ArrayList;
import java.util.List;

import model.Announcement;
import model.Deadline;
import model.Event;
import model.Fee;

public class AnnouncementManager {
  private List<Announcement> announcements = new ArrayList<>();

  public AnnouncementManager() {
    announcements.add(new Event("Blood Donation Event",
                                "Students are encouraged to visit the medical office to learn more."));
    announcements.add(new Fee("Student Membership Fee",
                              "Pay the membership fees before the due date.",
                              200.00,
                              "2026-12-25"));
    announcements.add(new Deadline("OOP Final Project",
                                   "Any papers must be finalized before the upcoming due date.",
                                   "OOP 101",
                                   "2026-12-25"));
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

  public Announcement getLatest() {
    if (announcements.isEmpty()) {
      return null;
    }
    return announcements.getLast();
  }
}
