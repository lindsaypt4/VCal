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
      - date : LocalDate
      - time : LocalTime 
      --
      + Event()
      + getOrganization()
      + getTitle()
      + getLocation()
      + getDescription()
      + getDate()
      + getTime()
      + setTitle(String title)
      + setDescription(String description)
      +setLocation(String location)
      +setDate(LocalDate date)
      +setTime(LocalTime time) 
      +getId()
      - toMap()
      - fromMap()
    }

    class Organization {
      - name : String
      - events : HashMap<String, Event>
      - orgDescription : String 
      - pin : Integer
      - isSubscribed : bool 
      --
      + Organization()
      + getOrgDescription()
      +setOrgDescription(String orgDescription)
      +setPin(Integer, pin)
      +isSubscribed()
      +setSubscribed(boolean isSubscribed)
      +addEvent(Event event)
      +removeEvent(Event event)
      +equals(Object obj) 
      +hashCode()
      + getName()
      + addEvent()
      + getEvents()
    }
    
    class OrgCSVImporter {
      --
      + importFromCSV
    }

    class OrgDatabase {
      - organizationMap : ConcurrentHashMap<String, Organization>
      - createdEvents : ArrayList<>()
      - subscribedOrgs : ArrayList<>()
      - isSampleDataLoaded : bool 
      --
      + addEventToOrganization()
      + getAllEvents()
      +getAllOrganizations()
      +addSubscribedOrg(Organization org)
      +removeSubscribedOrg(Organization org)
      +getSubscribedOrgs()
      +addCreateEvent(Event event) 
      +getCreatedEventForOrg(String orgName)
      +getSubscribedEvents()
      +getAllEvents()
      +getEventByTitle(String title) 
      +deleteEvent(Event event) 
      +loadDatabase(Context context) 
      + getOrganization(String orgName)
      + addOrganization(Organization organization)
      + loadSampleData()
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
    
    class OrganizationDescriptionFragment{
    - binding : FragmentOrgDescriptionBinding
    - listener : OrganizationDescriptionUI
    - organization : Organization 
    --
    +newInstance(String organizationName, Sting organizationDescription)
    +setListener(OrganizationDescriptionUI listener) 
    +onCreateView(LayoutInflater inflater, ViewGroup container, Bundlde savedInstanceState
    +onViewCreated(View view, Bundle savedInstanceState)
    +onDestroyView()
    
    }
    
    interface IOrganizationDescriptionUI{
    --
    +onReturnToFindOrganization()
    +onToggleSubscription(Organization organization, boolean isSubscribed)
    
    
    }
    
    class PasscodeFragment{
    - passcodeEditText : EditText
    - submitButton : Button
    - backButton : Button
    - listener : PasscodeUI
    --
    +setListener(PasscodeUI listener) 
    +onCreateView(LayoutInflater inflater, ViewGroup container, Bundlde savedInstanceState 
    }
    
    interface IPasscodeUI{
    --
    +onPasscodeSubmitted(String passcode)
    +onReturnToWelcomeFragment()
    }

    
 
  }
  
  package "persistence"{
    class "FirestoreFacade"{
    - EVENTS_COLLECTION : String
    - eventsCRef : CollectionReference
    --
    +getEventDocId(Event event) 
    +makeDocID(String title, String date, String time)
    +saveEvent(Event event)
    +loadAllEvents(DataListener listener)
    +getEventByTitleDateTime(String title, String date, String time, Datalistener listener)
    + deleteEvent(String title, String date, String time, BinaryResultListener listener) 
    }
    
    class "LocalStorageFacade"{
    - EVENTS_FNAME : String
    - file : File
    --
    +LocalStorageFacacde(Context context)
    +saveEvent(Event event)
    + loadAllEvents(DataListener listener)
    +getEventByTitletDateTime(String title, String date, String time, DataListener listener)
    +deleteEvent(String title, String date, String time, DataListener listener)
    }
    
    interface "IPersistenceFacade"{
    --
    +saveEvent(Event event)
    +loadAllEvents(Datalistener listener)
    +getEventByTitleDateTime(String title, String date, String time, Datalistener listener)
    +deleteEvent(String title, String date, String time, BinaryResultListener listener) 
    
    }
  }
  
  package "controller"{
    class ControllerActivity{
    - mainUI MainUI
    - lastUsedOrgName String
    - orgDescriptionFragments Hashmap<>()
    -- 
    +onCreate(savedInstanceState Bundle)
    +onStudentSelected()
    +onEventPlannerSelected()
    +onCreateEventSelected(String orgName, int orgPin)
    +onCancelCreateEvent()
    +onSubmitCreateEvent()
    +onAddDetails()
    +onOrgReturnToEventPlanner()
    +onMainScreenSelected()
    +onReturnToWelcomeFragment()
    +onReturnToFindOrganization()
    +onReturnToEventPlanner(
    +onPasscodeSubmitted(String passcode)
    +onOrganizationSelected(String orgName, String orgDescription)
    +onToggleSubscription(Organization org, boolean isSubscribed)
    +onEditEventSelected(Event event)
    +onUpdateEventDetails(Event event, String title,String descr, String location, LocalDate date, LocalTime time)
    +onSubmitEditEvent()
    +onCancelEditEvent()
    +onDeleteEvent(Event event)
    +onEventSelected(String eventTitle)   
  }
  
     ControllerActivity ..|> WelcomeFragmentListener
    ControllerActivity ..|> EventPlannerFragmentListener
    ControllerActivity ..|> FindOrganizationUIListener
    ControllerActivity ..|> CreateEventUIListener
    CreateEventFragment ..|> CreateEventUIListener
    CreateEventAdapter --> EventViewHolder
    FindOrganizationFragment ..|> FindOrganizationUIListener
    OrganizationAdapter --> OrganizationViewHolder
    
ControllerActivity --> MainUI : manages UI
    ControllerActivity --> OrgDatabase : uses
    ControllerActivity --> Event : creates/modifies
    ControllerActivity --> Organization : selects

    ControllerActivity ..|> WelcomeFragmentListener
    ControllerActivity ..|> EventPlannerFragmentListener
    ControllerActivity ..|> FindOrganizationUIListener
    ControllerActivity ..|> CreateEventUIListener
    ControllerActivity ..|> IPasscodeUI
    ControllerActivity ..|> IOrganizationDescriptionUI
Organization "1" *-- "*" Event : events
OrgDatabase "1" *-- "*" Organization : organizationMap


}
@enduml

@enduml
```