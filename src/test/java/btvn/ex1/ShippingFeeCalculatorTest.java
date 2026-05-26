package btvn.ex1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    // ==================================================
    // 1. Weight <= 1kg, distance < 10km
    // ==================================================
    @Test
    void shouldCalculateFee_WhenWeightLessThan1Kg_AndDistanceLessThan10Km() {

        double result = calculator.calculateFee(1, 5);

        assertThat(result).isEqualTo(50000);
    }

    // ==================================================
    // 2. Weight > 1kg integer, distance 10 -> 50
    // ==================================================
    @Test
    void shouldCalculateFee_WhenWeightGreaterThan1Kg_AndDistanceBetween10And50() {

        double result = calculator.calculateFee(3, 20);

        // weight:
        // 50000 + 2*10000 = 70000
        //
        // distance:
        // (20 - 10) * 5000 = 50000
        //
        // total = 120000

        assertThat(result).isEqualTo(120000);
    }

    // ==================================================
    // 3. Decimal weight + distance > 50
    // ==================================================
    @Test
    void shouldCalculateFee_WhenWeightIsDecimal_AndDistanceGreaterThan50() {

        double result = calculator.calculateFee(2.3, 60);

        // weight:
        // ceil(1.3) = 2
        // 50000 + 2*10000 = 70000
        //
        // distance:
        // 40*5000 = 200000
        // 10*4000 = 40000
        //
        // total = 310000

        assertThat(result).isEqualTo(310000);
    }

    // ==================================================
    // 4. Distance exactly 10km
    // ==================================================
    @Test
    void shouldCalculateCorrectly_WhenDistanceExactly10Km() {

        double result = calculator.calculateFee(1, 10);

        // distance fee = 0

        assertThat(result).isEqualTo(50000);
    }

    // ==================================================
    // 5. Distance exactly 50km
    // ==================================================
    @Test
    void shouldCalculateCorrectly_WhenDistanceExactly50Km() {

        double result = calculator.calculateFee(1, 50);

        // 40 * 5000 = 200000
        // total = 250000

        assertThat(result).isEqualTo(250000);
    }

    // ==================================================
    // 6. Invalid weight
    // ==================================================
    @Test
    void shouldThrowException_WhenWeightInvalid() {

        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    // ==================================================
    // 7. Invalid distance
    // ==================================================
    @Test
    void shouldThrowException_WhenDistanceInvalid() {

        assertThatThrownBy(() ->
                calculator.calculateFee(1, -5)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}