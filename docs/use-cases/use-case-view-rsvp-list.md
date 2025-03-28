# View RSVP List

## 1. Primary actor and goals

__Event Planner__: Wants to view the list of students who RSVP'd for the event


## 2. Other stakeholders and their goals
__Student__: Allows the event planner to contact them if they have RSVP'd for event
## 3. Preconditions
* Event planner must view the event details
* The event must exist within the organization
* The user must have the role of Event Planner within the organization


## 4. Postconditions
The attendee list must show the student's name and student ID



## 5. Workflow


```plantuml
@startuml

skin rose

title Track Event Engagement (casual level)

'define the lanes
|#application|Event Planner|
|#technology|App|
|Event Planner|
start
while (Viewing event details)
: View event attendees;

|App|
: Display list of attendees;

|Event Planner|
: Close event details;

endwhile

stop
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
ui -> controller: requestEventDetails()
controller -> event_database: getEvent()
event_database -> controller: returnEvent(event)
controller -> ui: displayEventDetails(event)
ui -> student: Show event details


skin rose



