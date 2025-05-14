# Find Organizations

## 1. Primary Actor and Goals

**Student**:  
Wants to explore and discover relevant student organizations, subscribe to organizations of interest, and view associated events in a clean, filtered interface.

## 2. Other Stakeholders and Their Goals

- **Event Planner**: Wants to ensure their organization's events are discoverable through the organization's profile.
- **VSA (Vassar Student Association)**: Wants to ensure the interface promotes equitable access to campus organizations and events.

## 3. Preconditions

- The user has entered the app in student mode.
- The organization and event data has been uploaded by event planners or pre-populated from the database.

## 4. Postconditions

- A list of filtered organizations is displayed.
- Students may view an organization’s description, subscribe to the organization, and filter events related to their subscriptions.

## 5. Workflow (Casual Level)

```plantuml
@startuml

skin rose

title Find Organizations (Casual Level)

|#lightblue|Student|
|#palegreen|App|

start
|App|
:Display full list of organizations;

|Student|
:Enter search query (e.g., name, keyword);
|App|
:Display filtered organization list;

|Student|
:Click on organization;

|App|
:Display organization profile and description;

|Student|
:Click "Subscribe";

|App|
:Add organization to subscribed list;

|Student|
:Toggle "Subscribed Only" view;

|App|
:Display only subscribed organizations and related events;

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

== Initial Load ==

controller -> org_db: getAllOrganizations()
org_db --> controller: List<Organization>
controller -> ui: displayOrganizations(List<Organization>)
ui --> student: Show list of all organizations

== Search ==

student -> ui: enter organization name
ui -> controller: onSearchOrganization(String name)
controller -> org_db: searchOrganization(String name)
org_db --> controller: List<Organization>
controller -> ui: displayOrganizations(List<Organization>)
ui --> student: Show filtered list

== Subscription ==

student -> ui: Click "Subscribe"
ui -> controller: subscribeToOrganization(org)
controller -> org_db: addToStudentSubscriptions(org)
controller --> ui: updateUIWithSubscription(org)
ui --> student: Display confirmation

== Toggle Subscribed ==

student -> ui: Toggle "Subscribed Only"
ui -> controller: getSubscribedOrganizations()
controller -> org_db: fetchSubscribedOrgsForUser()
org_db --> controller: List<Organization>
controller -> ui: displayOrganizations(List<Organization>)
ui --> student: Show subscribed orgs and events

@enduml

```