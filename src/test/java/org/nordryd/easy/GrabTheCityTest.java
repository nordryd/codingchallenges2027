package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class GrabTheCityTest
{
    @ParameterizedTest
    @CsvSource({
            "[Last Day!] Beer Festival [Munich], Munich",
            "Cheese Factory Tour [Portland], Portland",
            "[50% Off!][Group Tours Included] 5-Day Trip to Onsen [Kyoto], Kyoto"
    })
    public void testGrabCity(String expected, String testString) {
        assertEquals(expected, GrabTheCity.grabCity(testString));
    }
}
