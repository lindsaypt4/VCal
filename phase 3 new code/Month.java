import java.util.Arrays;

public enum Month {
    JANUARY("January"), FEBRUARY("February"), MARCH("March"), APRIL("April"),
    MAY("May"), JUNE("June"), JULY("July"), AUGUST("August"),
    SEPTEMBER("September"), OCTOBER("October"), NOVEMBER("November"), DECEMBER("December");

    private final String name;

    Month(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static boolean isValidMonth(String month) {
        return Arrays.stream(values())
                .anyMatch(m -> m.getName().equalsIgnoreCase(month));
    }
}
