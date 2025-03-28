# Test Report

The calendar asks whether the user is a student or an event planner. If the input is neither, it returns an invalid message.  
If the user types "student," it asks which organization the student is searching for.  
If the input matches one of the event's organization names in the database, it returns the event with all of the event details.  
It then asks if the user wants to exit. If the user says no, the program loops back to the beginning, asking if the user is a student or an event planner.   
If the user inputs "event planner," they must enter each of the event's details. Once the last detail is added, the event is added to the database.  
Since the event is now in the database, the student can access the new event. The user then exits the program.

Are you a Student or Event Planner?:

professor

Invalid input. Please choose 'student' or 'event planner'.

Are you a Student or Event Planner?:

student

What organization are you searching for?

coding club

Searching events for organization: coding club

----------------------------
Organization: Coding Club

Event Title: Hackathon

Location: Sanders Classroom

Date: March 25

Time: 12:00 PM

----------------------------

----------------------------
Organization: Coding Club

Event Title: Java workshop

Location: Sanders Classroom

Date: March 29

Time: 4:00 PM

----------------------------

Do you want to exit the program? (y/n)

n
Are you a Student or Event Planner?:

event planner

Create a new event!

Organization: ASA

Title: Cooking

Location: Taylor

Date: April 3

time: 4:30 PM

Event successfully created!

Do you want to exit the program? (y/n)
n

Are you a Student or Event Planner?:
student

What organization are you searching for?

ASA

Searching events for organization: ASA

----------------------------

Organization: ASA

Event Title: Cooking

Location: Taylor

Date: April 3

Time: 4:30 PM

----------------------------

Do you want to exit the program? (y/n)

y

Process finished with exit code 0
