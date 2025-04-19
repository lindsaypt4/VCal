# Iteration Plan

| Rank       | Use Case                  | Actor         |
|------------|---------------------------|---------------|
| __High__   | Create Event              | Student       |
| __High__   | Find Event                | Event Planner |   
| __Medium__ | Subscribe to Organization | Student       |
| __Medium__ | Edit event                | Event Planner |
| __Low__    | View event details        | Student       |
| __Low__    | Track event engagement    | Event Planner |

## Why we chose these use cases
Our main priorities for the next iteration plan are the "create event" use case for an event planner actor and "find event" use case for a student actor. 
These use cases are vital to the functionality of our app and the rest of the use cases, such as the medium priorities, are predicated on them. 
We ranked our low priority cases accordingly because we are unsure of whether to implement an engagement tracker/RSVP feature, and we foresee that the "view event details" will not be 
too difficult to implement. 

# Iteration Plan 2
| Rank       | Use Case                     | Actor         |
|------------|------------------------------|---------------| 
| __High__   | Subscribe to organization    | Student       |
| __High__   | View organization subscribes | Event Planner |
| __High__    | View event details           | Student       |
| __Medium__ | Track event engagement       | Event Planner |

## Why we chose these use cases
Our main priorities for the next iteration plan are the "subscribe to organization" and "view event details" use case for a student actor,  "view organization subscribers" use case for 
an event planner actor. We chose these because they are vital to implementing the student and organization classes which we will create
in this next iteration. This will require us to create sample lists of events, organizations, and student profiles to upload into the prototype. Taking into account feedback from Phase 1,
we will also be focusing on the "view event details" as it will allow us to work up to the "editing event" and "tracking event engagement" use cases. 

# Iteration Plan #3 
| Rank       | Use Case                     | Actor         |
|------------|------------------------------|---------------| 
| __High__   | Subscribe to organization    | Student       |
| __High__   | View organization ssubscribers | Event Planner |
| __High__    | View event details           | Student       |
| __Medium__ | Track event engagement       | Event Planner |

## Why we chose these use cases
For this iteration, we were unable to implement our goal use cases. Thurs far, our app only allows users to view the
complete list of organizations and events. For our next iteration, we will prioritize the subscribe functionality and
make each organization and event clickable so that users will be led to a new screen with more information. 

## Limitations
In the event planner fragment, the events event planner users create does not show up. The recycler view
shows ALL of the events, and not only the events that were newly created. We will address this in our
next iteration. 

In response to feedback on where the organization page is within our app, we have hardcoded a sample list of organizations and events. For our final app, because Vassar does
not have an active database of all orgs and their events, we will be using a csv file of all student organizations and their descriptions.

Overall, we have simplified our goals for the app's functionality. Instead of having a calendar interface, 
and the user's subscribed orgs/events showing up on their calendar (similar to Google Calendar), our final
interface will more so resemble what we have in our current iteration. We intend that our final app will allow
students to manage their list of subscribed organizations and events through a dashboard on their homescreen.
Furthermore, event planners will be able to manage and view their list of subscribers, as well as edit the events they have created. 
