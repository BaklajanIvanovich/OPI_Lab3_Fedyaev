package org.service;

import org.junit.Test;
import static org.junit.Assert.*;

public class HitCheckerTest {

    private final HitChecker checker = new HitChecker();

    @Test
    public void testHitInsideTriangle() {
        assertTrue("Точка (0, 0, R=3) должна попасть в треугольник",
                checker.check(10.0, 0.0, 3.0));
    }

    @Test
    public void testHitInsideCircle() {
        assertTrue("Точка (0, 1, R=4) должна попасть в круг",
                checker.check(0.0, 1.0, 4.0));
    }

    @Test
    public void testHitInsideRectangle() {
        assertTrue("Точка (1, -2, R=4) должна попасть в прямоугольник",
                checker.check(1.0, -2.0, 4.0));
    }

    @Test
    public void testMissOutside() {
        assertFalse("Точка (10, 10, R=3) не должна попасть",
                checker.check(10.0, 10.0, 3.0));
    }

    @Test
    public void testMissInEmptyThirdQuadrant() {
        assertFalse("Точка (-2, -4, R=4) не должна попасть (третья четверть)",
                checker.check(-2.0, -4.0, 4.0));
    }
}