package banking;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class LoginUITest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);

        String fileUrl = Paths.get("ui", "login.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(fileUrl);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testBlankClientId_ShowsError() {
        driver.findElement(By.id("btn-login")).click();
        WebElement err = driver.findElement(By.id("login-error"));
        assertTrue(err.isDisplayed());
        assertEquals("Client ID cannot be blank.", err.getText());
    }

    @Test
    void testInvalidClientIdFormat_ShowsError() {
        driver.findElement(By.id("client-id")).sendKeys("12345678");
        driver.findElement(By.id("password-input")).sendKeys("pass123");
        driver.findElement(By.id("role-client")).click();
        driver.findElement(By.id("btn-login")).click();

        assertEquals("Invalid format. Expected format: ACC-XXXX.",
                driver.findElement(By.id("login-error")).getText());
    }

    @Test
    void testShortPassword_ShowsError() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-1001");
        driver.findElement(By.id("password-input")).sendKeys("123");
        driver.findElement(By.id("role-client")).click();
        driver.findElement(By.id("btn-login")).click();

        assertEquals("Password must be at least 4 characters long.",
                driver.findElement(By.id("login-error")).getText());
    }

    @Test
    void testLongPassword_ShowsError() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-1001");
        driver.findElement(By.id("password-input")).sendKeys("123456789");
        driver.findElement(By.id("role-client")).click();
        driver.findElement(By.id("btn-login")).click();

        assertEquals("Password cannot exceed 8 characters.",
                driver.findElement(By.id("login-error")).getText());
    }

    @Test
    void testSpecialCharPassword_ShowsError() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-1001");
        driver.findElement(By.id("password-input")).sendKeys("pass@1");
        driver.findElement(By.id("role-client")).click();
        driver.findElement(By.id("btn-login")).click();

        assertEquals("Password must contain alphanumeric characters only.",
                driver.findElement(By.id("login-error")).getText());
    }

    @Test
    void testMissingRole_ShowsError() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-1001");
        driver.findElement(By.id("password-input")).sendKeys("pass12");
        driver.findElement(By.id("btn-login")).click();

        assertEquals("Please select a user role.",
                driver.findElement(By.id("login-error")).getText());
    }

    @Test
    void testValidClientLogin_RoutesToDashboard() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-1001");
        driver.findElement(By.id("password-input")).sendKeys("pass12");
        driver.findElement(By.id("role-client")).click();
        driver.findElement(By.id("btn-login")).click();

        assertTrue(driver.getCurrentUrl().endsWith("dashboard.html"));
    }

    @Test
    void testValidAdminLogin_RoutesToAdminPage() {
        driver.findElement(By.id("client-id")).sendKeys("ACC-9999");
        driver.findElement(By.id("password-input")).sendKeys("admin1");
        driver.findElement(By.id("role-admin")).click();
        driver.findElement(By.id("btn-login")).click();

        assertTrue(driver.getCurrentUrl().endsWith("admin.html"));
    }
}