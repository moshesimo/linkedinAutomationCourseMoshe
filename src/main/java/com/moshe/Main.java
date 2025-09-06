package com.moshe;
import net.bytebuddy.asm.Advice;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.Keys.BACK_SPACE;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
//---------- find element ex
//        WebDriver driver = new ChromeDriver();
//
//        driver.get("http://www.google.com");
//
//        WebElement searchElement = driver.findElement(By.name("q"));
//
//        searchElement.sendKeys("cheese!");
//
//        searchElement.submit();
//
//        driver.quit();

        //------------------click ex-----------------------

//        WebDriver driver = new ChromeDriver();
//
//        driver.get("https://formy-project.herokuapp.com/keypress");
//
//        WebElement nameElement = driver.findElement(By.id("name"));
//        //nameElement.click();
//        nameElement.sendKeys("moshe");
//        WebElement buttonElement = driver.findElement(By.id("button"));
//        buttonElement.click();
//
//        driver.quit();

        //------auto complete----------------------------
/*
        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/autocomplete");

        WebElement autoCompleteField = driver.findElement(By.id("autocomplete"));
        autoCompleteField.sendKeys("אבשלום 8");

        //כדי לבטל חלון שגיאה של גוגל
        try {
            WebElement ok = new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(@class,'dismissButton') or normalize-space(text())='OK']")));
            ok.click();

            // ❶ ריקון השדה בצורה יציבה: select-all + backspace
            autoCompleteField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);

// ❷ ממתינים שהערך באמת התרוקן
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(d -> autoCompleteField.getAttribute("value").isEmpty());

// ❸ מקלידים מחדש
            autoCompleteField.sendKeys("אבשלום");



        } catch (TimeoutException ignored) {
            // לא הופיע חלון – ממשיכים
        }

        // לחכות שתופיע לפחות הצעה אחת
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.cssSelector(".pac-item"), 0));

        autoCompleteField.sendKeys(Keys.ARROW_DOWN);
        autoCompleteField.sendKeys(Keys.ENTER);
        //autoCompleteField.click();

        //driver.quit();



*/
////-------- scroll / move to element---------
     /*   WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/scroll");

        Actions actions = new Actions(driver);
        WebElement name = driver.findElement(By.id("name"));
        actions.moveToElement(name);
        name.sendKeys("moshe");
*/

    //    driver.quit();
//------------------ switching between windows and accept alerts ---------
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/switch-window");

        WebElement newTabButton = driver.findElement(By.id("new-tab-button"));
        newTabButton.click();

        Thread.sleep(2000);

        String originalTab = driver.getWindowHandle();

        driver.switchTo().window(originalTab);

        Thread.sleep(2000);

        for(String tab : driver.getWindowHandles()){
            if(!tab.equals(originalTab)){
                driver.switchTo().window(tab);
                Thread.sleep(2000);
                break;
            }

        }

        driver.switchTo().window(originalTab);
        WebElement alertButton = driver.findElement(By.id("alert-button"));
        alertButton.click();

        Thread.sleep(1500);

        Alert alert = driver.switchTo().alert();

        alert.accept();

        Thread.sleep(1500);

*/
// ------- using modal and javascript executor
    /*    WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/modal");

        WebElement modalButton = driver.findElement(By.id("modal-button"));
        modalButton.click();

        Thread.sleep(1500);

        WebElement closeButton = driver.findElement(By.id("close-button"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",closeButton);

        //closeButton.click();

        Thread.sleep(1500);

*/
//-------------------drag and drop objects
/*
        WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/dragdrop");

        WebElement image = driver.findElement(By.id("image"));
        WebElement box = driver.findElement(By.id("box"));
        Actions actions = new Actions(driver);
        actions.dragAndDrop(image,box).build().perform();
        Thread.sleep(1500);

*/
//--------- find element by id css and xpath locators


     /*   WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/radiobutton");

        WebElement radioButton1 = driver.findElement(By.id("radio-button-1"));
        radioButton1.click();

        Thread.sleep(1500);

        WebElement radioButton2 = driver.findElement(By.cssSelector("input[value='option2'"));
        radioButton2.click();

        Thread.sleep(1500);

        WebElement radioButton3 = driver.findElement(By.xpath("/html/body/div/div[3]/input"));
        radioButton3.click();

        Thread.sleep(1500);
        driver.quit();
*/

        

    }



}
