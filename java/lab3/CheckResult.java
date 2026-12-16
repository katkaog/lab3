package lab3;
import java.math.BigDecimal;

public final class CheckResult {
    private final String x;
    private final String y;
    private final int r;
    private final boolean hit;
    private final long timestamp;
    private final String durationMs;

    public long getTimestamp() { return timestamp; }
    public String getDurationMs() { return durationMs; }

    public CheckResult(BigDecimal x, BigDecimal y, int r, long started) {
        this.x = x.stripTrailingZeros().toPlainString();
        this.y = y.stripTrailingZeros().toPlainString();
        this.r = r;
        this.hit = PointChecker.isHit(x, y, r);
        long elapsed = System.nanoTime() - started;
        this.timestamp = System.currentTimeMillis();
        this.durationMs = String.format("%.6f", elapsed / 1_000_000.0);
    }

    public String getX() {
        return x;
    }

    public String getY() {
        return y;
    }

    public int getR() {
        return r;
    }

    public boolean isHit() {
        return hit;
    }
}
