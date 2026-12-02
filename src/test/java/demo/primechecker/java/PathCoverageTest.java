
package demo.primechecker.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PathCoverageTest {

    PrimeChecker checker = new PrimeChecker();

    // PATH 1: n < 2
    @Test
    public void testPathNumberLessThanTwo() {
        assertFalse(checker.isPrime(1));
    }

    // PATH 2: Vong lap khong duoc thuc hien
    @Test
    public void testPathLoopNotExecuted() {
        assertTrue(checker.isPrime(2));
    }

    // PATH 3: Vong lap chay, khong tim thay uoc
    @Test
    public void testPathLoopNoDivisor() {
        assertTrue(checker.isPrime(13));
    }

    // PATH 4: Tim thay uoc ngay lan lap dau tien
    @Test
    public void testPathDivisorFirstIteration() {
        assertFalse(checker.isPrime(4));
    }

    // PATH 5: Tim thay uoc sau nhieu lan lap
    @Test
    public void testPathDivisorAfterMultipleIterations() {
        assertFalse(checker.isPrime(25));
    }

    // PATH 6: Kiem tra nhieu lan lap khong tim thay uoc
    @Test
    public void testPathMultipleIterationsNoDivisor() {
        assertTrue(checker.isPrime(17));
    }
}
