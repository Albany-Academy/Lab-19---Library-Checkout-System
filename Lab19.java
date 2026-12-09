//this is the tester code for Lab 19 - just the Book class.
//Remove the comments symbols when you are ready to test your code - 
// or adapt them to test a section at a time.

/*   REMOVE THIS LINE WHEN READY TO TEST
public class Lab19 {
    public static void main(String[] args) {
        System.out.println("=== DAY 1: BOOK CLASS TESTER ===\n");

        // 1. Test Constructor & Getters
        Book b1 = new Book("Dune", "Frank Herbert");
        Book b2 = new Book("1984", "George Orwell");

        System.out.println("--- 1. Constructor & Getters ---");
        check("b1 title is Dune", b1.getTitle().equals("Dune"));
        check("b1 author is Frank Herbert", b1.getAuthor().equals("Frank Herbert"));
        check("b1 starts available (isCheckedOut == false)", !b1.isCheckedOut());
        check("b2 title is 1984", b2.getTitle().equals("1984"));
        check("b2 author is George Orwell", b2.getAuthor().equals("George Orwell"));

        // 2. Test Initial toString()
        System.out.println("\n--- 2. Initial toString() ---");
        System.out.println("Actual:   " + b1);
        System.out.println("Expected: Dune by Frank Herbert (Available)");
        check("b1 toString matches Available format",
              b1.toString().equals("Dune by Frank Herbert (Available)"));

        // 3. Test checkOut()
        System.out.println("\n--- 3. Testing checkOut() ---");
        b1.checkOut();
        check("b1 isCheckedOut is true after checkOut()", b1.isCheckedOut());
        check("b2 isCheckedOut is still false", !b2.isCheckedOut());
        System.out.println("Actual:   " + b1);
        System.out.println("Expected: Dune by Frank Herbert (Checked Out)");
        check("b1 toString matches Checked Out format",
              b1.toString().equals("Dune by Frank Herbert (Checked Out)"));

        // 4. Test returnBook()
        System.out.println("\n--- 4. Testing returnBook() ---");
        b1.returnBook();
        check("b1 isCheckedOut is false after returnBook()", !b1.isCheckedOut());
        check("b1 toString returns to Available format",
              b1.toString().equals("Dune by Frank Herbert (Available)"));

        // 5. Test Repeated Calls (Idempotency)
        System.out.println("\n--- 5. Testing Repeated Calls ---");
        b2.checkOut();
        b2.checkOut(); // Calling twice should keep it true
        check("Calling checkOut() twice keeps isCheckedOut true", b2.isCheckedOut());
        b2.returnBook();
        b2.returnBook(); // Calling twice should keep it false
        check("Calling returnBook() twice keeps isCheckedOut false", !b2.isCheckedOut());

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // Helper method to print clear PASS / FAIL results
    private static void check(String testName, boolean passed) {
        if (passed) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
        }
    }
}
    */   //REmove this line when ready to test your code.