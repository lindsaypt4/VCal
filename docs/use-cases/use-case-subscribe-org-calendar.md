# RSVP Event 

## 1. Primary actor and goals
__Student__: clicks on an event to see its date, time, location, entry requirements (tickets, fees, forms), and contact information for organizers.

## 2. Other stakeholders and their goals

* __Event Planner__: wants to track attendance & gauge interest
* __VSA__: ensure RSVP data is accurate & secure


## 2. Preconditions
* Must be logged in with a valid VCal account
* Event is open/accepting RSVPs

## 4. Postconditions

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

# 6. Sequence Diagram

```plantuml
@startuml
hide footbox
participant "Student" as student
participant "UI" as ui
participant ": Controller" as controller
participant ": Organization Database" as org_database

student --> ui: select "subscribe" to an organization
ui --> controller: requestSubscription()
controller --> org_database: addSubscriber()
org_database -> controller: confirmSubscription()
controller -> ui: displaySubscriptionSuccess()
ui -> student: Show confirmation message

skin rose





