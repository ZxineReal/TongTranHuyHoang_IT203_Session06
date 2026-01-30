import java.text.NumberFormat;

public class Ex05 {
    public static class Book {
        NumberFormat nf = NumberFormat.getNumberInstance();
        private String bookId;
        private String title;
        private String author;
        private float price;

        public Book(String bookId, String title, String author, float price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Mã sách: " + this.bookId);
            System.out.println("Tên sách: " + this.title);
            System.out.println("Tác giả: " + this.author);
            System.out.println("Giá: " + nf.format(this.price));
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("B1", "Dế mèn phiêu lưu ký", "Tô Hoài", 20000);
        b1.printInfo();
    }
}
