public class App {
    public static void main(String[] args) {
        Author author1 = new Author("Антон", "Чехов");
        Author author2 = new Author("Лев", "Толстой");
        Book book1 = new Book("Война и мир", author2, 1873);
        Book book2 = new Book("Три сестры", author1, 1899);
        System.out.println(author1.getAuthorName() + " " + author1.getAuthorSurname());
        System.out.println(author2.getAuthorName() + " " + author2.getAuthorSurname());
        System.out.println(book1.getBookName() + " " + book1.getAuthor() + " " + book1.getPublishingYear());
        System.out.println(book2.getBookName() + " " + book2.getAuthor() + " " + book2.getPublishingYear());
        book2.setPublishingYear(1900);
        System.out.println(book2.getBookName() + " " + book2.getAuthor() + " " + book2.getPublishingYear());
    }
}
