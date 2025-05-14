# Create Event

## 1. Primary Actor and Goals

**Event Planner**
- Wants to easily create and publish events to the campus calendar
- Aims to promote student engagement by ensuring event details are accessible and accurate

## 2. Other Stakeholders and Their Goals

- **Student**: Wants to view and attend upcoming events with accurate, detailed information
- **VSA**: Wants to ensure that the campus calendar remains a reliable and useful source of information

## 3. Preconditions

- The user has selected the "Event Planner" role from the home screen
- The planner knows their organization's PIN and successfully logs in
- The planner has all required details:
    - Organization name
    - Event title
    - Location
    - Date
    - Time
    - Optional: Description

## 4. Postconditions

- The event is successfully stored in Firestore under the selected organization
- The event becomes viewable in the main student dashboard under the "Events This Week" section
- The organization’s event list is updated

## 5. Casual-Level Workflow

```plantuml
@startuml
skin rose

title Create Event (Casual Level)

|#lightblue|Event Planner|
|#palegreen|App|
|Event Planner|
start
:Select "Create Event";
|App|
:Display event creation form;

|Event Planner|
:Enter event details \n(organization, title, location, date, time, description);

|App|
:Add event to database;
:Show confirmation message;

stop
@enduml

```
## 5. Sequence Diagram 

```plantuml
@startuml
hide footbox
skin rose

actor "Event Planner" as planner
participant "UI" as ui
participant ": Controller" as controller
participant ": Event Database" as event_db
participant "Event" as event

planner -> ui: Select "Create Event"
ui -> controller: openEventForm()
controller -> ui: displayEventForm()


planner -> ui: Enter event details
ui -> controller: submitEvent(org, title, location, date, time, description)

controller -> event: new Event(org, title, location, date, time, description)

controller -> event_db: addEventToOrganization(event)
event_db --> controller: confirm event added

controller --> ui: display confirmation

@enduml



