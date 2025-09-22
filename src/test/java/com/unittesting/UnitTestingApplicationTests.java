package com.unittesting;

import com.unittesting.service.CalculationService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UnitTestingApplicationTests {

    @Autowired
    private CalculationService calculationService;

    @Test
    public void divisionTest() {
        Assertions.assertEquals(5, calculationService.divide(10,2));
    }

    @Test
    public void divisionExceptionTest() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {calculationService.divide(11,0);});
    }
}
