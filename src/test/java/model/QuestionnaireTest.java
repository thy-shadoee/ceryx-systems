package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class QuestionnaireTest {
  @Test
  void startsWithZeroVotesForEachOption() {
    Questionnaire questionnaire = new Questionnaire("Party food?", List.of("Chicken", "Burger"));

    assertEquals(List.of("Chicken", "Burger"), questionnaire.getOptions());
    assertEquals(Map.of("Chicken", 0, "Burger", 0), questionnaire.getVotes());
  }

  @Test
  void voteIncrementsSelectedOption() {
    Questionnaire questionnaire = new Questionnaire("Party food?", List.of("Chicken", "Burger"));

    assertTrue(questionnaire.vote(1, 0));
    assertEquals(1, questionnaire.getVotes().get("Chicken"));
    assertEquals(0, questionnaire.getVotes().get("Burger"));
  }

  @Test
  void sameUserCannotVoteTwice() {
    Questionnaire questionnaire = new Questionnaire("Party food?", List.of("Chicken", "Burger"));

    assertTrue(questionnaire.vote(1, 0));
    assertFalse(questionnaire.vote(1, 1));
    assertEquals(1, questionnaire.getVotes().get("Chicken"));
    assertEquals(0, questionnaire.getVotes().get("Burger"));
  }

  @Test
  void invalidOptionIsRejected() {
    Questionnaire questionnaire = new Questionnaire("Party food?", List.of("Chicken", "Burger"));

    assertFalse(questionnaire.vote(1, -1));
    assertFalse(questionnaire.vote(1, 2));
    assertFalse(questionnaire.hasVoted(1));
  }

  @Test
  void blankAndDuplicateOptionsAreIgnored() {
    Questionnaire questionnaire = new Questionnaire("Party food?",
                                                    List.of("Chicken", " Chicken ", "", "Burger"));

    assertEquals(List.of("Chicken", "Burger"), questionnaire.getOptions());
  }

  @Test
  void requiresAtLeastTwoOptions() {
    assertThrows(IllegalArgumentException.class,
                 () -> new Questionnaire("Party food?", List.of("Chicken")));
  }
}
