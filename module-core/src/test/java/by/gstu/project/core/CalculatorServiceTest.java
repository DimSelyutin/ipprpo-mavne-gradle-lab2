package by.gstu.project.core;

import org.junit.Assert;
import org.junit.Test;

public class CalculatorServiceTest {
    @Test
    public void sumReturnsCorrectResult() {
        CalculatorService service = new CalculatorService();
        Assert.assertEquals(5, service.sum(2, 3));
    }
}
