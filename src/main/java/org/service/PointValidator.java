package org.service;

import org.exception.ValidationException;

public class PointValidator {
    public void validate(double x, double y, double r) {

        /// R: {2...5}
        if (r <= 2 || r >= 5) {
            throw new ValidationException("R must be in the range from 2 to 5.");
        }

        /// X: {-5...5} + integer
        if (x <= -5 || x >= 5) {
            throw new ValidationException("X must be in range -5 to 5 with step 1");
        }
        if (Math.abs(x - Math.round(x)) > 0.000001) {
            throw new ValidationException("X must be integer");
        }

        /// Y: {-3...5}
        if (y <= -3 || y >= 5) {
            throw new ValidationException("Y must be in range -3 to 5");
        }
    }
}

