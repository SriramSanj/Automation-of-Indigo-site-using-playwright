package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

import org.testng.annotations.*;
import pages.IndigoPage;

public class IndigoTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("chrome")
                        .setHeadless(false)
                        .setArgs(java.util.Arrays.asList("--start-maximized")) 
        );

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null) // FULL SCREEN
        );

        page = context.newPage();

        page.navigate("https://www.goindigo.in/",
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                        .setTimeout(60000)
        );

        page.waitForTimeout(5000);
    }

    @Test
    public void completeFlow() {

        IndigoPage indigo = new IndigoPage(page);

        indigo.fullFlow();
    }

    @AfterClass
    public void tearDown() {

        page.waitForTimeout(15000);
        browser.close();
        playwright.close();
    }
}