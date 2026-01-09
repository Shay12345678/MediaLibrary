/*
 * Activity 2.2.7
 *
 * A Book class for the MediaLibrary program
 */
public class Book
{
    private String title;
    private String author;
    private int rating;

    /*** Constructor ****/
    public Book(String t, String a)
    {
        title = t;
        author = a;
        rating = 0;
    }

    /*** Accessor methods ***/
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getRating() {
        return rating;
    }

    /*** toString method ***/
    public String toString() 
    {
        String info = "\"" + title + "\", written by " + author;
        if (rating != 0) 
        { 
            info += ", rating is " + rating;
        }
        return info;
    }

    /*** Mutator methods ***/
    public int adjustRating(int r)
    {
        int newRating = rating + r;

        // only update rating if within valid range
        if (newRating >= 0 && newRating <= 10)
        {
            rating = newRating;
        }

        // change parameter to prove call-by-value
        r = 0;

        return rating;
    }

    public void setTitle(String t) {
        title = t;
    }

    public void setAuthor(String a) {
        author = a;
    }

    /*** Equals method ***/
    public boolean equals(Book b)
    {
        if (b == null) {
            return false; // safety check
        }
        return this.title.equals(b.getTitle()) && this.author.equals(b.getAuthor());
    }
}
