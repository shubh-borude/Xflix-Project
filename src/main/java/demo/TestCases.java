package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;
    WebDriverWait wait;

    public TestCases() {
        System.out.println("Constructor: TestCases");
        WebDriverManager.chromedriver().timeout(120).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(120));
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Test Case 01: started");
        driver.get("https://xflix-qa.vercel.app/");

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("xflix")) {
            System.out.println("Test Case 01: Passed");
        } else {
            System.out.println("Test Case 01: Failed");
        }

        System.out.println("Test Case 01: Ended");
    }

    public void testCase02() {
        System.out.println("Test Case 02: started");
        driver.get("https://xflix-qa.vercel.app/");

        WebElement searchInput = driver.findElement(By.className("search-input"));
        searchInput.sendKeys("frameworks");

        List<WebElement> searchResults = driver.findElements(By.className("video-title"));

        for (WebElement result : searchResults) {
            if (result.getText().toLowerCase().contains("frameworks")) {
                System.out.println("Test Case 02: Valid Search: Passed");
            } else {
                System.out.println("Test Case 02: Valid Search: Failed");
            }
        }
        searchInput.clear();
        searchInput.sendKeys("selenium");

        WebElement noSearchFound = driver.findElement(
                By.xpath("//div[text()='No Search is found :( . Please try searching some other movies.']"));
        if (noSearchFound.isDisplayed()) {
            System.out.println("Test Case 02: Invalid Search: Passed");
        } else {
            System.out.println("Test Case 02: Invalid Search: Failed");
        }
        System.out.println("Test Case 02: Ended");
    }

    public void testCase03() {
        System.out.println("Test Case 03: started");
        driver.get("https://xflix-qa.vercel.app/");

        List<WebElement> tittleElementBeforeFilter = driver.findElements(By.className("video-title"));

        List<String> tittleBeforeFilter = new ArrayList<>();
        for (WebElement tittleElement : tittleElementBeforeFilter) {
            tittleBeforeFilter.add(tittleElement.getText());
        }

        WebElement filterDropDown = driver.findElement(By.id("sortBySelect"));
        Select select = new Select(filterDropDown);
        select.selectByVisibleText("Sort By: View Count");

        List<WebElement> tittleElementAfterFilter = driver.findElements(By.className("video-title"));

        List<String> tittleAfterFilter = new ArrayList<>();

        for (WebElement tittleElement : tittleElementAfterFilter) {
            tittleAfterFilter.add(tittleElement.getText());
        }
        if (!tittleBeforeFilter.equals(tittleAfterFilter)) {
            System.out.println("Test Case 03: Filter Functionality: Passed");
        } else {
            System.out.println("Test Case 03: Filter Functionality: Failed");
        }

        System.out.println("Test Case 03: Ended");
    }

    public void testCase04() {
        System.out.println("Test Case 04: started");
        driver.get("https://xflix-qa.vercel.app/");

        WebElement uploadButton = driver.findElement(By.xpath("//button[@class='header-btn btn-upload']"));
        uploadButton.click();
        WebElement uploadVideoButton = driver.findElement(By.xpath("//button[text()='upload video']"));
        uploadVideoButton.click();

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        if (alertText.contains("should not be empty")) {
            System.out.println("Test Case 04: Alert Message: Passed");
        } else {
            System.out.println("Test Case 04: Alert Message: Failed");
        }
        alert.accept();

        WebElement videoLink = driver.findElement(By.name("videoLink"));
        WebElement thumbNailImage = driver.findElement(By.name("previewImage"));
        WebElement tittle = driver.findElement(By.name("title"));

        videoLink.sendKeys("https://www.youtube.com/embed/GWfYHEuWh-k?si=UDwVjalFUBUEXxUT0");
        thumbNailImage.sendKeys("https://www.crio.do/blog/content/images/size/w1000/2020/08/Aug_04--1-.png");
        tittle.sendKeys("ABCD");

        Select genreDropDown = new Select(driver.findElement(By.id("genre-modal-dropdown")));
        genreDropDown.selectByVisibleText("Sports");

                Select ageDropDown = new Select(driver.findElement(By.id("age-modal-dropdown")));
        ageDropDown.selectByVisibleText("18+");

        WebElement dateField = driver.findElement(By.name("releaseDate"));
        dateField.sendKeys("25-07-2025");

        uploadVideoButton.click();

        Alert alert2 = driver.switchTo().alert();
        String alertSuccessText = alert2.getText();

        if (alertSuccessText.contains("Video Posted Successfully!")) {
            System.out.println("Test Case 04: Video Upload: Passed");
        } else {
            System.out.println("Test Case 04: Video Upload: Failed");
        }
        alert2.accept();

        System.out.println("Test Case 04: Ended");
    }

    public void testCase05() {
        System.out.println("Test Case 05: started");
        driver.get("https://xflix-qa.vercel.app/");
        WebElement firstElement = driver.findElement(By.className("video-title"));
        firstElement.click();

        WebElement beforelikeClick= driver.findElement(By.xpath("//button[@class='btn btn-like']"));
        String likeCountBefore = beforelikeClick.getText();
        beforelikeClick.click();

        String currentURL = driver.getCurrentUrl();``
        driver.switchTo().newWindow(WindowType.TAB);
        
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);

        driver.switchTo().window(windowList.get(1));
        driver.get(currentURL);

         WebElement afterlikeClick = driver.findElement(By.xpath("//button[@class='btn btn-like']"));
         String likeCountAfter = afterlikeClick.getText();

        if (!likeCountBefore.equals(likeCountAfter)) {
            System.out.println("Test Case 05: Like Functionality: Passed");
        } else {
            System.out.println("Test Case 05: Like Functionality: Failed");
        }
        System.out.println("Test Case 05: Ended");

    }
}