/**
 * Exercise 01: OOP Concepts Practice
 * 
 * TASK: Design a simple Library Management System demonstrating OOP concepts.
 * 
 * Requirements:
 * 1. Create an abstract class LibraryItem with:
 *    - Fields: id, title, isAvailable
 *    - Abstract method: getItemType()
 *    - Concrete method: checkout(), returnItem()
 * 
 * 2. Create Book class extending LibraryItem:
 *    - Additional fields: author, isbn, pages
 *    - Implement getItemType()
 * 
 * 3. Create Magazine class extending LibraryItem:
 *    - Additional fields: issueNumber, publisher
 *    - Implement getItemType()
 * 
 * 4. Create DVD class extending LibraryItem:
 *    - Additional fields: director, durationMinutes
 *    - Implement getItemType()
 * 
 * 5. Demonstrate polymorphism by creating an array of LibraryItem
 *    and processing them uniformly.
 */
public class Exercise01 {
    
    public static void main(String[] args) {
        System.out.println("=== Library Management System ===\n");
        
        // TODO: Create instances of Book, Magazine, DVD
        
        // TODO: Create an array of LibraryItem (polymorphism)
        
        // TODO: Process items polymorphically
        // for (LibraryItem item : items) {
        //     System.out.println(item.getItemType() + ": " + item.getTitle());
        //     item.checkout();
        // }
    }
}

// TODO: Implement abstract class LibraryItem

// TODO: Implement Book class

// TODO: Implement Magazine class  

// TODO: Implement DVD class
