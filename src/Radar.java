import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class Radar {
    private final List<ViolationRule> rules;
    private final List<Fine> fines = new ArrayList<>();

    public Radar(List<ViolationRule> rules) {
        Objects.requireNonNull(rules, "Rules must not be null");
        this.rules = List.copyOf(rules);
    }

    public Optional<Fine> handle(Observation observation) {
        Objects.requireNonNull(observation, "Observation must not be null");

        List<Violation> violations = rules.stream()
                .map(rule -> rule.evaluate(observation))
                .flatMap(Optional::stream)
                .toList();

        if (violations.isEmpty()) {
            return Optional.empty();
        }

        Fine fine = new Fine(
                observation.getPlateNumber(),
                observation.getDate(),
                violations
        );
        fines.add(fine);
        return Optional.of(fine);
    }

    public List<FineSummary> getAllFines() {
        return fines.stream()
                .map(fine -> new FineSummary(
                        fine.getPlateNumber(),
                        fine.getTotalAmount()
                ))
                .toList();
    }

    public Map<String, Long> getViolatedRuleCounts() {
        Map<String, Long> counts = new LinkedHashMap<>();

        for (Fine fine : fines) {
            for (Violation violation : fine.getViolations()) {
                counts.merge(violation.getRuleName(), 1L, Long::sum);
            }
        }

        return Collections.unmodifiableMap(counts);
    }
}
