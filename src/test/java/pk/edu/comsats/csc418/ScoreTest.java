package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** score(x) = x * 2 + 3 for registration number 081. */
class ScoreTest {

    private final Calculator calc = new Calculator();

    @Test
    void scoreOfFiveIs13() {
        assertEquals(13, calc.score(5));
    }

    @Test
    void scoreOfZeroIsTheConstant() {
        assertEquals(3, calc.score(0));
    }

    @Test
    void scoreOfNegativeNumber() {
        assertEquals(-1, calc.score(-2));
    }

    @Test
    void scoreOfLargestIntDoesNotOverflow() {
        assertEquals(4294967297L, calc.score(Integer.MAX_VALUE));
    }
}