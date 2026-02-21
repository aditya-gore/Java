/**
 * Exercise 01 Solution: Strategy pattern for discounts.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern ===\n");

        double price = 100.0;
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        System.out.println("No discount: " + calc.calculate(price));
        calc.setStrategy(new PercentageDiscount(10));
        System.out.println("10% off: " + calc.calculate(price));
        calc.setStrategy(new FixedDiscount(25));
        System.out.println("$25 off: " + calc.calculate(price));
    }
}

interface DiscountStrategy {
    double applyDiscount(double price);
}

class NoDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price;
    }
}

class PercentageDiscount implements DiscountStrategy {
    private final double percentage;

    PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    public double applyDiscount(double price) {
        return price * (1 - percentage / 100);
    }
}

class FixedDiscount implements DiscountStrategy {
    private final double amount;

    FixedDiscount(double amount) {
        this.amount = amount;
    }

    public double applyDiscount(double price) {
        return Math.max(0, price - amount);
    }
}

class PriceCalculator {
    private DiscountStrategy strategy;

    PriceCalculator(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    double calculate(double price) {
        return strategy.applyDiscount(price);
    }
}
