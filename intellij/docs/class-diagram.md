## Class Diagram: Intellij Prototype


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

## Class Diagram: Android 
```plantuml
@startuml
hide empty methods


package "model" {
    class Event {
      - organization : Organization
      - title : String
      - location : String
      - description : String
      - date : String
      - time : String
      --
      + Event()
      + getOrganization()
      + getTitle()
      + getLocation()
      + getDescription()
      + getDate()
      + getTime()
    }

    class Organization {
      - name : String
      - events : HashMap<String, Event>
      --
      + Organization()
      + getName()
      + addEvent()
      + getEvents()
    }

    class OrgDatabase {
      - organizationMap : HashMap<String, Organization>
      --
      + addEventToOrganization()
      + getAllEvents()
      + getOrganization()
      + addOrganization()
      + loadSampleOrganization()
    }
  }

  package "view" {
    interface CreateEventUIListener {
      + onAddDetails(String, String, String, String, String, String)
      + onCancelCreateEvent()
      + onSubmitCreateEvent()
    }

    class CreateEventFragment {
      --
      + onCreateView(View, Bundle)
      + onViewCreated(View, Bundle)
      + handleSubmit()
      + handleCancel()
    }

    class CreateEventAdapter {
      - eventList : LinkedList<Event>
      --
      + onCreateViewHolder(ViewGroup, int)
      + onBindViewHolder(EventViewHolder, int)
      + getItemCount()
      + updateEvents(List<Event>)
    }

    class EventViewHolder {
      - binding : EventItemBinding
      --
      + EventViewHolder(EventItemBinding)
      + bind(Event)
    }

    interface FindOrganizationUIListener {
      + onMainScreenSelected()
    }

    class FindOrganizationFragment {
      - binding : FragmentOrganizationBinding
      --
      + setListener(FindOrganizationUIListener)
      + onCreateView(LayoutInflater, ViewGroup, Bundle)
      + onViewCreated(View, Bundle)
    }

    class OrganizationAdapter {
      - organizationList : List<Organization>
      --
      + onCreateViewHolder(ViewGroup, int)
      + onBindViewHolder(OrganizationViewHolder, int)
      + getItemCount()
      + setOrganizations(List<Organization>)
    }

    class OrganizationViewHolder {
      --
      + OrganizationViewHolder(View)
    }

    interface EventPlannerFragmentListener {
      + onCreateEventSelected()
      + onMainScreenSelected()
    }

    class EventPlannerFragment {
      --
      + onCreateView(LayoutInflater, ViewGroup, Bundle)
    }

    class WelcomeFragment {
      - studentButton : Button
      - eventPlannerButton : Button
      --
      + setListener(WelcomeFragmentListener)
      + onCreateView(LayoutInflater, ViewGroup, Bundle)
    }

    interface WelcomeFragmentListener {
      + onStudentSelected()
      + onEventPlannerSelected()
    }

    class MainUI {
      - binding : MainBinding
      - fmanager : FragmentManager
      --
      + MainUI(FragmentActivity)
      + displayFragment(Fragment)
      + getRootView() : View
    }

    ControllerActivity ..|> WelcomeFragmentListener
    ControllerActivity ..|> EventPlannerFragmentListener
    ControllerActivity ..|> FindOrganizationUIListener
    ControllerActivity ..|> CreateEventUIListener
    CreateEventFragment ..|> CreateEventUIListener
    CreateEventAdapter --> EventViewHolder
    FindOrganizationFragment ..|> FindOrganizationUIListener
    OrganizationAdapter --> OrganizationViewHolder
 
  }
  
  package "controller"{
    class ControllerActivity{
    +onCreate(savedInstanceState Bundle)
    +onStudentSelected()
    +onEventPlannerSelected()
    +onCreateEventSelected()
    +onCancelCreateEvent()
    +onSubmitCreateEvent()
    +onAddDetails()
    +onOrgReturnToEventPlanner
    +onMainScreenSelcted()
    {
  }
  
     
ControllerActivity --> MainUI : uses
ControllerActivity --> EventPlannerFragment : displays
ControllerActivity --> WelcomeFragment : displays
ControllerActivity --> FindOrganizationFragment : displays
ControllerActivity --> OrgDatabase : uses
ControllerActivity --> Organization : creates
ControllerActivity --> Event : creates
MainUI --> Fragment : manages

}
@enduml



















@enduml
```