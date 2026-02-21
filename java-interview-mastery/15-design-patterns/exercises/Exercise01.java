/**
 * Exercise 01: Strategy Pattern
 *
 * TASK: Implement a simple Strategy pattern:
 * 1. Interface DiscountStrategy with method double applyDiscount(double price)
 * 2. Class NoDiscount implementing DiscountStrategy (return price unchanged)
 * 3. Class PercentageDiscount implementing DiscountStrategy (takes percentage
 *    in constructor, e.g. 10 for 10%, return price * (1 - percentage/100))
 * 4. Class FixedDiscount implementing DiscountStrategy (takes fixed amount to
 *    subtract, e.g. 5.0, return max(0, price - amount))
 * 5. Class PriceCalculator that holds a DiscountStrategy and has
 *    double calculate(double price) that delegates to the strategy
 *
 * In main(), demonstrate all three strategies with the same price.
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern ===\n");

        double price = 100.0;
        // TODO: PriceCalculator calc = new PriceCalculator(new NoDiscount());
        // System.out.println("No discount: " + calc.calculate(price));
        // calc.setStrategy(new PercentageDiscount(10));
        // System.out.println("10% off: " + calc.calculate(price));
        // calc.setStrategy(new FixedDiscount(25));
        // System.out.println("$25 off: " + calc.calculate(price));
    }
}

// TODO: DiscountStrategy, NoDiscount, PercentageDiscount, FixedDiscount, PriceCalculator
