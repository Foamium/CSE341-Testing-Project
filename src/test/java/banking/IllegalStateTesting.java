import org.example.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class IllegalStateTesting {

    @Test
    void closedStateActionsTest() {
        Account closedAccount = new Account("AN-01", 1000, "Closed");
        Account otherAccount = new Account("AN-02", 1000, "Verified");

        // Testing deposit, withdraw and transfer for a closed account
        assertAll(
                () -> assertFalse(closedAccount.deposit(100), "deposit"),
                () -> assertFalse(closedAccount.withdraw(100), "withdraw"),
                () -> assertFalse(closedAccount.transfer(otherAccount, 100, 1000), "transfer")
        );
    }

    @Test
    void unverifiedStateActionsTest() {
        Account unverifiedAccount = new Account("AN-01", 1000, "Unverified");
        Account otherAccount = new Account("AN-02", 1000, "Verified");

        // Testing deposit, withdraw and transfer for a closed account
        assertAll(
                () -> assertFalse(unverifiedAccount.deposit(100), "deposit"),
                () -> assertFalse(unverifiedAccount.withdraw(100), "withdraw"),
                () -> assertFalse(unverifiedAccount.transfer(otherAccount, 100, 1000), "transfer")
        );
    }

    @Test /// Testing invalid transitions in the state diagram
    void suspendedStateActionsTest() {
        Account suspendedAccount = new Account("AN-01", 1000, "Suspended");
        Account otherAccount = new Account("AN-02", 1000, "Verified");

        // Testing deposit, withdraw and transfer for a closed account
        assertAll(
                () -> assertFalse(suspendedAccount.deposit(100), "deposit"),
                () -> assertFalse(suspendedAccount.withdraw(100), "withdraw"),
                () -> assertFalse(suspendedAccount.transfer(otherAccount, 100, 1000), "transfer")
        );
    }

    @ParameterizedTest(name = "status = {0}, event = {1}")
    @CsvSource({"Unverified, Violation", "Unverified, Appeal",
                "Verified, Verify", "Verified, Appeal",
                "Suspended, Violation", "Suspended, Verify",
                "Closed, Verify",        "Closed, Violation",
                "Closed, Appeal",        "Closed, AdminAction"})
    void invalidStateTransitionsTest(String status, String event){
        Account account = new Account("AN_01", 1000, status);

        account.updateStatus(event);
        assertEquals(status, account.getStatus());
    }

    @Test /// Testing that closed account can't force be reopened
    void closedAccountCannotBeReopenedTest(){
        Account closed = new Account("AN_01", 1000, "Closed");

        closed.setStatus("Verified");
        assertEquals("Closed", closed.getStatus());
    }

}