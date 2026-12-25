//import org.example.Account;
package banking;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
