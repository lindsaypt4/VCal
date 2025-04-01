# Edit Event

## 1. Primary actor and goals

__Event Planner__: Wants to easily update event details to ensure students receive accurate and timely information about the organization's events without errors or complications.

## 2. Other stakeholders and their goals
__Student__: Want to view the event with the latest updates made by the organization.

## 3. Preconditions

* The event must already exist
* Event planner is viewing the event 
* The user must have the role of Event Planner within the organization.

## 4. Postconditions

* The event is successfully updated with the new edits.
* The event appears on the calendar with the latest changes.
* The event remains in the organization's event list with the updated details. 
* If deleted, the event is removed from both the calendar and the event list.


## 5. Workflow


```plantuml
@startuml

skin rose

title Edit event (casual level)

start
while (Viewing calendar?) is (yes)
#pink: click on chosen event;

#palegreen: open event details;

split
#pink: make edits;
#palegreen: update event in system;
split again
#pink: click delete;
#palegreen: remove event from database;
endsplit
#palegreen: close event;

endwhile (no)

stop
@enduml


```
## 5. Sequence Diagram 

```plantuml
@startuml
hide footbox
participant "Event Planner" as event_planner
participant "UI" as ui
participant ": Controller" as controller
participant ": Event Database" as event_library

event_planner --> ui: modify event details
ui --> controller: updateEvent()
controller --> event_library : saveUpdatedEvent()
controller --> ui: eventUpdateConfirmation()
ui --> event_planner: display confirmation message



skin rose



