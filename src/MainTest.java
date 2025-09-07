import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void multiplyWithLoop() {
        assertEquals(10, Main.multiplyWithLoop(5, 2));
    }

    @org.junit.jupiter.api.Test
    void russianPeasant() {
        assertEquals(6, Main.russianPeasant(2, 3));
    }

    @org.junit.jupiter.api.Test
    void recursiveAddition() {
        assertEquals(30, Main.recursiveAddition(15, 2));
    }

    @org.junit.jupiter.api.Test
    void binaryDecomposition() {
        assertEquals(40, Main.binaryDecomposition(4, 10));
    }

    @org.junit.jupiter.api.Test
    void logMethod() {
        assertEquals(40, Main.logMethod(5, 8));
    }

    @org.junit.jupiter.api.Test
    void recursiveHalving() {
        assertEquals(21, Main.recursiveHalving(3, 7));
    }

    @org.junit.jupiter.api.Test
    void streamMethod() {
        assertEquals(18, Main.streamMethod(2, 9));
    }

    @org.junit.jupiter.api.Test
    void squareSumMethod() {
        assertEquals(10, Main.squareSumMethod(2, 5));
    }

    @org.junit.jupiter.api.Test
    void bitMaskMethod() {
        assertEquals(42, Main.bitMaskMethod(14, 3));
    }
}