# Non-functional Specification
## Functionality
1. Role-based permissions: Event organizers can post/edit events, students can RSVP
2. Require Vassar login to restrict access to students
3. Use GPS for event locations

## Usability
1. Simple UI with minimal setup -- users can view events instantly
2. Events can be filtered by category
3. Large, readable text fonts

## Reliability
1. App should restart and restore last known state without data loss
2. Notifications delivered based on user preferences
3. Events and settings sync across all devices 
4. Event organizers can recover deleted events from a trash bin within a set timeframe
5. Users can view events and make edits offline; changes sync once reconnected.

## Performance
1. Events should filter and display instantly.
2. Events should be added to the calendar immediately, with a 30-second timeout.
3. Users should be able to browse organization calendars and event tags smoothly (scroll)
4. The app should launch within a few seconds
5. The app should handle a large dataset of events without performance issues.

## Supportability
1. Supports standard formats (e.g., mm/dd/yyyy, hh:mm)
2. Notification preferences which the users customize (push notifications, no notifications)
3. Users can customize between daily, weekly or monthly views

## Implementation
1. App must run on all android devices
2. Software must be written in Java

## External Interfaces
1. (Maybe) API
2. (Maybe) database technologies