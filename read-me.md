
# Read me: Phase 2 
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


# Read me: Final Submission
For our final iteration, our app will allow users to view organizations as a student or an event planner. If entering event planner view, the user will be prompted to enter a serial pin for their desired organization. After entering the pin for their organization, they will be led to a dashboard page where they can manage their organization's events (i.e., editing existing events, creating new events, etc.). If entering student view, the user will be be led to a dashboard page where they can view a list of all Vassar student organizations, and events for the upcoming week. 

