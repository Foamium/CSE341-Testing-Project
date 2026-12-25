import org.example.TransactionProcessor;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MetricWhiteBoxTesting {


    @ParameterizedTest(name = "amount = {0}, status = {1}, creditScore = {2}, expected = {3}")
    @CsvSource({"100, Closed, 700, false", "0, Verified, 700, false", "150, Suspended, 700, false",
                "550, Verified, 500, false", "100, Verified, 700, true"})
    void statementCoverage(double amount, String status, int creditScore, boolean expected){
        boolean result = TransactionProcessor.validateTransactionMetrics(amount, 1000, status, creditScore);
        assertEquals(expected, result);
    }

    /// C1 (Closed): 0, 1
    /// C2 (amount <= 0): 0, 1
    /// C3 (Suspended, amount > 100): 00, 01, 10, 11
    /// C4 (score < 600, amount > 500): 00, 01, 10, 11
    @ParameterizedTest(name = "amount = {0}, status = {1}, creditScore = {2}, expected = {3}")
    @CsvSource({"100, Closed, 700, false",     // C1=1
                "-50, Verified, 700, false",     // C1=0, C2=1
                "150, Suspended, 700, false",  // C2=0, C3=11
                "50, Verified, 700, true",     // C3=00, C4=00
                "550, Verified, 700, true",    // C3=01, C4=01
                "50, Suspended, 500, true",    // C3=10, C4=10
                "550, Verified, 500, false"})  // C3=01, C4=11
    void multipleConditionCoverage(double amount, String status, int creditScore, boolean expected){
        boolean result = TransactionProcessor.validateTransactionMetrics(amount, 1000, status, creditScore);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "amount = {0}, status = {1}, creditScore = {2}, expected = {3}")
    @CsvSource({"100, Closed, 700, false", "0, Verified, 700, false", "150, Suspended, 700, false",
                "550, Verified, 500, false", "100, Verified, 700, true"})
    void branchCoverage(double amount, String status, int creditScore, boolean expected){
        boolean result = TransactionProcessor.validateTransactionMetrics(amount, 1000, status, creditScore);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "amount = {0}, status = {1}, creditScore = {2}, expected = {3}")
    @CsvSource({"100, Closed, 700, false", "0, Verified, 700, false", "150, Suspended, 700, false",
                "550, Verified, 500, false", "100, Verified, 700, true"})
    void pathCoverage(double amount, String status, int creditScore, boolean expected){
        boolean result = TransactionProcessor.validateTransactionMetrics(amount, 1000, status, creditScore);
        assertEquals(expected, result);
    }
}
