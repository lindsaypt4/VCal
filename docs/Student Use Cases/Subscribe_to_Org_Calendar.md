# RSVP Event 

## 1. Primary actor and goals
Who is the main interested party and what goal(s) this use case is designed to help them achieve. For example, for _process sale_:

__Student__: clicks on an event to see its date, time, location, entry requirements (tickets, fees, forms), and contact information for organizers.

## 2. Other stakeholders and their goals

* __Event Planner__: wants to track attendance & gauge interest
* __VSA__: ensure RSVP data is accurate & secure


## 2. Preconditions

What must be true prior to the start of the use case.

* Must be logged in with a valid VCal account
* Event is open/accepting RSVPs

## 4. Postconditions

What must be true upon successful completion of the use case. 

* Student’s RSVP is recorded
* Event planner sees updated RSVP account
* Student receives reminder notification prior to event

## 4. Workflow
Casual workflow for subscribing to an organization

```plantuml
@startuml

skin rose

title Subscribe to Organization (Casual Level)

'define the lanes
|#application|Student|
|#technology|App|

|Student|
start
while (Viewing calendar?) is (yes)

:navigate to organization page;
|App|

:Display list of organizations;

|Student|
:select organization profile;
:click subscribe button;

|App|
:record student's subscription;
:update subscription list;

|Student|
:organization's calendar added to home page;

endwhile (no)

|Student|

stop
@enduml
```




