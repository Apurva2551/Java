import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void LoginTest()
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        Login login = new Login(driver);
        login.setUsername("tomsmith");
        login.setPassword("SuperSecretPassword!");
        login.clickLogin();

    }
}
