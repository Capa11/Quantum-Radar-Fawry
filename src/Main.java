import java.time.LocalDateTime;
import java.util.List;

public class Main {
    private static final int SEATBELT_FINE = 100;
    private static final int SPEEDING_FINE = 300;

    public static void main(String[] args) {
        Radar radar = new Radar(List.of(
                new SeatbeltRule(SEATBELT_FINE),
                new SpeedLimitRule(CarType.PRIVATE, 80, SPEEDING_FINE),
                new SpeedLimitRule(CarType.TRUCK, 60, SPEEDING_FINE)
        ));

        radar.handle(new Observation(
                "ABC1234",
                LocalDateTime.of(2026, 7, 24, 10, 30),
                CarType.PRIVATE,
                94,
                SeatbeltStatus.NOT_FASTENED
        )).ifPresent(fine -> System.out.println(fine.format()));

        radar.handle(new Observation(
                "BUS2026",
                LocalDateTime.of(2026, 7, 24, 10, 35),
                CarType.BUS,
                55,
                SeatbeltStatus.FASTENED
        ));

        radar.handle(new Observation(
                "TRK9000",
                LocalDateTime.of(2026, 7, 24, 10, 40),
                CarType.TRUCK,
                75,
                SeatbeltStatus.FASTENED
        ));

        System.out.println();
        System.out.println("All fines:");
        for (FineSummary fine : radar.getAllFines()) {
            System.out.println(
                    fine.getPlateNumber() + " - "
                            + fine.getTotalAmount() + " EGP"
            );
        }

        System.out.println();
        System.out.println("Violated rules:");
        radar.getViolatedRuleCounts().forEach(
                (rule, count) -> System.out.println(rule + " - " + count)
        );
    }
}
