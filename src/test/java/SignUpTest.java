import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class SignUpTest {
    @Test
    public void signUp() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.kurs-selenium.pl/demo/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        int randomNumber = (int) (Math.random()*1000);
        String email = "test" + randomNumber + "@test.com";
        String password = "password" + randomNumber;
        String lastName = "TestowyLastName";

        driver.findElements(By.xpath("//li[@id='li_myaccount']"))
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .ifPresent(WebElement::click);

        driver.findElements(By.xpath("//a[text()='  Sign Up']"))
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .ifPresent(WebElement::click);

        WebElement firstNameInput = driver.findElement(By.name("firstname"));
        firstNameInput.sendKeys("Kasia");

        WebElement lastNaneInput = driver.findElement(By.name("lastname"));
        lastNaneInput.sendKeys(lastName);

        WebElement phoneInput = driver.findElement(By.name("phone"));
        phoneInput.sendKeys("123456");

        WebElement emailInput = driver.findElement(By.name("email"));
        emailInput.sendKeys(email);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(password);

        WebElement confirmPasswordInput = driver.findElement(By.name("confirmpassword"));
        confirmPasswordInput.sendKeys(password);

        WebElement signUpButton = driver.findElement(By.xpath("//button[@type='submit' and text()=' Sign Up']"));
        signUpButton.click();

        WebElement header = driver.findElement(By.xpath("//h3[@class='RTL']"));


        Assert.assertTrue(header.getText().contains(lastName));
    }

}
