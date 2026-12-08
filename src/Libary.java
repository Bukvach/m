public class Libary {
    private String name;
    private Book[] books;
    private int bookCount;

    public Libary(String name, int maxSize) {
        this.name = name;
        this.books = new Book[maxSize];
    this.bookCount = 0;
    }
     public void addBook (Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("Нет места для новой книги!");
        }
    }
    public void printAvailable() {
        System.out.println("Доступные книги");
        for (int i = 0; i<bookCount; i++) {
            if (books[i].isAvalible()) {
                System.out.println(books[i].getInfo());}
            }
        }
        public void getStats() {
            int availableCount = 0;
            for (int i = 0; i < bookCount; i++) {
                if (books[i].isAvalible()) {
                    availableCount++;
                }
            }
            int borrowCount = bookCount - availableCount;
            System.out.println("Библиотека \"" + name + "\"");
            System.out.println("Всего книг: " + bookCount);
            System.out.println("Выдано: " + borrowCount);
            System.out.println("Доступно: " + availableCount);
        }
        public Book getBestBook() {
        if (bookCount == 0) return null;
        Book bestBook = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].getRating() > bestBook.getRating ()) {
                bestBook = books[i];
            }
        }
        return bestBook;
        }
        public void findByAuthor(String author) {
            System.out.println("Книги автора " +  author + ":");
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getAuthor().equalsIgnoreCase(author)) {
                    System.out.println(books[i].getInfo());
                }
            }
        }
            }

