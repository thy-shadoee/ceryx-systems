# ceryx-systems

Stay updated on campus news, subject deadlines, and fees in one place.

> [!NOTE]
> Disclaimer. This project is for educational purposes only and made solely for
> a final project. This program is not designed, tested, or validated for any
> real-world use.

## Ceryx - Classroom Announcement System

### Project Description

CERYX is a console program designed to organize campus and class information in
one place. It allows users to register and log in, view announcements, search
announcements, sort them by date, and participate in questionnaires. Users with
higher roles have additional options for managing announcements, viewing
members, and managing user accounts.

### Current Features

- Student registration and login
- Role-based menus for Students, Officers, and Admins
- Simple sorting features for announcements
- Simple searching function
- Questionnare for students to vote on
- Admin management features

### Technologies Used

- Apache Maven
- Java
- JUnit

### OOP Principles

| OOP Concept   | How it will be used |
| :-------------: | --------------- |
| Abstraction   | Each menu type implements a menu item. It shows the user what action they will do, but will not expose the process behind it. |
| Encapsulation | User and announcement details are kept private, and can only be accessed through getters. It prevents any user from gaining access to them. |
| Inheritence   | Each student role (e.g., Student, Officer) inherits from a base User class. Same goes for Deadlines, Events, and Fees being based from a base Announcement class. |
| Polymorphism  | Deadline, Fees, and Questionnaires override the base display method from Announcement class, which returns different information based on their type. |


### Known Limitations

- Console-Based Interface Only: No graphical user interface (GUI), mobile app,
or web dashboard; all navigation, menus, and outputs occur in a text-based
terminal/console.
- Local / Non-Distributed Execution: Runs locally on a single machine rather
than across networked devices or real-time multi-user sessions. No Real-Time
Notifications or Messaging Integration: Does not send push notifications, SMS,
email alerts, or sync directly with external chat/messaging platforms.
- Simplified Data Persistence: Relies on local in-memory structures or basic
local file/text storage rather than a full relational database or cloud backend
(unless you explicitly build file I/O persistence).
- Basic Authentication & Role Enforcement: Account registration, officer
approval, and role permissions (student, officer, president) are modeled for
academic/console use rather than enterprise-grade cryptography, session
security, or external university SSO integration.
- Announcement & Questionnaire: Focused on viewing, searching, sorting, and
filtering announcements (events, deadlines, fees) and voting in polls not a
full learning management system, automated grading/submission portal, or
real-money payment gateway.
- Manual Officer Workflows: Deadline updates, fee tracking statuses, and role
assignments depend on manual actions by authorized officers/president within
the program.

### Future Improvements

- Implement a database for storing information such as user details,
announcement information, and questionnaire voting.
- A graphical user interface to improve the flow of the program, and expand
functionality.
- Improve authentication and password encryption.
