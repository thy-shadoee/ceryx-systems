package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import model.Announcement;
import model.Event;
import model.Questionnaire;
import org.junit.jupiter.api.Test;

class AnnouncementManagerTest {
  @Test
  void startsWithDemoAnnouncements() {
    assertEquals(3, new AnnouncementManager().getAll().size());
  }

  @Test
  void addStoresAnnouncementAsLatest() {
    AnnouncementManager manager = new AnnouncementManager();
    Announcement added = new Event("Added", "Details");

    manager.add(added);

    assertEquals(4, manager.getAll().size());
    assertSame(added, manager.getLatest());
  }

  @Test
  void removeUsesOneBasedIndex() {
    AnnouncementManager manager = new AnnouncementManager();
    Announcement first = manager.getAll().get(0);

    manager.remove(1);

    assertEquals(2, manager.getAll().size());
    assertTrue(manager.getAll().stream().noneMatch(first::equals));
  }

  @Test
  void searchMatchesTitleDetailsAndExtraFields() {
    AnnouncementManager manager = new AnnouncementManager();

    List<Announcement> byTitle = manager.search("OOP");
    List<Announcement> byDetails = manager.search("MEDICAL");
    List<Announcement> bySubject = manager.search("OOP 101");
    List<Announcement> byAmount = manager.search("200");

    assertEquals(1, byTitle.size());
    assertEquals("OOP Final Project", byTitle.get(0).getTitle());
    assertEquals(1, byDetails.size());
    assertEquals(1, bySubject.size());
    assertEquals("OOP Final Project", bySubject.get(0).getTitle());
    assertEquals(1, byAmount.size());
    assertEquals("Student Membership Fee", byAmount.get(0).getTitle());
    assertTrue(manager.search("missing").isEmpty());
  }

  @Test
  void searchMatchesQuestionnaireQuestion() {
    AnnouncementManager manager = new AnnouncementManager();
    manager.add(new Questionnaire("Party food?", List.of("Chicken", "Burger")));

    List<Announcement> byQuestion = manager.search("PARTY");
    List<Announcement> byOption = manager.search("CHICKEN");

    assertEquals(1, byQuestion.size());
    assertEquals("Party food?", byQuestion.get(0).getTitle());
    assertEquals(1, byOption.size());
    assertEquals("Party food?", byOption.get(0).getTitle());
  }

  @Test
  void getLatestReturnsNullWhenEmpty() {
    AnnouncementManager manager = new AnnouncementManager();
    manager.remove(1);
    manager.remove(1);
    manager.remove(1);

    assertNull(manager.getLatest());
  }

  @Test
  void sortedListsContainAllAnnouncements() {
    AnnouncementManager manager = new AnnouncementManager();
    manager.add(new Event("Added", "Details"));

    assertEquals(4, manager.getSortedByDate(true).size());
    assertEquals(4, manager.getSortedByDate(false).size());
    assertSame(manager.getLatest(), manager.getSortedByDate(true).get(0));
  }
}
