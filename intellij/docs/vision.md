
# VCal Vision Document

## 1. Introduction

VCalendar is a centralized event hub designed specifically for Vassar students to stay informed about campus activities. The app allows users to browse and filter events by category—such as student organization meetings, sports games, and theater performances—ensuring they never miss out on what matters to them. With features like real-time notifications, attendance tracking, and seamless map and weather integration, VCalendar enhances campus engagement in a way that existing solutions do not.

## 2. Business case
VCalendar addresses gaps in Vassar’s current event management system (Vassar EMS Website) by offering a streamlined, student-focused platform:
1. Personalized Filtering: VCal allows students to easily sort events by category to match their interests, a feature not available on EMS
2. Attendance Tracking: VCal allows students to view RSVP count for events, and event organizers to view engagement trends
3. Map Integration: VCal allows students to easily locate event locations
4. Mobile Optimization/ User friendly: VCal provides an intuitive, student-focused alternative to a competitor event management system, the Vassar EMS website


## 3. Key functionality
- Event Tagging & Filtering
- Smart Notifications
- Attendance Tracking & RSVP System
- Integrated API features (GPS) OR PNG Campus map w/labeled locations
- User Profiles & Vassar One authentication
- Event Entry Requirements
- Event Organizer Contact Info
- Social Media Integration


## 4. Stakeholder goals summary
- Student: discover campus events, receive notifications & reminders, RSVP & track attendance, find event details, easily connect with students organizations
- Event Organizers: manage users, manage event uploads, monitor event attendance & engagement


## Use case diagram

```plantuml
skin rose

' human actors
actor "student" as student
actor "event planner" as eventPlanner

' list all use cases in package
package NextGenPOS{

    usecase "start student session" as startStudentSession
    usecase "find events" as findEvents
    usecase "subscribe org calendar" as rsvpEvent
    usecase "view event details" as viewEventDetails
    usecase "start event planner session" as startEventPlannerSession
    usecase "create event" as createEvent
    usecase "track event engagement" as trackEventEngagement
    usecase "edit event" as editEvent
}

' list relationships between actors and use cases
student --> startStudentSession
eventPlanner --> startEventPlannerSession

startStudentSession -|> findEvents: <<extends>>
startStudentSession -|> rsvpEvent : <<extends>>
startStudentSession -|> viewEventDetails : <<extends>>
findEvents -|> startEventPlannerSession : <<extends>>

trackEventEngagement --> viewEventDetails : <<extends>>
editEvent --> viewEventDetails : <<extends>>
viewEventDetails --> findEvents <<extends>>




startEventPlannerSession --> createEvent : <<extends>>
startEventPlannerSession --> trackEventEngagement : <<extends>>
startEventPlannerSession --> editEvent : <<extends>>


```