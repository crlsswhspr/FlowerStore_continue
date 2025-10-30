package ua.edu.ucu.apps.lab7.flower;

public enum FlowerColor {
    RED, PINK, WHITE, YELLOW, ORANGE, PURPLE, BLUE, GREEN, UNKNOWN;

    public static FlowerColor fromString(String s) {
        if (s == null) return UNKNOWN;
        try {
            return FlowerColor.valueOf(s.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }

    public String toDisplay() {
        String lower = name().toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
