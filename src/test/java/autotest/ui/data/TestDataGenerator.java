package autotest.ui.data;

import com.github.javafaker.Faker;
import java.util.Locale;

public class TestDataGenerator {
    private static final Faker fakerRu = new Faker(new Locale("ru"));
    private static final Faker fakerEn = new Faker(new Locale("en"));

    public static String getRandomFirstName() {
        return fakerRu.name().firstName();
    }

    public static String getRandomLastName() {
        return fakerRu.name().lastName();
    }

    public static String getRandomEmail() {
        return fakerEn.internet().emailAddress();
    }

    public static String getRandomPhone() {
        return "9" + fakerRu.number().digits(9);
    }

    public static String getRandomAddress() {
        return fakerRu.address().fullAddress();
    }
}
