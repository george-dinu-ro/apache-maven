package tech.work.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testApp() {
        assertTrue(true);
    }

    @Test
    void testSum() {
        int sum = 10 + 20;
        assertEquals(30, sum);
    }

}
