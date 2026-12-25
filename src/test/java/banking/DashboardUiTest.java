package banking;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class DashboardUiTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Uncomment the line below to run without opening a visible browser window
        // options.addArguments("--headless=new");
        driver = new ChromeDriver(options);

        String fileUrl = Paths.get("ui", "dashboard.html")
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
    void testVerifiedState_AllButtonsEnabled() {
        WebElement statusLabel = driver.findElement(By.id("status-label"));
        assertEquals("Verified", statusLabel.getText());

        assertTrue(driver.findElement(By.id("btn-deposit")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-withdraw")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-transfer")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-statement")).isEnabled());
    }

    @Test
    void testSuspendedState_WithdrawAndTransferDisabled() {
        Select stateDropdown = new Select(driver.findElement(By.id("state-selector")));
        stateDropdown.selectByValue("Suspended");

        assertEquals("Suspended", driver.findElement(By.id("status-label")).getText());
        assertTrue(driver.findElement(By.id("btn-deposit")).isEnabled());
        assertFalse(driver.findElement(By.id("btn-withdraw")).isEnabled());
        assertFalse(driver.findElement(By.id("btn-transfer")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-statement")).isEnabled());
    }

    @Test
    void testClosedState_AllTransactionButtonsDisabled() {
        Select stateDropdown = new Select(driver.findElement(By.id("state-selector")));
        stateDropdown.selectByValue("Closed");

        assertEquals("Closed", driver.findElement(By.id("status-label")).getText());
        assertFalse(driver.findElement(By.id("btn-deposit")).isEnabled());
        assertFalse(driver.findElement(By.id("btn-withdraw")).isEnabled());
        assertFalse(driver.findElement(By.id("btn-transfer")).isEnabled());
        assertTrue(driver.findElement(By.id("btn-statement")).isEnabled());
    }

    @Test
    void testValidDeposit_UpdatesBalanceAndShowsSuccess() {
        driver.findElement(By.id("amount-input")).sendKeys("250");
        driver.findElement(By.id("btn-deposit")).click();

        assertEquals("$1250.00", driver.findElement(By.id("balance-value")).getText());
        WebElement notify = driver.findElement(By.id("notification-box"));
        assertTrue(notify.isDisplayed());
        assertEquals("Deposit successful", notify.getText());
    }

    @Test
    void testNegativeDeposit_ShowsValidationError() {
        driver.findElement(By.id("amount-input")).sendKeys("-100");
        driver.findElement(By.id("btn-deposit")).click();

        assertEquals("$1000.00", driver.findElement(By.id("balance-value")).getText());
        WebElement notify = driver.findElement(By.id("notification-box"));
        assertTrue(notify.isDisplayed());
        assertTrue(notify.getText().contains("Invalid amount"));
    }

    @Test
    void testOverdraftWithdrawal_ShowsInsufficientBalanceError() {
        driver.findElement(By.id("amount-input")).sendKeys("2000");
        driver.findElement(By.id("btn-withdraw")).click();

        assertEquals("$1000.00", driver.findElement(By.id("balance-value")).getText());
        WebElement notify = driver.findElement(By.id("notification-box"));
        assertTrue(notify.isDisplayed());
        assertEquals("Insufficient balance", notify.getText());
    }

    @Test
    void testTransferWithoutRecipient_ShowsRecipientError() {
        driver.findElement(By.id("amount-input")).sendKeys("100");
        driver.findElement(By.id("btn-transfer")).click();

        WebElement notify = driver.findElement(By.id("notification-box"));
        assertTrue(notify.isDisplayed());
        assertEquals("Recipient account number is required", notify.getText());
    }
}