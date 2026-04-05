package model;

import java.util.HashMap;
import java.util.Map;

public enum AgeBracket {
    AGE_13_17("13-17"),
    AGE_18_24("18-24"),
    AGE_25_34("25-34"),
    AGE_35_44("35-44"),
    AGE_45_54("45-54"),
    AGE_55("55+");

    private static final Map<String, AgeBracket> AGE_BRACKET_MAP = new HashMap<>();

    static {
        for (AgeBracket ageBracket : values()) {
            AGE_BRACKET_MAP.put(ageBracket.label.toLowerCase(), ageBracket);
        }
    }

    private final String label;

    AgeBracket(String label) {
        this.label = label;
    }

    public static AgeBracket fromString(String value) {
        return AGE_BRACKET_MAP.get(value.toLowerCase());
    }
}
