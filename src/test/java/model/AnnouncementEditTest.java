package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class AnnouncementEditTest {
  @Test
  void eventEditUpdatesTitleAndDetails() {
    Event event = new Event("Old", "Old details");

    event.edit(new Event("New", "New details"));

    assertEquals("New", event.getTitle());
    assertEquals("New details", event.getDetails());
    assertEquals(Category.EVENT, event.getCategory());
  }

  @Test
  void deadlineEditUpdatesSubjectAndDueDate() {
    Deadline deadline = new Deadline("Old", "Old details", "OOP 101", LocalDate.now());
    LocalDate newDueDate = LocalDate.now().plusDays(3);

    deadline.edit(new Deadline("New", "New details", "DB 101", newDueDate));

    assertEquals("New", deadline.getTitle());
    assertEquals("New details", deadline.getDetails());
    assertEquals("DB 101", deadline.getSubject());
    assertEquals(newDueDate, deadline.getDueDate());
  }

  @Test
  void feeEditUpdatesAmountAndDueDate() {
    Fee fee = new Fee("Old", "Old details", 100.00, LocalDate.now());
    LocalDate newDueDate = LocalDate.now().plusDays(3);

    fee.edit(new Fee("New", "New details", 250.50, newDueDate));

    assertEquals("New", fee.getTitle());
    assertEquals("New details", fee.getDetails());
    assertEquals(250.50, fee.getAmount());
    assertEquals(newDueDate, fee.getDueDate());
  }
}
