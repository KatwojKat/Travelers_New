import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NoHotelSearch {

    @Test
    public void noHotelSearch(){
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.kurs-selenium.pl/demo/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        WebElement checkInInput = driver.findElement(By.name("checkin"));
        checkInInput.sendKeys("22/03/2026");

        WebElement checkOutInout = driver.findElement(By.name("checkout"));
        checkOutInout.click();
        driver.findElements(By.xpath("//td[@class='day ' and text()='28']"))
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .ifPresent(WebElement::click);

        WebElement travellersInput = driver.findElement(By.id("travellersInput"));
        travellersInput.click();

        WebElement childPlusButton = driver.findElement(By.id("childPlusBtn"));
        childPlusButton.click();

        WebElement searchButton = driver.findElement(By.xpath("//button[text()=' Search']"));
        searchButton.click();

        WebElement header = driver.findElement(By.xpath("//h2[text()='No Results Found']"));

        Assert.assertEquals(header.getText(), "No Results Found");


    }
}
