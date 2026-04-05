package model;

import java.util.HashMap;
import java.util.Map;

public enum Category {
    MUSIC("Music"),
    SPORTS("Sports"),
    KIDS("Kids"),
    DIY("DIY"),
    VIDEO_GAMES("Video Games"),
    ASMR("ASMR"),
    BEAUTY("Beauty"),
    COOKING("Cooking"),
    FINANCE("Finance");

    private static final Map<String, Category> CATEGORY_MAP = new HashMap<>();

    static {
        for (Category category : values()) {
            CATEGORY_MAP.put(category.label.toLowerCase(), category);
        }
    }

    public final String label;

    Category(String label) {
        this.label = label;
    }

    public static Category fromString(String value) {
        return CATEGORY_MAP.get(value.toLowerCase());
    }
}
