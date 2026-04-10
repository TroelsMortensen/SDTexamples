package nestedclasses;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class TestCalculator
{
    @Nested class Add
    {
        @Test
        public void shouldFailWhenAIsTooSmall()
        {
        }

        @Test
        public void shouldPassWhenAIsLargerThanZero()
        {

        }
    }

    @Nested class Divide
    {
        @Test
        public void shouldFailWhenBIsSmallerThanZero()
        {

        }
    }
}
