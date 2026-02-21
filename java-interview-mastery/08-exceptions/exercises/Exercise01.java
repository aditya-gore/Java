/**
 * Exercise 01: Custom Exception and Try-with-Resources
 *
 * TASK:
 * 1. Create a checked exception InvalidTemperatureException with a constructor
 *    that takes a String message and an optional double value (temperature).
 * 2. Create a class Thermometer that implements AutoCloseable. In close(),
 *    print "Thermometer closed."
 * 3. Write a method readTemperature(String scale) that throws
 *    InvalidTemperatureException if scale is not "C" or "F". (You can return
 *    a dummy value like 25.0 for valid scales.)
 * 4. In main(), use try-with-resources with a Thermometer, call
 *    readTemperature("C"), then readTemperature("X") and catch
 *    InvalidTemperatureException, printing the message.
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Custom Exception & Try-with-Resources ===\n");

        // TODO: try (Thermometer t = new Thermometer()) {
        //     double c = t.readTemperature("C");
        //     System.out.println("C: " + c);
        //     double x = t.readTemperature("X");
        // } catch (InvalidTemperatureException e) {
        //     System.out.println("Caught: " + e.getMessage());
        // }
    }
}

// TODO: InvalidTemperatureException (checked) with message and optional double
// TODO: Thermometer implements AutoCloseable, readTemperature(String scale)
