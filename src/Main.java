public class Main {
    public static void main(String[] args) {
        Libary libary = new Libary("Читай город", 10);
        Book b1 = new Book("Мастер и Маргарита", "Булгаков М.", 1967);
        Book b2 = new Book("1984", "Оруэлл Дж.", 1949);
        Book b3 = new Book("Преступление и наказание", "Достаевский Ф.", 1866);
        Book b4 = new Book("Война и мир", "Толстой Л.", 1869);
        Book b5 = new Book("Гарри Поттер", "Роулинг Дж.", 1997);

        b1.setRating(5);
        b2.setRating(4);
        b3.setRating(5);
        b4.setRating(3);
        b5.setRating(4);

        libary.addBook(b1);
        libary.addBook(b2);
        libary.addBook(b3);
        libary.addBook(b4);
        libary.addBook(b5);

        System.out.println("--- ВЫДАЁМ КНИГИ ---");
        b1.borrow();
        b2.borrow();
        b3.borrow();

        System.out.println("\n--- ВОЗВРАЩАЕМ ОДНУ ---");
        b3.returnBook();

        System.out.println("\n--- ДОСТУПНЫЕ КНИГИ ---");
        libary.printAvailable();

        System.out.println("\n--- ПОИСК ПОП АВТОРУ");
        libary.findByAuthor("Булгаков М.");

        System.out.println("\n--- СТАТИСТИКА ---");
        libary.getStats();

        System.out.println("\n--- ЛУЧШАЯ КНИГА ---");
        Book best = libary.getBestBook();
        if (best != null) {
            System.out.println("лучшая книга: " + best.getTitle() + " (Рейтинг: " + best.getRating() + ")");


        }
        System.out.println("Проект сдан!");
    }
}