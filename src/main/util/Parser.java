package util;

import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private static final Pattern PATTERN = Pattern.compile("(\\w+)\\.(\\w+)=([^,*]+)");

    private static final Map<String, BiConsumer<Video, String>> VIDEO_MAP = new HashMap<>();
    private static final Map<String, BiConsumer<Viewer, String>> VIEWER_MAP = new HashMap<>();

    static {
        VIDEO_MAP.put("category", (video, value) -> video.setCategory(Category.fromString(value)));
        VIDEO_MAP.put("viewCount", (video, value) -> video.setViewCount(Long.parseLong(value)));
        VIDEO_MAP.put("commentCount", (video, value) -> video.setCommentCount(Long.parseLong(value)));

        VIEWER_MAP.put("age", (viewer, value) -> viewer.setAge(AgeBracket.fromString(value)));
        VIEWER_MAP.put("gender", (viewer, value) -> viewer.setGender(Gender.valueOf(value)));
        VIEWER_MAP.put("subscribed", (viwer, value) -> viwer.setSubscribed(SubscriptionStatus.valueOf(value)));
        VIEWER_MAP.put("interests", (viewer, value) -> {
                String[] interests = value.split(";");
                List<Category> categories = new ArrayList<>(interests.length);
                for (String i : interests) {
                    categories.add(Category.fromString(i));
                }
                viewer.setInterests(categories);
            }
        );
    }

    public static Video videoParser(String input) {
        Video video = new Video();

        parser(input, video, "video", VIDEO_MAP);

        return video;
    }

    public static Viewer viewerParser(String input) {
        Viewer viewer = new Viewer();

        parser(input, viewer, "viewer", VIEWER_MAP);

        return viewer;
    }

    private static <T> void parser(String input, T target, String mapKey, Map<String, BiConsumer<T, String>> map) {
        Matcher matches = PATTERN.matcher(input);
        while (matches.find()) {
            if (matches.group(1).equals(mapKey)) {
                BiConsumer<T, String> setter = map.get(matches.group(2));
                if (setter != null) {
                    try {
                        setter.accept(target, matches.group(3));
                    } catch (Exception ignored) {

                    }
                }
            }

        }
    }
}
