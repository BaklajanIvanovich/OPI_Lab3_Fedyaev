package org.service;

import org.exception.ValidationException;
import org.junit.Test;
import static org.junit.Assert.*;

public class PointValidatorTest {

    private final PointValidator validator = new PointValidator();

    @Test(expected = ValidationException.class)
    public void testRTooSmall() {
        validator.validate(0.0, 0.0, 2.0); // R = 2 (граница, не входит, должно быть > 2)
    }

    @Test(expected = ValidationException.class)
    public void testRTooLarge() {
        validator.validate(0.0, 0.0, 5.0); // R = 5 (граница, не входит, должно быть < 5)
    }

    @Test
    public void testValidBoundaryR() {
        // R = 2.0001 — чуть больше 2, должно пройти
        validator.validate(0.0, 0.0, 2.0001);
    }

    @Test
    public void testValidData() {
        // Нормальные данные
        validator.validate(1.0, 2.0, 3.0);
    }

    @Test(expected = ValidationException.class)
    public void testXNotInteger() {
        validator.validate(1.5, 0.0, 3.0); // X не целое
    }

    @Test
    public void testXIntegerBoundary() {
        // X = -5 и X = 5 — границы, входят
        // X = -4 и X = 4 — должны проходить
        validator.validate(-4.0, 0.0, 3.0);
        validator.validate(4.0, 0.0, 3.0);
    }

    @Test(expected = ValidationException.class)
    public void testXBoundaryOut() {
        validator.validate(-5.0, 0.0, 3.0); // X = -5 (строгое неравенство, не входит)
    }

    @Test(expected = ValidationException.class)
    public void testYOutOfRangeLow() {
        validator.validate(0.0, -3.0, 3.0); // Y = -3 (строгое неравенство, не входит)
    }

    @Test(expected = ValidationException.class)
    public void testYOutOfRangeHigh() {
        validator.validate(0.0, 5.0, 3.0); // Y = 5 (строгое неравенство, не входит)
    }
}