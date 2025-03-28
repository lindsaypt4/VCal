
# VCal Class Diagrams

## Class Diagrams

```plantuml
skin rose
@startuml

hide empty methods

 ' classes
 class Event {
 - organization : String
 - eventTitle : String
 - location : String
 - date : String
 - time : String 
 --
 +Event()
 +getOrganization()
 +toString()
 }
 
 class EventDatabase {
 - events : ArrayList<Event>
 --
 +EventDatabase() 
 +addEvent() 
 +getEvents()
 
 }
 
 class EventPlanner {
 - UI : ui
 - EventDatabase : database
 --
 +createNewEvent()
 }

class Controller {
- scanner : Scanner
- database : EventDatabase
- UI : ui 
--
+Controller()
+studentRole()
+createEvent() 
+searchEventsByOrganization()
}

 
 class Student {
 - UI : ui
 - EventDatabase database
 --
 +Student()
 +searchEventsByOrganization(String orgName) 
 }
 
 class UI {
 - scanner : Scanner
 - Listener : Listener
 --
 +UI ()
 +setListener(Listener listener)
 +endProgram()
 +printRoleSelection()
 +printStudentMenu()
 +printEventPlannerMenu()
 +displayEventsByOrganization()
 }

  ' associations
Student "1" -- "1" UI : interacts with
Student "1" -- "1" Controller : requests event searches
Student "1" -- "1" EventDatabase : queries for events
Controller "1" -- "1" UI : controls UI flow
Controller "1" -- "1" EventDatabase : manages events
EventPlanner "1" -- "1" UI : uses
EventPlanner "1" -- "1" EventDatabase : creates events in
EventDatabase "1" -- "*" Event : stores
UI "1" -- "1" Controller : notifies actions

@enduml