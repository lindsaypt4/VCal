package edu.vassar.cmpu203.astudio.model;

import android.content.Context;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class OrgDatabase {

    private static final Map<String, Organization> organizationMap = new ConcurrentHashMap<>();
    private static final List<Event> createdEvents = Collections.synchronizedList(new ArrayList<>());
    private static final List<Organization> subscribedOrgs = new ArrayList<>();
    private static boolean isSampleDataLoaded = false;

    // ============================
    // ORGANIZATION MANAGEMENT
    // ============================

    public static void addOrganization(Organization organization) {
        organizationMap.put(organization.getName(), organization);
    }

    public static Organization getOrganization(String orgName) {
        return organizationMap.get(orgName);
    }

    public static List<Organization> getAllOrganizations() {
        List<Organization> orgList = new ArrayList<>(organizationMap.values());
        orgList.sort(Comparator.comparing(Organization::getName));
        return Collections.unmodifiableList(orgList);
    }

    public static void addSubscribedOrg(Organization org) {
        if (org != null && !subscribedOrgs.contains(org)) {
            subscribedOrgs.add(org);
        }
    }

    public static void removeSubscribedOrg(Organization org) {
        subscribedOrgs.remove(org);
    }

    public static List<Organization> getSubscribedOrgs() {
        return new ArrayList<>(subscribedOrgs);
    }

    // ============================
    // EVENT MANAGEMENT
    // ============================

    public static void addCreatedEvent(Event event) {
        createdEvents.add(event);
    }

    public static List<Event> getCreatedEvents() {
        return new ArrayList<>(createdEvents);
    }

    public static List<Event> getCreatedEventsForOrg(String orgName) {
        List<Event> filtered = new ArrayList<>();
        for (Event e : createdEvents) {
            if (e.getOrganization().getName().equals(orgName)) {
                filtered.add(e);
            }
        }
        return filtered;
    }

    public static List<Event> getSubscribedEvents() {
        Set<String> subscribedOrgNames = new HashSet<>();
        for (Organization org : subscribedOrgs) {
            subscribedOrgNames.add(org.getName());
        }

        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : getAllEvents()) {
            if (event.getOrganization() != null && subscribedOrgNames.contains(event.getOrganization().getName())) {
                filteredEvents.add(event);
            }
        }

        filteredEvents.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
        return filteredEvents;
    }

    public static List<Event> getAllEvents() {
        Set<Event> events = new HashSet<>(createdEvents);
        for (Organization org : subscribedOrgs) {
            events.addAll(org.getEvents());
        }
        List<Event> eventList = new ArrayList<>(events);
        eventList.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
        return eventList;
    }

    public static Event getEventByTitle(String title) {
        if (title == null) return null;
        String searchTitle = title.trim().toLowerCase();

        for (Event e : createdEvents) {
            if (e.getTitle() != null && e.getTitle().trim().toLowerCase().equals(searchTitle)) {
                return e;
            }
        }

        for (Organization org : organizationMap.values()) {
            for (Event e : org.getEvents()) {
                if (e.getTitle() != null && e.getTitle().trim().toLowerCase().equals(searchTitle)) {
                    return e;
                }
            }
        }

        return null;
    }

    public static void updateCreatedEvent(Event oldEvent, Event updatedEvent) {
        if (oldEvent == null || updatedEvent == null) return;

        int index = createdEvents.indexOf(oldEvent);
        if (index != -1) createdEvents.set(index, updatedEvent);

        if (oldEvent.getOrganization() != null) {
            oldEvent.getOrganization().removeEvent(oldEvent);
        }

        if (updatedEvent.getOrganization() != null) {
            updatedEvent.getOrganization().addEvent(updatedEvent);
        }

        for (Organization org : subscribedOrgs) {
            org.getEvents().removeIf(e -> e.equals(oldEvent));
            if (org.getName().equals(updatedEvent.getOrganization().getName())) {
                org.addEvent(updatedEvent);
            }
        }
    }

    public static void deleteEvent(Event event) {
        if (event == null) return;

        createdEvents.removeIf(e -> e.equals(event));

        if (event.getOrganization() != null) {
            event.getOrganization().removeEvent(event);
        }

        for (Organization org : subscribedOrgs) {
            if (org.getName().equals(event.getOrganization().getName())) {
                org.removeEvent(event);
            }
        }
    }

    // ============================
    // SAMPLE DATA LOADING
    // ============================

    public static void loadDatabase(Context context) {
        organizationMap.clear();

        if (!isSampleDataLoaded) {
            loadSampleData();
            isSampleDataLoaded = true;
        }

        OrgCSVImporter.importFromCSV(context);
    }

    private static void loadSampleData() {
        Organization asianStudentsAlliance = new Organization("Asian Students Alliance (ASA)");
        Organization bam = new Organization("BAM");
        Organization barefootFireflies = new Organization("Barefoot Fireflies");
        Organization beautyAndTheBeats = new Organization("Beauty and the Beats");
        Organization bigKidz = new Organization("Big K!dz");
        Organization bigNightIn = new Organization("Big Night In");
        Organization blackStudentsUnion = new Organization("Black Students' Union (BSU)");
        Organization burlesque = new Organization("Burlesque");
        Organization camerata = new Organization("Camerata");
        Organization ceramicsClub = new Organization("Ceramics Club");
        Organization chabadJewishCommunity = new Organization("Chabad Jewish Community");
        Organization challahForHunger = new Organization("Challah For Hunger");
        Organization chineseStudentCommunity = new Organization("Chinese Student Community");
        Organization choice = new Organization("CHOICE");
        Organization climbingTeam = new Organization("Climbing Team");
        Organization coalesceDanceEnsemble = new Organization("Coalesce Dance Ensemble");

        OrgDatabase.addOrganization(asianStudentsAlliance);
        OrgDatabase.addOrganization(bam);
        OrgDatabase.addOrganization(barefootFireflies);
        OrgDatabase.addOrganization(beautyAndTheBeats);
        OrgDatabase.addOrganization(bigKidz);
        OrgDatabase.addOrganization(bigNightIn);
        OrgDatabase.addOrganization(blackStudentsUnion);
        OrgDatabase.addOrganization(burlesque);
        OrgDatabase.addOrganization(camerata);
        OrgDatabase.addOrganization(ceramicsClub);
        OrgDatabase.addOrganization(chabadJewishCommunity);
        OrgDatabase.addOrganization(challahForHunger);
        OrgDatabase.addOrganization(chineseStudentCommunity);
        OrgDatabase.addOrganization(choice);
        OrgDatabase.addOrganization(climbingTeam);
        OrgDatabase.addOrganization(coalesceDanceEnsemble);

        OrgDatabase.addCreatedEvent(new Event(asianStudentsAlliance, "ASA Cultural Night", "A celebration of Asian culture with performances and food", "Vassar Auditorium", LocalDate.of(2025, 5, 18), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(new Event(bam, "BAM Broadway Concert", "A Broadway-themed concert featuring BAM's a cappella group", "Vassar Theater", LocalDate.of(2025, 5, 22), LocalTime.of(19, 30)));
        OrgDatabase.addCreatedEvent(new Event(barefootFireflies, "Barefoot Fireflies Performance", "A circus performance featuring juggling, fire spinning, and acro-balancing", "Quad Stage", LocalDate.of(2025, 5, 15), LocalTime.of(20, 0)));
        OrgDatabase.addCreatedEvent(new Event(beautyAndTheBeats, "Disney A Cappella Concert", "A performance by Beauty and the Beats featuring Disney songs", "Vassar Theater", LocalDate.of(2025, 5, 19), LocalTime.of(19, 0)));
        OrgDatabase.addCreatedEvent(new Event(bigKidz, "Big K!dz Comedy Show", "A night of sketch comedy featuring Vassar's oldest sketch group", "Campus Theater", LocalDate.of(2025, 5, 11), LocalTime.of(21, 0)));
        OrgDatabase.addCreatedEvent(new Event(bigNightIn, "Cupcake Wars", "A fun cupcake decorating competition", "Campus Center", LocalDate.of(2025, 5, 13), LocalTime.of(16, 0)));
        OrgDatabase.addCreatedEvent(new Event(blackStudentsUnion, "BSU Cultural Celebration", "A celebration of Black culture with music, dance, and food", "Vassar Quad", LocalDate.of(2025, 5, 14), LocalTime.of(18, 30)));
        OrgDatabase.addCreatedEvent(new Event(burlesque, "Burlesque Show", "A performance showcasing radical self-love and body positivity", "Vassar Auditorium", LocalDate.of(2025, 5, 20), LocalTime.of(21, 0)));
        OrgDatabase.addCreatedEvent(new Event(camerata, "Early Music Concert", "A performance by the Camerata early music ensemble", "Music Hall", LocalDate.of(2025, 5, 17), LocalTime.of(20, 0)));
        OrgDatabase.addCreatedEvent(new Event(ceramicsClub, "Pottery Workshop", "A hands-on pottery workshop to learn new techniques", "Ceramics Studio", LocalDate.of(2025, 5, 8), LocalTime.of(14, 0)));
        OrgDatabase.addCreatedEvent(new Event(chabadJewishCommunity, "Shabbat Dinner", "A traditional Shabbat dinner for the Vassar community", "Chabad House", LocalDate.of(2025, 5, 9), LocalTime.of(18, 30)));
        OrgDatabase.addCreatedEvent(new Event(challahForHunger, "Challah Baking Session", "Bake challah to support local charities", "Baking Room", LocalDate.of(2025, 5, 6), LocalTime.of(17, 0)));
        OrgDatabase.addCreatedEvent(new Event(chineseStudentCommunity, "Chinese New Year Celebration", "A celebration of the Lunar New Year with performances and food", "Campus Center", LocalDate.of(2025, 5, 21), LocalTime.of(18, 0)));
        OrgDatabase.addCreatedEvent(new Event(choice, "Safer Sex Education Workshop", "A workshop providing information on safer sex practices", "Health Center", LocalDate.of(2025, 5, 10), LocalTime.of(15, 0)));
        OrgDatabase.addCreatedEvent(new Event(climbingTeam, "Climbing Gym Social", "A fun evening of climbing and socializing", "Vassar Climbing Gym", LocalDate.of(2025, 5, 12), LocalTime.of(19, 0)));
        OrgDatabase.addCreatedEvent(new Event(coalesceDanceEnsemble, "Dance Showcase", "A performance by the Coalesce Dance Ensemble", "Dance Theater", LocalDate.of(2025, 5, 16), LocalTime.of(20, 0)));
    }
}
