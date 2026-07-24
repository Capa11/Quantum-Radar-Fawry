import java.util.Objects;
import java.util.Optional;

public class SpeedLimitRule implements ViolationRule {
    private final CarType carType;
    private final int maximumSpeed;
    private final int fee;

    public SpeedLimitRule(CarType carType, int maximumSpeed, int fee) {
        if (maximumSpeed < 0) {
            throw new IllegalArgumentException("Maximum speed must not be negative");
        }
        if (fee < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }

        this.carType = Objects.requireNonNull(carType, "Car type must not be null");
        this.maximumSpeed = maximumSpeed;
        this.fee = fee;
    }

    @Override
    public String getName() {
        return formatCarType() + " speed limit";
    }

    @Override
    public Optional<Violation> evaluate(Observation observation) {
        if (observation.getCarType() != carType || observation.getSpeed() <= maximumSpeed) {
            return Optional.empty();
        }

        String description = "Speed of " + observation.getSpeed()
                + " exceeded max allowed " + maximumSpeed;
        return Optional.of(new Violation(getName(), description, fee));
    }

    private String formatCarType() {
        String value = carType.name().toLowerCase();
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }
}
