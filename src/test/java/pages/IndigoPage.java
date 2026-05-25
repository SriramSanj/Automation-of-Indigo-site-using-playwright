package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

public class IndigoPage {

    Page page;

    public IndigoPage(Page page) {
        this.page = page;
    }

    public void fullFlow() {

        // ---------------- LOGIN ----------------
        page.locator("#userNavBtn").click();
        page.waitForTimeout(2000);

        page.locator("a[title='Customer']").click(new Locator.ClickOptions().setForce(true));

        // MOBILE NUMBER
        page.locator("#input-userInput").fill("9353554496");

        page.locator("button:has-text('Continue')")
                .click(new Locator.ClickOptions().setForce(true));

        // ---------------- PERSONAL DETAILS ----------------
        page.waitForSelector("#input-firstName");

        page.getByLabel("female").click();

        page.locator("#input-firstName").fill("Sanju");
        page.locator("#input-lastName").fill("Sriram");
        page.locator("#input-undefined").fill("20-11-2004");
        page.locator("#input-email").fill("sriram.sanji.bly@gmail.com");

        page.getByRole(AriaRole.CHECKBOX,
                new Page.GetByRoleOptions().setName("I agree to the Privacy Policy"))
            .click();
        
        try {
            Locator cookieBtn = page.locator("button:has-text('Accept Cookies')");

            if (cookieBtn.isVisible()) {
                cookieBtn.click();
                page.waitForTimeout(1000);
                System.out.println("--> Cookie popup removed");
            }

        } catch (Exception e) {
            System.out.println("--> Cookie not present");
        }

        Locator continueBtn = page.locator("button:has-text('Continue')").last();

     // scroll (optional now)
     continueBtn.scrollIntoViewIfNeeded();

     // click
     continueBtn.click(new Locator.ClickOptions().setForce(true));

     System.out.println("--> Continue clicked");
        // ---------------- OTP ----------------
        System.out.println("--> Enter OTP manually (phone + email)");
        page.waitForTimeout(15000); // you enter OTP

        // ✅ Auto click verify OTP (if present)
        try {
            page.locator("#phoneVerificationControl-readOnly_but_verify_code")
                    .click(new Locator.ClickOptions().setTimeout(5000).setForce(true));

            System.out.println("--> Verify OTP clicked");

        } catch (Exception e) {
            System.out.println("--> OTP auto verified / button skipped");
        }
        
        Locator continueBtn1 = page.locator("button:has-text('Continue')");

     // ✅ Wait until button becomes enabled
     page.waitForFunction(
         "btn => !btn.disabled",
         continueBtn1.elementHandle()
     );

     // Optional: small wait for UI
     page.waitForTimeout(1000);

     // ✅ Now click
     continueBtn1.click();

     System.out.println("--> Continue clicked after OTP");

        // ---------------- CREATE PASSWORD ----------------
     System.out.println("Waiting for password screen...");

  // wait for password field correctly
  page.waitForSelector("#input-NewPassword");

  // fill password
  page.locator("#input-NewPassword").fill("Sanji@04");
  page.locator("#input-ConfirmNewPassword").fill("Sanji@04");

  // click enroll
  Locator enrollBtn = page.locator("button:has-text('Enrol Now')");

  // wait until enabled
  page.waitForSelector("button:has-text('Enrol Now'):enabled");

  // click
  enrollBtn.click();

  System.out.println("--> Password created & Enrolled");

//---------------- WAIT FOR HOME ----------------

System.out.println("--> Password submitted");


// Force navigation to clean homepage
page.navigate("https://www.goindigo.in/");

page.waitForLoadState(LoadState.DOMCONTENTLOADED);
page.waitForTimeout(5000);

// Handle cookie again (important)
try {
 if (page.locator("text=Accept Cookies").isVisible()) {
     page.locator("text=Accept Cookies").click();
 }
} catch (Exception ignored) {}

// Click TO field
page.locator("text=Going to?").click();

// Wait for dropdown
page.waitForSelector("text=BOM");

// Click Mumbai using airport code 
page.locator("text=BOM").click();

System.out.println("--> Destination selected");


// Click Departure field
Locator departure = page.locator("div.booking-widget-field[aria-label*='departureDate']");

departure.scrollIntoViewIfNeeded();

try {
 departure.click();
} catch (Exception e) {
 page.evaluate("el => el.click()", departure);
}


// Step 1: Open calendar
page.locator("div.booking-widget-field[aria-label*='departureDate']").click();


// Step 2: WAIT until date changes from "22 May"
page.waitForFunction(
 "() => !document.querySelector(\"div.booking-widget-field span\").innerText.includes('21 May')"
);

System.out.println("--> Date updated continuing...");

// Search
page.locator("button:has-text('Search')")
     .click(new Locator.ClickOptions().setForce(true));

System.out.println("--> Search clicked");

// Select Low cost first
page.waitForSelector("text=Low cost first");
page.locator("text=Low cost first").click();

System.out.println("--> Low cost filter clicked");

// Step 1: Wait after applying low cost filter
System.out.println("--> Please manually click any flight");

// Wait for actual Next button
page.waitForSelector("#continueNextButton",
     new Page.WaitForSelectorOptions().setTimeout(60000));

System.out.println("--> Flight selected manually");

// Click correct Next button
page.locator("#continueNextButton")
 .click(new Locator.ClickOptions().setForce(true));

System.out.println("--> Next clicked successfully");
        // ---------------- PASSENGER ----------------
// Female
page.locator("input[value='Female']").click();

// First Name
page.locator("input[placeholder='First and Middle Name']").fill("Sanju");

// Last Name
page.locator("input[placeholder='Last Name']").fill("Sriram");

// DOB
page.locator("input[placeholder='Date of Birth (Optional)']")
 .fill("20-11-2004");

System.out.println("--> DOB entered");

// Scroll to contact section
page.mouse().wheel(0, 1500);

// Fill MOBILE NUMBER (correct field only)
page.locator("input[aria-label='Flyer’s primary mobile number']")
 .fill("9353554496");

System.out.println("--> Mobile entered");

// Fill EMAIL
page.locator("#input-email").fill("sriram.sanji.bly@gmail.com");

System.out.println("--> Email entered");

// Click Next (no checkbox)
Locator nextBtn = page.locator("button:has-text('Next')");

nextBtn.scrollIntoViewIfNeeded();

nextBtn.click(new Locator.ClickOptions().setForce(true));

System.out.println("--> Next clicked");

// ADD-ON PAGE → NEXT
// Step 1: Get ONLY the actual Next button
Locator nextBtn1 = page.getByRole(
 AriaRole.BUTTON,
 new Page.GetByRoleOptions().setName("Next").setExact(true)
);

// Step 2: Wait until enabled
while (nextBtn1.isDisabled()) {
 page.waitForTimeout(1000);
}

System.out.println("--> Next button enabled");

// Step 3: Scroll into view
nextBtn1.scrollIntoViewIfNeeded();

// Step 4: Click
nextBtn1.click(new Locator.ClickOptions().setForce(true));

System.out.println("--> Final Next clicked successfully");

// SEAT PAGE → SKIP OR NEXT
try {
 page.locator("button:has-text('Skip')").click();
 System.out.println("--> Seat skipped");
} catch (Exception e) {
 page.locator("button:has-text('Next')")
     .click(new Locator.ClickOptions().setForce(true));
}


// TRIP SUMMARY → NEXT
Locator next2 = page.locator("button:has-text('Next')");
next2.scrollIntoViewIfNeeded();
next2.click(new Locator.ClickOptions().setForce(true));

System.out.println("--> Trip summary Next clicked");


// Step 1: Wait after manual UPI expand
System.out.println("--> Expand UPI manually");

page.waitForTimeout(5000);  // give time after manual action


// Step 2: Click Generate using JavaScript
page.evaluate("""
 () => {
     const btn = Array.from(document.querySelectorAll('article'))
         .find(el => el.innerText.trim() === 'Generate');
     if (btn) btn.click();
 }
""");

System.out.println("--> Generate clicked using JS");
    }
}