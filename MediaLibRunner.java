public class MediaLibRunner
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to your Media Library");

        MediaLib myLib = new MediaLib();

        // Create a Book
        Book myBook = new Book("Lord of the Rings", "Tolkien");
        System.out.println("Library:\n" + myLib);
        System.out.println("Book created: " + myBook);

        // Add book to library
        myLib.addBook(myBook);
        System.out.println("Library:\n" + myLib);

        // Test adjustRating
        int myRating = 5;
        myBook.adjustRating(myRating);
        System.out.println("After rating adjustment: " + myBook);

        // Prove call by value
        System.out.println("myRating after method call: " + myRating);

        // Test out-of-range values
        myBook.adjustRating(10);
        System.out.println("After invalid rating attempt: " + myBook);

        myBook.adjustRating(-20);
        System.out.println("After another invalid attempt: " + myBook);

        // Change author and show effect
        myBook.setAuthor("J.R.R. Tolkien");
        System.out.println("After author change (myBook): " + myBook);
        System.out.println("After author change (myLib):\n" + myLib);

        // Test mutator via reference from library
        Book currBook = myLib.getBook();
        currBook.setTitle("My Favorite Book");
        System.out.println("Current book: " + currBook);
        System.out.println(myLib);

        // New library example
        System.out.println("You have a NEW Library");
        MediaLib myLib2 = new MediaLib();

        Book newBook = new Book("To Kill a Mockingbird", "Lee");
        myLib2.addBook(newBook);
        System.out.println(myLib2);

        // Demonstrate testBook method
        System.out.println("before test: " + newBook);
        myLib2.testBook(newBook);
        System.out.println("after test: " + newBook);

        // Create another book (won't affect library unless added)
        newBook = new Book("1984", "Orwell");
        System.out.println(myLib2);

        // -----------------------------
        // TEST EQUALS METHOD
        // -----------------------------

        // Create a new book with the same title and author as newBook
        Book newBook2 = new Book("1984", "Orwell");

        // Test for equality
        System.out.println("newBook.equals(newBook2): " + newBook.equals(newBook2)); // should print true

        // Test for inequality
        newBook2.setTitle("Animal Farm");
        System.out.println("After changing title, newBook.equals(newBook2): " + newBook.equals(newBook2)); // should print false

        // Demonstrate private variable access restriction
        //System.out.println(newBook2.title); // ERROR: title has private access in Book
        // This line is commented out because MediaLibRunner cannot access Book's private fields directly
    }
}
