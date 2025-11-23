import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
   public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://the-internet.herokuapp.com/login");
       WebElement username = driver.findElement(By.id("username"));
       username.sendKeys("tomsmith");
       WebElement pass = driver.findElement(By.id("password"));
       pass.sendKeys("SuperSecretPassword!");
       WebElement login = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
       login.click();

    }
}
