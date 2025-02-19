# Track Event Engagement

## 1. Primary actor and goals

__Event Planner__: Wants to view the list of students who RSVP for the event


## 2. Other stakeholders and their goals
__Student__: Event planner can contact the student if they RSVP for the event

## 3. Preconditions
* The event by the organization must exist
* The user must have the role of Event Planner within the organization


## 4. Postconditions
The list of attendees must show the student's name and student ID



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
while (View event details)
: View event attendees ;

|App|
: Show list of attendees;

|Event Planner|
: Close event details;

|App|

: Close event details;

endwhile

stop
```


