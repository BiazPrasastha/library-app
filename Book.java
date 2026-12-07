package library;

public class Book extends Item {
    private static final float FINE_MULTIPLIER = 1.5f;

    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public double calculateFine(int lateDays) {
        return super.calculateFine(lateDays) * FINE_MULTIPLIER;
    }

    @Override
    public String getType() {
        return "Buku";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Penulis  : " + author);
        System.out.println("Judul lengkap: " + title + " oleh " + author);
    }
}
