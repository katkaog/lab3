package lab3;

import java.math.BigDecimal;

public final class PointChecker {
    private static final BigDecimal TWO = BigDecimal.valueOf(2);

    private PointChecker() {
    }

    public static boolean isHit(BigDecimal x, BigDecimal y, int radius) {
        BigDecimal r = BigDecimal.valueOf(radius);

        if (x.signum() >= 0 && y.signum() <= 0) {
            boolean insideX = x.compareTo(r) <= 0;
            boolean insideY = y.compareTo(r.negate()) >= 0;
            return insideX && insideY;
        }

        if (x.signum() <= 0 && y.signum() >= 0) {
            BigDecimal maxY = r.add(x.multiply(TWO));
            return y.compareTo(maxY) <= 0;
        }

        if (x.signum() < 0 && y.signum() < 0) {
            BigDecimal halfR = r.divide(TWO);
            BigDecimal distanceSquared = x.multiply(x).add(y.multiply(y));
            BigDecimal radiusSquared = halfR.multiply(halfR);
            return distanceSquared.compareTo(radiusSquared) <= 0;
        }

        return false;
    }
}
