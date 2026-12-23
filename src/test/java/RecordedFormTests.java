import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

public class RecordedFormTests {

    @BeforeAll
    static void beforeAll() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void fillFormRecordedTest() {
        open("/automation-practice-form");
        executeJavaScript("document.querySelectorAll('#fixedban, footer, #adplus-anchor, iframe').forEach(e => e.remove())");

        $("#firstName").setValue("Alex");
        $("#lastName").setValue("Egorov");
        $("#userEmail").setValue("alex@egorov.com");
        $("#genterWrapper").$(byText("Other")).click();
        $("#userNumber").setValue("1234567890");

        $("#firstName").shouldHave(value("Alex"));
        $("#lastName").shouldHave(value("Egorov"));
        $("#userEmail").shouldHave(value("alex@egorov.com"));
        $("#userNumber").shouldHave(value("1234567890"));
    }
}