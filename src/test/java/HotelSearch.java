import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class HotelSearch {
    @Test
    public void searchHotel() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.kurs-selenium.pl/demo/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement hotelField = driver.findElement(By.xpath("//span[text()='Search by Hotel or City Name']"));
        hotelField.click();
        WebElement hotelInput = driver.findElement(By.xpath("//div[@id='select2-drop']//input[@type='text']"));
        hotelInput.sendKeys("Dubai");
        driver.findElement(By.xpath("//span[@class='select2-match' and text()='Dubai']")).click();
        WebElement checkInInput = driver.findElement(By.name("checkin"));
        checkInInput.sendKeys("17/02/2026");
        WebElement checkOutInput = driver.findElement(By.name("checkout"));
        //checkOutInput.sendKeys("25/02/2026");
        checkOutInput.click();
        driver.findElements(By.xpath("//td[@class='day ' and text()='25']"))
                .stream()
                .filter(el->el.isDisplayed())
                .findFirst()
                .ifPresent(el -> el.click());
        WebElement travellersInput = driver.findElement(By.id("travellersInput"));
        travellersInput.click();
        WebElement adultPlusButton = driver.findElement(By.id("adultPlusBtn"));
        adultPlusButton.click();
        WebElement chidlPlusButton = driver.findElement(By.id("childPlusBtn"));
        chidlPlusButton.click();
        WebElement searchButton = driver.findElement(By.xpath("//button[text()=' Search']"));
        searchButton.click();

//        List<WebElement> hotelList = driver.findElements(By.xpath("//h4[contains(@class,'list_title')]"));
//
//        System.out.println(hotelList.size());
//
//        for ( WebElement hotel : hotelList){
//            System.out.println("1" + hotel.getAttribute("textContent"));
//        }
        List <String> hotelNames = driver.findElements(By.xpath("//h4[contains(@class,'list_title')]//b"))
                .stream()
                .map(el->el.getAttribute("textContent"))
                .collect(Collectors.toList());

        System.out.println(hotelNames.size());

//        for ( String hotel : hotelNames){
//           System.out.println("2" + hotel);
//        }

        hotelNames.forEach(el-> System.out.println(el));

        Assert.assertEquals("Jumeirah Beach Hotel", hotelNames.get(0));
        Assert.assertEquals("Oasis Beach Tower", hotelNames.get(1));
        Assert.assertEquals("Rose Rayhaan Rotana", hotelNames.get(2));
        Assert.assertEquals("Hyatt Regency Perth", hotelNames.get(3));
    }




}
