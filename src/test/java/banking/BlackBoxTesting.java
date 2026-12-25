import org.example.Account;
import org.example.AccountService;
import org.example.ClientController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class BlackBoxTesting {

    @ParameterizedTest(name = "testID = {0}, status = {1}, amount = {2}, expectedResult = {3}, expectedBalance = {4}")
    @CsvSource({"DEP_01, Verified, 500, true, 1500",  // Normal Deposit
                "DEP_02, Verified, -100, false, 1000", // A Negative amount is rejected
                "DEP_03, Verified, -0.01, false, 1000", // The value just below the boundary of 0 is rejected
                "DEP_04, Verified, 0, false, 1000", // The boundary value 0 itself is rejected
                "DEP_05, Verified, 0.01, true, 1000.01", // The value just above the boundary of 0 is accepted
                "DEP_06, Closed, 500, false, 1000.00", // A closed account can't receive a valid amount
                "DEP_07, Unverified, 500, false, 1000.00", // An Unverified account can't deposit
                "DEP_08, Suspended, 500, false, 1000.0"}) // A Suspended account can't deposit
    void depositTest(String testID, String status, double amount, boolean expectedResult, double expectedBalance) {
        Account account = new Account("AN_01", 1000, status);

        boolean result = account.deposit(amount);

        assertEquals(expectedResult, result, testID + " result");
        assertEquals(expectedBalance, account.getBalance(), 0.001, testID + " balance");

    }

    @ParameterizedTest(name = "testID = {0}, status = {1}, amount = {2}, expectedResult = {3}, expectedBalance = {4}")
    @CsvSource({"WD_01, Verified, 500, true, 500", // Normal Withdraw
                "WD_02, Verified, -100, false, 1000", // A Negative amount is rejected
                "WD_03, Verified, -0.01, false, 1000", // The value just below the boundary of 0 is rejected
                "WD_04, Verified, 0, false, 1000", // The boundary value 0 itself is rejected
                "WD_05, Verified, 0.01, true, 999.99", // The value just above the boundary of 0 is accepted
                "WD_06, Verified, 999.99, true, 0.01", // The amount just below the balance is accepted
                "WD_07, Verified, 1000, true, 0", // The amount equals the balance is accepted
                "WD_08, Verified, 1000.01, false, 1000", // The amount just above the balance is rejected
                "WD_09, Suspended, 500, false, 1000", // A Suspended account can't withdraw
                "WD_10, Closed, 500, false, 1000", // A Closed account can't withdraw
                "WD_11, Unverified, 500, false, 1000"}) // An Unverified account can't withdraw
    void withdrawTest(String testID, String status, double amount, boolean expectedResult, double expectedBalance){
        Account account = new Account("AN_01", 1000, status);

        boolean result = account.withdraw(amount);

        assertEquals(expectedResult, result, testID + " result");
        assertEquals(expectedBalance, account.getBalance(), 0.001, testID + " balance");
    }

    @ParameterizedTest(name = "testID = {0}, senderStatus = {1}, receiverStatus = {2}, amount = {3}, expectedResult = {4}, expectedSenderBalance = {5}, expectedReceiverBalance = {6}")
    @CsvSource({"T_01, Verified, Verified, 500, true, 1500, 2500", // Normal Transfer
            "T_02, Verified, Verified, -0.01, false, 2000, 2000", // A value just below the lower boundary (0) is rejected
            "T_03, Verified, Verified, 0, false, 2000, 2000",     // The lower boundary 0 itself is rejected
            "T_04, Verified, Verified, 0.01, true, 1999.99, 2000.01", // A value just above the lower boundary (0) is accepted
            "T_05, Verified, Verified, 999.99, true, 1000.01, 2999.99", // A value just below the upper boundary (1000) is accepted
            "T_06, Verified, Verified, 1000, true, 1000, 3000", // The upper boundary 1000 itself is accepted
            "T_07, Verified, Verified, 1000.01, false, 2000, 2000", // A value just above the upper boundary (1000) is rejected
            "T_08, Unverified, Verified, 500, false, 2000, 2000", // An Unverified account can't send transfer
            "T_09, Suspended, Verified, 500, false, 2000, 2000", // A Suspended account can't send transfer
            "T_10, Closed, Verified, 500, false, 2000, 2000",  // A Closed account can't send transfer
            "T_11, Verified, Unverified, 500, false, 2000, 2000", // An Unverified account can't receive transfer
            "T_12, Verified, Suspended, 500, false, 2000, 2000", // A Suspended account can't receive transfer
            "T_13, Verified, Closed, 500, false, 2000, 2000", // A Closed account can't receive transfer
    })
    void transferTest(String testID, String senderStatus, String receiverStatus, double amount, boolean expectedResult, double expectedSenderBalance, double expectedReceiverBalance){
        Account sender = new Account("AN_01", 2000, senderStatus);
        Account receiver = new Account("AN_02", 2000, receiverStatus);

        boolean result = sender.transfer(receiver, amount, 1000);

        assertEquals(expectedResult, result, testID + " result");
        assertEquals(expectedSenderBalance, sender.getBalance(), 0.001, testID + " sender balance");
        assertEquals(expectedReceiverBalance, receiver.getBalance(), 0.001, testID + " receiver balance");
    }

    @Test
    void transferOverdraftTest(){ // Testing a case that the amount is bigger than the balance but less than the transferLimit
        Account sender = new Account("AN_01", 500, "Verified");
        Account receiver = new Account("AN_02", 2000, "Verified");

        assertFalse(sender.transfer(receiver, 500.01, 1000));
    }

    @Test
    void transferDailyLimitSumTest(){ // Testing making more than one transfer in a day that's sum is more than the daily transferLimit
        AccountService service = new AccountService();
        service.addAccount(new Account("AN_01", 2000, "Verified"));
        service.addAccount(new Account("AN_02", 2000, "Verified"));

        ClientController controller = new ClientController(service);
        controller.handleTransfer("AN_01", "AN_02", 600);
        String message = controller.handleTransfer("AN_01", "AN_02", 500);

        assertTrue(message.startsWith("Transfer failed"));
    }


    @Test // Testing an unknown account
    void missingAccount() {
        ClientController controller = new ClientController(new AccountService());

        String message = controller.handleTransfer("AN_01", "AN_02", 500);

        assertEquals("Transfer failed: Account not found", message);
    }

    @Test // Testing the exact error message from the guidelines
    void transferErrorMessageTest(){
        AccountService service = new AccountService();
        service.addAccount(new Account("AN_01", 2000, "Verified"));
        service.addAccount(new Account("AN_02", 2000, "Verified"));
        ClientController controller = new ClientController(service);

        String message = controller.handleTransfer("AN_01", "AN_02", 1000.01);

        assertEquals("Transfer failed: Check status, balance, or transfer limit ($1,000.00)", message); // Shows 1000 instead of 1,000
    }
}
