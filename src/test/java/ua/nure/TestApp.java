package ua.nure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestApp {
    @Test
    public void test() {
        String test = "test";
        Assertions.assertEquals(test, "test");
    }
    @Test
    public void testSum() {

        Assertions.assertEquals(5, App.sum(2,3));
    }
    @Test
    public void testSumGreater100() {

        Assertions.assertEquals(100, App.sum(200,300));
    }
}
