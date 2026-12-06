package ru.netology.delivery.data;

import com.github.javafaker.Faker;

import java.util.Locale;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataGenerator {

    private static final Faker FAKER = new Faker(new Locale("ru"));
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private static final String[] CITIES = {
            "Москва",
            "Санкт-Петербург",
            "Казань",
            "Нижний Новгород",
            "Екатеринбург"
    };

    private DataGenerator() {
        // Utility class
    }

    public static String generateCity() {
        return CITIES[FAKER.number().numberBetween(0, CITIES.length)];
    }

    public static String generateName() {
        String lastName = cleanRussianName(FAKER.name().lastName());
        String firstName = cleanRussianName(FAKER.name().firstName());

        if (lastName.isEmpty() || firstName.isEmpty()) {
            return "Иван Петров";
        }

        return lastName + " " + firstName;
    }

    private static String cleanRussianName(String value) {
        return value
                .replaceAll("[^А-Яа-яЁё -]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    public static String generatePhone() {
        return FAKER.numerify("+79#########");
    }

    public static String generateDate(int daysAhead) {
        return LocalDate.now().plusDays(daysAhead).format(DATE_FORMAT);
    }

    public static DeliveryData generateClient() {
        return new DeliveryData(
                generateCity(),
                generateName(),
                generatePhone()
        );
    }
}
