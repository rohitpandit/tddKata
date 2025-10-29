package tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void emptyStringAdd(){
        assertEquals(0, calculator.add(""));
    }

    @Test
    void singleNumberAdd(){
        assertEquals(1, calculator.add("1"));
    }

    @Test
    void twoNumbersAdd(){
        assertEquals(3, calculator.add("1,2"));
    }

    @Test
    void addAnyAmountOfNumbers(){
        assertEquals(10, calculator.add("1,2,3,4"));
    }

    @Test
    void newLineInString(){
        assertEquals(6, calculator.add("1\n2,3"));
    }

    @Test
    void differentDelimiter(){
        assertEquals(3,calculator.add("//;\n1;2"));
    }
}
