import org.example.Account;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WithdrawWhiteBoxTesting {

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 1500, false", "Verified, 500, true"})
    void statementCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.withdraw(amount);
        assertEquals(expected, result);
    }

    /// 000
    /// 001
    /// 010
    /// 011
    /// 100
    /// 101
    /// 110 X -> Can't be closed and suspended at the same time
    /// 111 X -> Can't be closed and suspended at the same time
    ///
    /// 0
    /// 1
    /// "Verified, 500, true" satisfies 000 and 0 for the first and second condition
    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Verified, 500, true", "Verified, -50, false", "Suspended, 500, false",
                "Suspended, 0, false", "Closed, 500, false", "Closed, 0, false",
                "Verified, 1200, false"})
    void multipleConditionCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.withdraw(amount);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 1500, false", "Verified, 500, true"})
    void branchCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.withdraw(amount);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 1500, false", "Verified, 500, true"})
    void pathCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.withdraw(amount);
        assertEquals(expected, result);
    }
}
