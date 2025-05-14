
# Read me 
Our first prototype implements two use cases: create event & find event. 
To run the prototype, run the main method in the Main class. You will be asked
if you are a student or an event planner. Our prototype accounts for incorrect inputs, and will
ask you to retype. 

So far, when a student actor searches for an orgainzation, results will only show
for two organizations: Coding Club & Music Society (derived from a sample database class with an arraylist of those orgs and corresponding events). 
For the actual app, we will flesh out a database of most/all of Vassar's student organizations + events. After 
searching for an organization, a list of that org's event details will show up indicating each event's title, location, date, & time. 

From the event planner perspective, you can create a new event for an organization. After successful event creation, the event is added to the 
sampledatabase arraylist. This can be seen through logging in as a student actor again and searching for the newly created org/event. 

# Read me: Phase 3 
For this iteration, our app's functionality is limited to only viewing organizations and events (student users) or creating an event and viewing the created event (event planner user).

 Upon opening the app, users are greeted with a home screen where they can choose to enter either the student view or the event planner view.

If the student view is selected, users are directed to a dashboard that displays a sample list of student organizations and a sample list of upcoming events. Although the events and organizations are static in this version, they will be interactable in following iterations (i.e., users can scroll through and click on the organization and event cards to see further details).

If the event planner view is selected, users are taken to a screen where they can create a new event by filling out relevant details, including the organization name, event title, location, date, time, and an optional description. While event data is not yet stored persistently, the user interface and form logic for event creation are fully implemented.

In the next iteration, we plan to add search functionality so students can look up organizations by name using a SearchView. We also intend to implement subscription capabilities, allowing students to follow specific organizations and toggle their dashboard to only view events from those they’ve subscribed to. Additionally, we aim to make the organization cards in the RecyclerView clickable so users can interact with them for more detailed information or actions.

# Read me: Phase 4 (Final)
## Introduction
**VCalendar** is a student-built Android application designed for the Vassar College community. It helps students stay informed about campus organizations and events, while also enabling event planners to efficiently create and manage upcoming events.

---

##  Features

### Dual User Roles
Upon launching the app, users can choose to enter as either:

- **Student** – Access a streamlined dashboard view of all campus organizations and upcoming events.
- **Event Planner** – Enter a secure PIN to access organization-specific tools for event creation and management.

---

###  Student View

- View a **dashboard** with:
    - A list of **all campus organizations**
    - A list of **upcoming events for the week**
- **Toggle** to filter and show only **subscribed organizations** and their events.
- Use the **SearchView** to filter organizations or events by name.
- Tap on an **organization** to:
    - View its description
    - **Subscribe** to it
- Tap on an **event** to:
    - View detailed event information (location, time, hosting org, etc.)

---

### Event Planner View

- Enter your **organization's PIN** to access the event planner dashboard.
- View a list of **events created by your organization**.
- Tap **Create Event** to open a form and submit new events.
    - New events are stored and displayed via **Firestore** for all users to see.

---

## Limitations

- **No user login or authentication system**:
    - Subscription data is not saved once the app is closed and reopened.
    - There are no user accounts or persistent profiles.
- **Limited security**:
    - Event planner access relies on a simple PIN, with no multi-factor authentication.
    - Unauthorized users could access planner features if they obtain an org's PIN.
- **No admin or moderation features**:
    - All created events are publicly visible with no approval or moderation pipeline.
- **No offline functionality**:
    - Event data depends on Firestore and requires internet access.

## Notes

- The pre-loaded list of events will only show up for the week of May 5 - May 10 (because the events recycler view shows up on a weekly basis). To view the preloaded list of events, you can uncomment the filter function for the events recycler view. 
- The pins for each organization to enter as an event planner can be found in the CSV file. 
