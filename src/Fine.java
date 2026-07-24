import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Fine {
    private final String plateNumber;
    private final LocalDateTime observationDate;
    private final List<Violation> violations;

    public Fine(
            String plateNumber,
            LocalDateTime observationDate,
            List<Violation> violations
    ) {
        if (violations == null || violations.isEmpty()) {
            throw new IllegalArgumentException("A fine must contain a violation");
        }

        this.plateNumber = Objects.requireNonNull(
                plateNumber,
                "Plate number must not be null"
        );
        this.observationDate = Objects.requireNonNull(
                observationDate,
                "Observation date must not be null"
        );
        this.violations = List.copyOf(violations);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getObservationDate() {
        return observationDate;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public int getTotalAmount() {
        return violations.stream()
                .mapToInt(Violation::getFee)
                .sum();
    }

    public String format() {
        StringBuilder result = new StringBuilder();
        result.append("Traffic fine for car ")
                .append(plateNumber)
                .append(System.lineSeparator());
        result.append("Total amount: ")
                .append(getTotalAmount())
                .append(" EGP")
                .append(System.lineSeparator());
        result.append("Violations:")
                .append(System.lineSeparator());

        for (Violation violation : violations) {
            result.append("- ")
                    .append(violation.getDescription())
                    .append(" : ")
                    .append(violation.getFee())
                    .append(" EGP")
                    .append(System.lineSeparator());
        }

        return result.toString().stripTrailing();
    }
}
