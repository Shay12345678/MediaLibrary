/**
 * Activity 2.2.7
 * 
 * A MediaLib class for the MediaLibrary program
 */
public class MediaLib
{
  private Book book;

  public void addBook(Book b)
  {
    book = b;
  }

  public String toString()
  {
    if (book == null)
    {
      return "MediaLib has no books.";
    }
    else
    {
      return "MediaLib contains: " + book.toString();
    }
  }
  public Book getBook()
  {
    return book;
  }
  // Demonstrates aliasing by modifying the Book object
  public void testBook(Book tester)
  {
    tester.setTitle("Changed Inside MediaLib");
    System.out.println("Inside MediaLib.testBook(): " + tester);
  }


}