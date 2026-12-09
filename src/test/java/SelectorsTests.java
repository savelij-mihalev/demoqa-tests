import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class SelectorsTests {

    @BeforeAll
    static void beforeAll() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void cssSelectorsTest() {
        open("/text-box");

        $("#userName").setValue("Alex Egorov");
        $("input[placeholder='name@example.com']").setValue("alex@egorov.com");
        $("textarea#currentAddress").setValue("Some street 1");
        $("#permanentAddress").setValue("Another street 2");
        $("#submit").click();

        $("#output #name").shouldHave(text("Alex Egorov"));
        $("#output #email").shouldHave(text("alex@egorov.com"));
        $("#output #currentAddress").shouldHave(text("Some street 1"));
        $("#output #permanentAddress").shouldHave(text("Another street 2"));
    }

    @Test
    void xpathSelectorsTest() {
        open("/text-box");

        $x("//*[@id='userName']").setValue("Alex Egorov");
        $x("//input[@placeholder='name@example.com']").setValue("alex@egorov.com");
        $x("//textarea[@id='currentAddress']").setValue("Some street 1");
        $x("//*[@id='permanentAddress']").setValue("Another street 2");
        $x("//*[@id='userName']/..").shouldBe(visible);
        $x("//button[text()='Submit']").click();

        $x("//*[@id='output']//*[@id='name']").shouldHave(text("Alex Egorov"));
        $x("//*[@id='output']//*[@id='email']").shouldHave(text("alex@egorov.com"));
        $x("//*[@id='output']//*[@id='currentAddress']").shouldHave(text("Some street 1"));
        $x("//*[@id='output']//*[@id='permanentAddress']").shouldHave(text("Another street 2"));
    }
}