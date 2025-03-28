# Find Organizations

## 1. Primary actor and goals

__Student__: wants to filter events displayed on calendar based on their interests; wants calendar view to be organized and clear

## 2. Other stakeholders and their goals

* __Event Planner__: wants to ensure events are easily discoverable
* __VSA__: wants to ensure all events are appropriate & well organized


## 2. Preconditions

* Must be logged in with a valid VCal account
* Events have been added and categorized by event planners

## 4. Postconditions

* Filtered calendar will be displayed
* Student may choose to RSVP or save an event

## 4. Workflow
Casual level workflow for finding an organization's event calendar

```plantuml
@startuml

skin rose

title Find Events (Casual Level)

'define the lanes
|#application|Student|
|#technology|App|

|App|
start
:Display unfiltered calendar;

|Student|
while (viewing calendar?) is (yes)


:Search organization;
|App|
:Display results;



|Student|

: selects organization;

|App|
:displays calendar;
:view event details;


|Student|
endwhile (no)

stop
@enduml
```
## 6. Sequence Diagram

```plantuml
@startuml
hide footbox
participant "Student" as student
participant "UI" as ui
participant ": Controller" as controller
participant ": Event Database" as event_library

controller -> ui: printStudentMenu()
student -> ui: search for organization
ui -> controller: searchEventsByOrganization()
controller -> event_library: getEvents()
ui --> student: Show events for the organization
controller --> ui: displayEventsByOrganization()


skin rose

