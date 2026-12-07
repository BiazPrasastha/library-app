package library;

public class Item {
    public static final double FINE_PER_DAY = 1000;

    private static int totalCreated;
    private static String codePrefix;
    
    static {
        totalCreated = 0;
        codePrefix = "LIB";
    }
    
    protected String id;
    protected String title;
    protected int year;
    
    private String borrower;            
    
    public Item(String title, int year) {
        totalCreated++;
        this.id = codePrefix + "-" + String.format("%03d", totalCreated);
        this.title = title;             
        this.year = year;
        this.borrower = null;
    }
    
    public Item(String title) {
        this(title, 2020);              
    }
    
    public static int getTotalCreated() {
        return totalCreated;
    }
    
    public double calculateFine(int lateDays) {
        double fine = lateDays * FINE_PER_DAY;   
        return fine;
    }

    public String getType() {
        return "Umum";
    }
    
    public char getCategory() {
        if (year >= 2020) {
            return 'B';                 
        } else if (year >= 2000) {
            return 'M';                 
        } else {
            return 'L';                 
        }
    }

    public boolean borrow(String name) {
        if (isBorrowed()) {
            return false;
        }
        this.borrower = name;
        return true;
    }
    
    public double giveBack(int lateDays) {
        double fine = calculateFine(lateDays);
        this.borrower = null;
        return fine;
    }

    public void showInfo() {
        System.out.println("Kode     : " + id);
        System.out.println("Judul    : " + title);
        System.out.println("Jenis    : " + getType());
        System.out.println("Tahun    : " + year + " (kategori " + getCategory() + ")");
        System.out.println("Status   : " + (isBorrowed() ? "Dipinjam oleh " + borrower : "Tersedia"));
    }

    public boolean isBorrowed() {
        return borrower != null;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
