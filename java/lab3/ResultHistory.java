package lab3;
import java.util.ArrayList;
import java.util.List;

public class ResultHistory {
    private final List<CheckResult> results = new ArrayList<>();

    public void add(CheckResult result) {
        results.add(0, result);
    }

    public void clear() {
        results.clear();
    }

    public List<CheckResult> getResults() {
        return List.copyOf(results);
    }
}