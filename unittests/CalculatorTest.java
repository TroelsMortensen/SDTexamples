import nestedclasses.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest
{
    @Test
    void shouldAddTwoNumbers()
    {
        int result = Calculator.add(2,2);
        assertEquals(4, result, "This probably fails");
    }
}
