```plantuml
@startuml
hide empty methods

class Event {
  - organization : String
  - eventTitle : String
  - location : String
  - date : String
  - time : String 
  --
  + Event()
  + getOrganization()
  + toString()
}
class EventDatabase {
  - events : List<Event>
  --
  + addEvent(Event) : void
  + getEvents() : List<Event>
}

interface UI {
  + setListener(Listener)
  + showRoleSelection()
  + showStudentDashboard()
  + showEventPlannerDashboard()
  + displayEventsByOrganization(List<Event>)
  + endProgram()
}

interface Listener {
  + onCreateEvent(...)
  + onSearchEvents(String orgName)
}

class TextUI {
  - scanner : Scanner
  - listener : Listener
  --
  + TextUI()
  + setListener(Listener)
  + showRoleSelection()
  + showStudentDashboard()
  + showEventPlannerDashboard()
  + displayEventsByOrganization(List<Event>)
  + endProgram()
}


class Controller {
  - ui : UI
  - database : EventDatabase
  --
  + Controller(UI, EventDatabase)
  + handleStudentRole()
  + handleCreateEvent(...)
  + handleSearchEvents(String)
}


EventDatabase "1" o-- "*" Event : stores
Controller "1" -- "1" UI : uses
Controller "1" -- "1" EventDatabase : accesses
TextUI ..|> UI
TextUI ..|> Listener

@enduml
```