package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Questionnaire extends Announcement {
  private final Map<String, Integer> votes = new LinkedHashMap<>();
  private final Set<Integer> voters = new HashSet<>();

  public Questionnaire(String question, List<String> options) {
    super(question, "", Category.QUESTIONNAIRE);

    if (options != null) {
      for (String option : options) {
        String clean = option.trim();
        if (!clean.isEmpty() && !votes.containsKey(clean)) {
          votes.put(clean, 0);
        }
      }
    }

    if (votes.size() < 2) {
      throw new IllegalArgumentException("A questionnaire needs at least two options.");
    }
  }

  public List<String> getOptions() {
    return new ArrayList<>(votes.keySet());
  }

  public Map<String, Integer> getVotes() {
    return Collections.unmodifiableMap(votes);
  }

  public boolean hasVoted(int userId) {
    return voters.contains(userId);
  }

  public boolean vote(int userId, int optionIndex) {
    if (voters.contains(userId) || optionIndex < 0 || optionIndex >= votes.size()) {
      return false;
    }

    String option = getOptions().get(optionIndex);
    votes.put(option, votes.get(option) + 1);
    voters.add(userId);
    return true;
  }

  @Override
  public void display() {
    printWrapped("Question", getTitle());
    System.out.println("Votes:");
    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
      System.out.printf("%s - %d%n", entry.getKey(), entry.getValue());
    }
  }
}
