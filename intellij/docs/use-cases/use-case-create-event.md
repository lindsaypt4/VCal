# Create Event

## 1. Primary actor and goals

__Event Planner__: Wants to create an event for the students to view on the calendar


## 2. Other stakeholders and their goals
__Student__: Wants to view the event and its details once created and added to calendar

## 3. Preconditions
* The user must have the role of Event Planner within the organization. 
* All required event details (e.g., organization, event title, location, date, time) must be available.

## 4. Postconditions

* The event appears on calendar with details
* The event is added to organization's event list

## 5. Workflow
```plantuml
@startuml

skin rose

title Create Event (casual level)

'define the lanes


start
#pink:while (Viewing calendar?) is (yes)
#pink:click 'create event';

#palegreen: open event form;

#pink: fill out form (organization, event title, location, date, time);

#palegreen: add event to list and calendar;
#palegreen: close form;

endwhile(no)

stop
```
## 5. Sequence Diagram 

```plantuml
@startuml
hide footbox

participant "Event Planner" as event_planner
participant "UI" as ui
participant "Controller" as controller
participant "Event Database" as event_database
participant "Event" as event

controller -> ui: displayEventPlannerMenu()
ui -> event_planner: display event creation form 
ui -> controller: createEvent(organization, title, location, date, time)
controller -> event_database: addEvent(organization, title, location, date, time)
event_database -> event: Event(organization, title, location, date, time)
event -> event_database: eventAdded()
controller -> ui: createEvent()
ui -> event_planner: show confirmation message of event creation 

skin rose
@enduml



