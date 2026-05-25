package base;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

public class BaseTest {

    protected static Playwright playwright;
    protected static Browser browser;
    protected static Page page;

    public static void setUp() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("chrome")
                        .setHeadless(false)
                        .setSlowMo(300)
        );

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(1280, 800)
                .setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/120 Safari/537.36");

        BrowserContext context = browser.newContext(contextOptions);

        page = context.newPage();

        page.navigate("https://www.goindigo.in/",
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED) 
                        .setTimeout(60000) 
        );

        page.waitForTimeout(5000);
    }

    public static void tearDown() {
        page.waitForTimeout(10000);
        browser.close();
        playwright.close();
    }
}