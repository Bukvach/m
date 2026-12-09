public class Book {
    private String title;
    private String author;
    private int year;
    private boolean isAvalible;

    private int rating;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvalible = true;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvalible() {
        return isAvalible;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        }
    }

    public boolean borrow() {
        if (isAvalible) {
            isAvalible = false;
            return true;
        } else {
            return false;
        }
    }

    public void returnBook() {
        isAvalible = true;
    }

    public String getInfo() {
        String status = isAvalible ? "[Доступна]" : "[Выдана]";
        return "\"" + title + "\" - " + author + " (" + year + ") " + status;
    }
}


