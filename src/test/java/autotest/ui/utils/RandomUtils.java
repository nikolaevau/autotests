package autotest.ui.utils;

import java.util.*;

public class RandomUtils {
    private static final Random random = new Random();

    public static String getRandomGender() {
        String[] genders = {"Male", "Female", "Other"};
        return genders[random.nextInt(genders.length)];
    }

    public static List<String> getRandomHobbies() {
        String[] allHobbies = {"Sports", "Reading", "Music"};
        int count = 1 + random.nextInt(3);
        return Arrays.asList(allHobbies)
                .subList(0, count);
    }

    public static String getRandomSubject() {
        String[] subjects = {
                "Maths", "Chemistry", "Computer Science",
                "Commerce", "Economics", "English"
        };
        return subjects[random.nextInt(subjects.length)];
    }
    public static String getRandomState() {
        String[] states = {"NCR", "Uttar Pradesh", "Haryana", "Rajasthan"};
        return states[random.nextInt(states.length)];
    }

    public static String getRandomCity(String state) {
        Map<String, String[]> stateCities = new HashMap<>();
        stateCities.put("NCR", new String[]{"Delhi", "Gurgaon", "Noida"});
        stateCities.put("Uttar Pradesh", new String[]{"Agra", "Lucknow", "Merrut"});
        stateCities.put("Haryana", new String[]{"Karnal", "Panipat"});
        stateCities.put("Rajasthan", new String[]{"Jaipur", "Jaiselmer"});

        String[] cities = stateCities.get(state);
        if (cities != null && cities.length > 0) {
            return cities[random.nextInt(cities.length)];
        }
        return "Delhi";
    }
}
