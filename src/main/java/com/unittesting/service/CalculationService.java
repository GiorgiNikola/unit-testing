package com.unittesting.service;

import org.springframework.stereotype.Service;

@Service
public class CalculationService {

    public double divide(double a, double b) {
        if (b == 0) throw new IllegalArgumentException();
        return a / b;
    }
}
