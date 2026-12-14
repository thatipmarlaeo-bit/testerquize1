import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BMItest {
    private BMI bmi;

    @Before
    public void setUp() {
        bmi = new BMI();
    }

    @Test
    public void normalWeightTest() {
        assertEquals("normal", bmi.calculateBMI(60.0, 170.0));
    }
}
