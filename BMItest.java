import org.junit.Test;
import static org.junit.Assert.*;

public class BMItest {
    private final BMI calculator = new BMI();

    @Test
    public void testClassify() {
        assertEquals("UNDERWEIGHT", calculator.classify(18.2));
        assertEquals("NORMAL", calculator.classify(18.6));
        assertEquals("OVERWEIGHT", calculator.classify(23.1));
        assertEquals("OVERWEIGHT", calculator.classify(24.8));
        assertEquals("OBESE", calculator.classify(25.6));
    }

}
