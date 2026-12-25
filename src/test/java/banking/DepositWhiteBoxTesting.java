import org.example.Account;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DepositWhiteBoxTesting {

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 500, true"})
    void statementCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.deposit(amount);
        assertEquals(expected, result);
    }

    /// 00
    /// 01
    /// 10
    /// 11
    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Verified, 500, true", "Verified, -50, false", "Closed, 500, false", "Closed, 0, false"})
    void multipleConditionCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.deposit(amount);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 500, true"})
    void branchCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.deposit(amount);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "status = {0}, amount = {1}, expected = {2}")
    @CsvSource({"Closed, 500, false", "Verified, 500, true"})
    void pathCoverage(String status, double amount, boolean expected){
        Account account = new Account("AN_01", 1000, status);
        boolean result = account.deposit(amount);
        assertEquals(expected, result);
    }
}
