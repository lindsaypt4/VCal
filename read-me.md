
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