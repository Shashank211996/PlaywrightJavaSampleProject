package Pages;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import common.ConfigUtil;
import org.testng.Assert;

import java.nio.file.Paths;

public class BasePage extends ConfigUtil{
    Playwright playwright = Playwright.create();
   String browserName = config.getProperty("browserType");
  public static String baseUrl = config.getProperty("base_URL");
    public static Page page ;

    @Override
   public void getBrowser() {
            switch (browserName){
            case "Chrome":
            System.out.println("Test Browser Before Run");
                     browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setExecutablePath
                     (Paths.get("C://Program Files//Google//Chrome//Application//chrome.exe")).setHeadless(false));
                 page = browser.newPage();
                 page.waitForLoadState();
                 page.waitForTimeout(30000);
            break;
            default:
                Assert.fail("failed");

        }

    }
    public IPage GetObjectPage (String pageName){
        IPage pageObj = null;
        pageName = pageName.toLowerCase();

        switch(pageName) {
            case "login":
                pageObj = new LoginPage();
                break;
            case "dashboard":
//                pageObj = new DashboardPage();
                break;
            case "home":
//                pageObj = new HomePage();
                break;
            default:
                throw new IllegalArgumentException("Unknown page: " + pageName);
        }

        return pageObj;
    }

}
