package btvn.ex1;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {

        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "Weight and distance must be positive"
            );
        }

        // ===== Weight Fee =====
        double weightFee;

        if (weightKg <= 1) {
            weightFee = 50000;
        } else {
            weightFee = 50000
                    + (Math.ceil(weightKg - 1) * 10000);
        }

        // ===== Distance Fee =====
        double distanceFee = 0;

        if (distanceKm < 10) {
            distanceFee = 0;

        } else if (distanceKm < 50) {

            // chỉ tính phần vượt quá 10km
            distanceFee = (distanceKm - 10) * 5000;

        } else {

            // 10 -> 50
            distanceFee = 40 * 5000;

            // phần vượt quá 50
            distanceFee += (distanceKm - 50) * 4000;
        }

        return weightFee + distanceFee;
    }
}