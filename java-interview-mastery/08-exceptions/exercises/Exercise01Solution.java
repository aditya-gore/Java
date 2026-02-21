/**
 * Exercise 01 Solution: Custom exception and try-with-resources.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Custom Exception & Try-with-Resources ===\n");

        try (Thermometer t = new Thermometer()) {
            double c = t.readTemperature("C");
            System.out.println("C: " + c);
            double x = t.readTemperature("X");
        } catch (InvalidTemperatureException e) {
            System.out.println("Caught: " + e.getMessage());
            if (e.getValue() != null) {
                System.out.println("Value: " + e.getValue());
            }
        }
    }
}

class InvalidTemperatureException extends Exception {
    private final Double value;

    public InvalidTemperatureException(String message) {
        super(message);
        this.value = null;
    }

    public InvalidTemperatureException(String message, double value) {
        super(message);
        this.value = value;
    }

    public Double getValue() {
        return value;
    }
}

class Thermometer implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("Thermometer closed.");
    }

    public double readTemperature(String scale) throws InvalidTemperatureException {
        if ("C".equals(scale) || "F".equals(scale)) {
            return 25.0;
        }
        throw new InvalidTemperatureException("Invalid scale: " + scale);
    }
}
