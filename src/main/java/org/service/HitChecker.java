package org.service;

import org.entity.ResultEntity;

public class HitChecker {

    private static final double EPS = 1e-9;

    public boolean check(double x, double y, double r) {

        return isInTringle(x, y, r) || isInCircle(x, y, r) || isInRectangle(x, y, r);

    }
    /// 1st quadrant
    private boolean isInTringle(double x, double y, double r) {
        return x >= -EPS && y >= -EPS && y <= (-2 * x + r) + EPS;
    }

    /// 2nd quadrant
    private boolean isInCircle(double x, double y, double r) {
        return x <= EPS && y >= -EPS && x * x + y * y <= (r / 2) * (r / 2) + EPS;
    }

    /// 4th quadrant
    private boolean isInRectangle(double x, double y, double r) {
        return x >= -EPS && x <= r / 2 + EPS && y <= EPS && y >= -r - EPS;
    }

}
