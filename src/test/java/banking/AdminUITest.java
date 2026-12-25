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

public class AdminUITest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);

        String adminUrl = Paths.get("ui", "admin.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(adminUrl);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testVerifyUnverifiedAccount_TransitionsToVerified() {
        driver.findElement(By.id("btn-verify-ACC-1002")).click();

        assertEquals("Verified", driver.findElement(By.id("status-ACC-1002")).getText());
        assertTrue(driver.findElement(By.id("audit-log")).getText().contains("ALLOWED — ACC-1002: Unverified -> Verified"));
    }

    @Test
    void testAppealClosedAccount_IsBlocked() {
        driver.findElement(By.id("btn-appeal-ACC-1004")).click();

        assertEquals("Closed", driver.findElement(By.id("status-ACC-1004")).getText());
        WebElement alert = driver.findElement(By.id("admin-alert"));
        assertTrue(alert.isDisplayed());
        assertEquals("Illegal transition: Cannot Appeal an account in Closed state.", alert.getText());
        assertTrue(driver.findElement(By.id("audit-log")).getText().contains("BLOCKED — ACC-1004"));
    }

    @Test
    void testSuspendClient_SyncsAndLocksDashboard() {
        driver.findElement(By.id("btn-suspend-ACC-1001")).click();
        assertEquals("Suspended", driver.findElement(By.id("status-ACC-1001")).getText());

        // Navigate to dashboard.html and confirm real-time lockout via localStorage
        String dashboardUrl = Paths.get("ui", "dashboard.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(dashboardUrl);

        assertEquals("Suspended", driver.findElement(By.id("status-label")).getText());
        assertFalse(driver.findElement(By.id("btn-withdraw")).isEnabled());
        assertFalse(driver.findElement(By.id("btn-transfer")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-deposit")).isEnabled());
    }
}