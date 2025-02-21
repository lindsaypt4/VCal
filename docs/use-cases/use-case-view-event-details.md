# View Event Details

## 1. Primary actor and goals
Who is the main interested party and what goal(s) this use case is designed to help them achieve. For example, for _process sale_:

__Student__: clicks on an event to see its date, time, location, entry requirements (tickets, fees, forms), and contact information for organizers.


## 2. Other stakeholders and their goals

* __Event Planner__: Wants to ensure event details are complete, accurate, and easily understandable 
* __VSA__: Want to ensure organizations 


## 2. Preconditions

What must be true prior to the start of the use case.

* Event exists in system
* user is viewing an organization's calendar of events and has identified their desired event

## 4. Postconditions

What must be true upon successful completion of the use case. 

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


