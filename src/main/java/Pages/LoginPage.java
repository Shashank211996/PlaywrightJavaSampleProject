package Pages;


import com.microsoft.playwright.Locator;

public class LoginPage extends BasePage implements IPage {

    @Override
    public boolean clickElement(String text) throws Exception {
        Locator loc = null;
        switch (text) {
            case "LogginButton":
                loc = page.locator("//button[@type='submit']");
                break;

            default:
                throw new IllegalArgumentException("Unknown element: " + text);
        }

        if (loc != null) {
            loc.click();
            return true;
        } else {
            throw new Exception("Locator not found for element: " + text);
        }
    }

    @Override
    public boolean enterValue(String value, String place) throws Exception{
        Locator loc = null;
        switch (place) {
            case "Username":
                loc = page.locator("//input[@placeholder='Email address or phone number']");
                break;
            case "Password":
                loc = page.locator("//input[@placeholder='Password']");
                break;

            default:
                throw new IllegalArgumentException("Unknown element: " + place);
        }

        if (loc != null) {
            loc.fill(value);
            return true;
        } else {
            throw new Exception("Locator not found for element: " + place);
        }
    }
}
