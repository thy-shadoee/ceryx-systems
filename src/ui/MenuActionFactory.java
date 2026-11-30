package ui;

import java.util.ArrayList;
import java.util.List;

import model.Role;
import model.User;
import service.AnnouncementManager;
import service.UserManager;

public class MenuActionFactory {
  private final AnnouncementManager announcementManager;
  private final ConsoleInput input;
  private final User currentUser;
  private final UserManager userManager;

  public MenuActionFactory(AnnouncementManager announcementManager,
                           ConsoleInput input,
                           User currentUser,
                           UserManager userManager) {
    this.announcementManager = announcementManager;
    this.input = input;
    this.currentUser = currentUser;
    this.userManager = userManager;
  }

  public MenuItem viewAnnouncements() {
    return new ViewAnnouncementsAction(announcementManager, input, currentUser);
  }

  public MenuItem manageAnnouncements() {
    return new ManageAnnouncementsAction(announcementManager, input);
  }

  public MenuItem manageUsers() {
    return new ManageUsersAction(userManager, input);
  }
  
  public MenuItem viewMembers() {
    return new ViewMembersAction(userManager);
  }

  public MenuItem accountDetails() {
    return new AccountDetailsAction(currentUser);
  }

  public MenuItem logout() {
    return new LogoutAction(userManager::logout);
  }

  public List<MenuItem> createMenuFor(User user) {
    List<MenuItem> items = new ArrayList<>();

    items.add(viewAnnouncements());

    if (user.getRole().hasAtLeast(Role.OFFICER)) {
      items.add(manageAnnouncements());
      items.add(viewMembers());
    }

    if (user.getRole().hasAtLeast(Role.ADMIN)) {
      items.add(manageUsers());
    }

    items.add(accountDetails());
    items.add(logout());

    return items;
  }
}
