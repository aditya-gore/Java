/**
 * Demonstrates switch statements and switch expressions in Java.
 */
public class SwitchDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Switch Statement Demo ===\n");
        
        // 1. Basic Switch
        System.out.println("--- Basic Switch (int) ---");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }
        
        // 2. Switch with String
        System.out.println("\n--- Switch with String ---");
        String fruit = "APPLE";
        switch (fruit.toLowerCase()) {
            case "apple":
                System.out.println("It's an apple!");
                break;
            case "banana":
                System.out.println("It's a banana!");
                break;
            case "orange":
                System.out.println("It's an orange!");
                break;
            default:
                System.out.println("Unknown fruit");
        }
        
        // 3. Fall-through Behavior
        System.out.println("\n--- Fall-through (no break) ---");
        int month = 2;
        switch (month) {
            case 1:
            case 2:
            case 3:
                System.out.println("Q1");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("Q2");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("Q3");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("Q4");
                break;
            default:
                System.out.println("Invalid month");
        }
        
        // 4. Fall-through Bug Example
        System.out.println("\n--- Fall-through Bug Demo ---");
        int value = 1;
        System.out.println("Missing break statements:");
        switch (value) {
            case 1:
                System.out.println("  Case 1");
                // Missing break - falls through!
            case 2:
                System.out.println("  Case 2");
                // Missing break - falls through!
            case 3:
                System.out.println("  Case 3");
                break;
            default:
                System.out.println("  Default");
        }
        System.out.println("(All three printed because of fall-through!)");
        
        // 5. Switch with Enum
        System.out.println("\n--- Switch with Enum ---");
        Day today = Day.WEDNESDAY;
        switch (today) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
            case FRIDAY:
                System.out.println("Weekday");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Weekend!");
                break;
        }
        
        // 6. Switch Expression (Java 14+)
        System.out.println("\n--- Switch Expression (Java 14+) ---");
        int dayNum = 5;
        String dayType = switch (dayNum) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid";
        };
        System.out.println("Day " + dayNum + " is a " + dayType);
        
        // 7. Switch Expression with yield
        System.out.println("\n--- Switch Expression with yield ---");
        char grade = 'B';
        String result = switch (grade) {
            case 'A' -> {
                System.out.println("  Excellent!");
                yield "Pass with distinction";
            }
            case 'B', 'C' -> {
                System.out.println("  Good job!");
                yield "Pass";
            }
            case 'D' -> {
                System.out.println("  You can do better.");
                yield "Pass";
            }
            default -> {
                System.out.println("  Try harder next time.");
                yield "Fail";
            }
        };
        System.out.println("Result: " + result);
        
        // 8. Return in Switch
        System.out.println("\n--- Using Switch in Methods ---");
        System.out.println("getDayName(1) = " + getDayName(1));
        System.out.println("getDayName(7) = " + getDayName(7));
        System.out.println("getDaysInMonth(2, false) = " + getDaysInMonth(2, false));
        System.out.println("getDaysInMonth(2, true) = " + getDaysInMonth(2, true));
    }
    
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
    
    public static String getDayName(int day) {
        return switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";
        };
    }
    
    public static int getDaysInMonth(int month, boolean isLeapYear) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeapYear ? 29 : 28;
            default -> -1;
        };
    }
}
