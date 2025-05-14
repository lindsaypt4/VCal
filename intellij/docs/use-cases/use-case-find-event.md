# Find Event

## 1. Primary Actor and Goals

**Student**
- Wants to browse and discover events relevant to their interests
- Needs the ability to filter events by subscription or search criteria
- Expects a clear and intuitive interface for event discovery

## 2. Other Stakeholders and Their Goals

- **Event Planner**: Wants events to be easily discoverable and attended
- **VSA (Vassar Student Association)**: Wants campus events to be accessible and well-organized for students

## 3. Preconditions

- The app has launched and the user has selected the "Student" role
- Events have been created by event planners and stored in the Firestore database
- A list of organizations and events is accessible

## 4. Postconditions

- The student is shown a filtered or full list of events
- The student may tap an event to view detailed information
- The student may view events from their subscribed organizations only (optional toggle)

## 5. Casual-Level Workflow

```plantuml
@startuml

skin rose

title Find Events (Casual Level)

|#application|Student|
|#technology|App|

|App|
start
:Display all organizations and upcoming events;

|Student|
if (Toggle 'Subscribed Only') then (yes)
  :View events from subscribed organizations;
endif

:Type in search bar;
|App|
:Filter events and orgs based on query;

|Student|
:Tap event;
|App|
:Show event details;

|Student|
stop

@enduml

```
## 6. Sequence Diagram

```plantuml
@startuml
hide footbox
skin rose

actor "Student" as student
participant "UI" as ui
participant ": Controller" as controller
participant ": Event Database" as event_db

student -> ui: Launch Student Dashboard
ui -> controller: loadAllEventsAndOrganizations()
controller -> event_db: getEvents()
event_db --> controller: List<Event>
controller --> ui: displayEvents()

student -> ui: Toggle "Subscribed Only"
ui -> controller: filterEventsBySubscription()
controller --> ui: updateEventList()

student -> ui: Type search query
ui -> controller: searchEvents(query)
controller --> ui: displayFilteredEvents()

student -> ui: Tap on event
ui -> controller: getEventDetails()
controller --> ui: displayEventDetails()

@enduml
