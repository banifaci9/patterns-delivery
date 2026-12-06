package ru.netology.delivery;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;
import ru.netology.delivery.data.DeliveryData;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

class DeliveryTest {
    private static final Duration NOTIFICATION_TIMEOUT = Duration.ofSeconds(15);

    @Test
    void shouldRescheduleDelivery() {
        DeliveryData client = DataGenerator.generateClient();
        String firstDate = DataGenerator.generateDate(4);
        String newDate = DataGenerator.generateDate(7);

        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue(client.getCity());
        $("[data-test-id='name'] input").setValue(client.getName());
        $("[data-test-id='phone'] input").setValue(client.getPhone());
        $("[data-test-id='agreement']").click();

        SelenideElement dateInput = $("[data-test-id='date'] input");
        SelenideElement scheduleButton = $$("button").findBy(exactText("Запланировать"));
        SelenideElement successMessage = $("[data-test-id='success-notification'] .notification__content");

        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), firstDate);
        scheduleButton.click();
        successMessage.shouldHave(exactText("Встреча успешно запланирована на " + firstDate),
                NOTIFICATION_TIMEOUT);

        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), newDate);
        scheduleButton.click();

        SelenideElement replanNotification = $("[data-test-id='replan-notification']");
        replanNotification.shouldBe(visible, NOTIFICATION_TIMEOUT)
                .$$("button").findBy(exactText("Перепланировать")).click();

        successMessage.shouldHave(exactText("Встреча успешно запланирована на " + newDate),
                NOTIFICATION_TIMEOUT);
    }
}
