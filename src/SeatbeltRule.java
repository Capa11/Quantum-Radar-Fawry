import java.util.Optional;

public class SeatbeltRule implements ViolationRule {
    private final int fee;

    public SeatbeltRule(int fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }
        this.fee = fee;
    }

    @Override
    public String getName() {
        return "Seatbelt rule";
    }

    @Override
    public Optional<Violation> evaluate(Observation observation) {
        if (observation.getSeatbeltStatus() == SeatbeltStatus.FASTENED) {
            return Optional.empty();
        }

        return Optional.of(new Violation(
                getName(),
                "Seatbelt not fastened",
                fee
        ));
    }
}
