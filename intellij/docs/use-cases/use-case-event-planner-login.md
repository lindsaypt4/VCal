# Event Planner Login

## 1. Primary Actor and Goals

**Event Planner**  
Wants to access their organization’s dashboard in order to create and manage events.

## 2. Other Stakeholders and Their Goals

- **Students**: Want to see accurate and timely events created by verified organizations.
- **VSA (Vassar Student Association)**: Wants to ensure only authorized individuals are publishing events on behalf of campus organizations.

## 3. Preconditions

- The user has selected the "Event Planner" login option on the app's welcome screen.
- The organization has been registered and assigned a unique login PIN.

## 4. Postconditions

- The user is authenticated as an event planner and redirected to their organization's event dashboard.
- The user is able to view, create, or edit events for their organization.

## 5. Workflow (Casual Level)

```plantuml
@startuml
skin rose
title Event Planner Login (Casual Level)

|#lightblue|Event Planner|
|#palegreen|App|

start
|App|
:Prompt for organization PIN;

|Event Planner|
:Enter PIN;

|App|
:Verify PIN;
if (valid) then (yes)
    :Grant access to org dashboard;
else
    :Show error and retry;
endif

stop
@enduml

```
## 5. Workflow (Casual Level)
```plant uml
@startuml
hide footbox
skin rose

actor "Event Planner" as planner
participant "UI" as ui
participant ": Controller" as controller
participant ": Org Database" as org_db

== Login Process ==

planner -> ui: Click "Event Planner" button
ui -> controller: promptForPin()
ui -> planner: Show PIN input dialog

planner -> ui: Enter organization PIN
ui -> controller: validatePin(pin)
controller -> org_db: checkPin(pin)
org_db --> controller: orgName or error
alt Valid PIN
    controller -> ui: launchDashboard(orgName)
    ui --> planner: Navigate to event planner dashboard
else Invalid PIN
    controller -> ui: displayError("Invalid PIN")
    ui --> planner: Show error message
end
@enduml

