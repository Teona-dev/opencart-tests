package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class OpenCartTests {

    private WebDriver driver;
    private final String BASE_URL = "http://localhost:8081";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void homePageShouldOpen() {
        driver.get(BASE_URL);

        assertTrue(driver.getTitle().toLowerCase().contains("store"));
    }

    @Test
    public void adminPageShouldOpen() {
        driver.get(BASE_URL + "/administration/");

        assertTrue(driver.getCurrentUrl().contains("administration"));
    }

    @Test
    public void adminUsernameFieldShouldBeVisible() {
        driver.get(BASE_URL + "/administration/");

        WebElement username = driver.findElement(By.name("username"));

        assertTrue(username.isDisplayed());
    }

    @Test
    public void adminPasswordFieldShouldBeVisible() {
        driver.get(BASE_URL + "/administration/");

        WebElement password = driver.findElement(By.name("password"));

        assertTrue(password.isDisplayed());
    }

    @Test
    public void adminLoginButtonShouldBeVisible() {
        driver.get(BASE_URL + "/administration/");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        assertTrue(loginButton.isDisplayed());
    }

    @Test
    public void searchInputShouldBeVisible() {
        driver.get(BASE_URL);

        WebElement searchInput = driver.findElement(By.name("search"));

        assertTrue(searchInput.isDisplayed());
    }

    @Test
    public void userCanTypeInSearchInput() {
        driver.get(BASE_URL);

        WebElement searchInput = driver.findElement(By.name("search"));
        searchInput.sendKeys("Mac");

        assertEquals("Mac", searchInput.getAttribute("value"));
    }

    @Test
    public void logoShouldBeVisible() {
        driver.get(BASE_URL);

        WebElement logo = driver.findElement(By.cssSelector("#logo, img[alt='Your Store']"));

        assertTrue(logo.isDisplayed());
    }

    @Test
    public void cartButtonShouldBeVisible() {
        driver.get(BASE_URL);

        WebElement cart = driver.findElement(By.id("header-cart"));

        assertTrue(cart.isDisplayed());
    }

    @Test
    public void searchPageShouldOpen() {
        driver.get(BASE_URL + "/index.php?route=product/search&search=Mac");

        assertTrue(driver.getCurrentUrl().contains("search=Mac"));
    }
}