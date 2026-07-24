import java.util.Optional;

public interface ViolationRule {
    String getName();

    Optional<Violation> evaluate(Observation observation);
}
