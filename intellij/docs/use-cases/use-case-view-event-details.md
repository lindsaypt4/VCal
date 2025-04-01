# View Event Details

## 1. Primary actor and goals
__Student__: clicks on an event to see its date, time, location, entry requirements (tickets, fees, forms), and contact information for organizers.


## 2. Other stakeholders and their goals
* __Event Planner__: Wants to ensure event details are complete, accurate, and easily understandable 
* __VSA__: Want to ensure organizations 


## 2. Preconditions
* Event exists in system
* user is viewing an organization's calendar of events and has identified their desired event

## 4. Postconditions
* Student views event details, including time, location, and contact information.


## 4. Workflow
Casual level workflow for viewing an event's details
```plantuml
@startuml

skin rose

title Interact with Event (Casual Level)

'define the lanes
'|#application|Student|
''|#technology|App|
''|App|

#pink:retrieve event details;
#pink:while (not exit) is (yes)
#pink:display event details;

''|Student|
#palegreen:RSVP to event;
endwhile(no)

stop
@enduml
```


# 6. Sequence Diagram

```plantuml
@startuml
hide footbox
participant "Student" as student
participant "UI" as ui
participant ": Controller" as controller
participant ": Event Database" as event_database

student -> ui: select event to view details
ui -> controller: requestEventDetails(eventID)
controller -> event_database: getEvents()
controller -> ui: displayEventDetails()
ui -> student: Show event details


skin rose



