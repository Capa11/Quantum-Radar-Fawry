import java.time.LocalDateTime;
import java.util.Objects;

public class Observation {
    private final String plateNumber;
    private final LocalDateTime date;
    private final CarType carType;
    private final int speed;
    private final SeatbeltStatus seatbeltStatus;

    public Observation(
            String plateNumber,
            LocalDateTime date,
            CarType carType,
            int speed,
            SeatbeltStatus seatbeltStatus
    ) {
        if (plateNumber == null || plateNumber.isBlank()) {
            throw new IllegalArgumentException("Plate number must not be blank");
        }
        if (speed < 0) {
            throw new IllegalArgumentException("Speed must not be negative");
        }

        this.plateNumber = plateNumber;
        this.date = Objects.requireNonNull(date, "Date must not be null");
        this.carType = Objects.requireNonNull(carType, "Car type must not be null");
        this.speed = speed;
        this.seatbeltStatus = Objects.requireNonNull(
                seatbeltStatus,
                "Seatbelt status must not be null"
        );
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSpeed() {
        return speed;
    }

    public SeatbeltStatus getSeatbeltStatus() {
        return seatbeltStatus;
    }
}
