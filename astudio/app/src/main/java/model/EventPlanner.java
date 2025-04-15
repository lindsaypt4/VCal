//package model;
//
//public class EventPlanner {
//
//    private UI ui;
//    private EventDatabase database;
//    private SampleDataBase sampleDataBase;
//
//    public EventPlanner(UI ui, EventDatabase database) {
//        this.ui = ui;
//        this.database = database;
//        this.sampleDataBase = sampleDataBase;
//    }
//
//    // Method called by the Controller to create a new event
//    public void createNewEvent(String organization, String title, String location, String date, String time) {
//        Event newEvent = new Event(organization, title, location, date, time);
//        sampleDataBase.addEvent(newEvent);
//        System.out.println("Event successfully added!");
//    }
//}
