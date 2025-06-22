package setpDefinitions;

import Pages.BasePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BasePage{

    @Before
    public void setUp (){
        System.out.println("Before hooks");
        getBrowser();
    }

    @After
    public void tearDown(){
        System.out.println("After hooks");
    }
}
