package banking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class TDDTests {
    @ParameterizedTest
    @CsvSource({
            "0, 0.0, Closed, false",       // TC# 1
            "0, 0.0, Suspended, false",    // TC# 2
            "599, 500.1, Verified, false"  // TC# 6
    })
    void creditScoreCheckTests(int creditScore, double amount, String accountStatus, boolean expected){
        assertEquals(expected, TransactionProcessor.checkCreditScore(creditScore, amount, accountStatus));
    }

    @ParameterizedTest
    @CsvSource({
            "299, 250.0, Verified, Invalid credit score. Score must be between 300 and 850.",    // TC# 3
            "851, 250.0, Verified, Invalid credit score. Score must be between 300 and 850.",    // TC# 4
            "575, 0, Verified, Invalid amount. Amount must be positive."                         // TC# 5
    })
    void creditScoreExceptionTests(int creditScore, double amount, String accountStatus, String message){ // TC# 3
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> TransactionProcessor.checkCreditScore(creditScore, amount, accountStatus));
        assertEquals(message, exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
            "300, 250.0, Verified, true",  // TC# 7
            "575, 250.0, Verified, true",  // TC# 8
            "850, 250.0, Verified, true",  // TC# 9
            "575, 500.0, Verified, true",  // TC# 10
            "600, 500.1, Verified, true"   // TC# 11
    })
    void creditScoreCheckTestsTrue(int creditScore, double amount, String accountStatus, boolean expected){
        assertEquals(expected, TransactionProcessor.checkCreditScore(creditScore, amount, accountStatus));
    }
}
