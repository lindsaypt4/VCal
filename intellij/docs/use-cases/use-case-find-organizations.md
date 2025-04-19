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

title Find Organizations (Casual Level)

'define the lanes
|#application|Student|
|#technology|App|

|App|
start
:Display list of organizations;

|Student|
while (viewing calendar?) is (yes)


:Search organization;
|App|
:Display filtered list of organizations;



|Student|

: selects organization;

|App|
: view organization details;


|Student|
endwhile (no)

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
participant ": Org Database" as org_db



controller -> org_db: getAllOrganizations()
org_db --> controller: List<Organization>
controller -> ui: displayOrganizations(List<Organization>)
ui --> student: show list of all organizations

' Searching for an organization
student -> ui: enter organization name
ui -> controller: onSearchOrganization(String name)
controller -> org_db: searchOrganization(String name)
org_db --> controller: List<Organization>
controller -> ui: displayOrganizations(List<Organization>)
ui --> student: show filtered organization list

@enduml
```