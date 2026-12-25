import org.example.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class StateDiagramTesting {

    Account account;

    @BeforeEach
    void setup(){
        System.out.println("Setup");
        account = new Account("AN_01", 0, "Unverified");
    }

    @Test  /// TR1 -> TR3 -> TR5 -> TR4
    void stateCoverage(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("Verify");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("Violation");
        assertEquals("Suspended", account.getStatus());

        account.updateStatus("Appeal");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }

    @Test /// TR1 -> TR3 -> TR5 -> TR4
    void eventCoverage1(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("Verify");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("Violation");
        assertEquals("Suspended", account.getStatus());

        account.updateStatus("Appeal");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }

    @Test /// TR2
    void eventCoverage2(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }

    @Test /// TR1 -> TR3 -> TR5 -> TR4
    void transitionCoverage1(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("Verify");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("Violation");
        assertEquals("Suspended", account.getStatus());

        account.updateStatus("Appeal");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }

    @Test /// TR1 -> TR3 -> TR6
    void transitionCoverage2(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("Verify");
        assertEquals("Verified", account.getStatus());

        account.updateStatus("Violation");
        assertEquals("Suspended", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }

    @Test /// TR2
    void transitionCoverage3(){
        assertEquals("Unverified", account.getStatus());

        account.updateStatus("AdminAction");
        assertEquals("Closed", account.getStatus());
    }
}
