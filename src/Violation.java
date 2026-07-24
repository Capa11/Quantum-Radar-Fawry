import java.util.Objects;

public class Violation {
    private final String ruleName;
    private final String description;
    private final int fee;

    public Violation(String ruleName, String description, int fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }

        this.ruleName = Objects.requireNonNull(ruleName, "Rule name must not be null");
        this.description = Objects.requireNonNull(
                description,
                "Description must not be null"
        );
        this.fee = fee;
    }

    public String getRuleName() {
        return ruleName;
    }

    public String getDescription() {
        return description;
    }

    public int getFee() {
        return fee;
    }
}
