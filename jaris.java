// Interface Shape: berfungsi sebagai kontrak umum
// Semua bentuk (BangunDatar) wajib memiliki method getArea()
interface Shape {
    double getArea();
}

// Abstract Class BangunDatar: kelas induk untuk semua bangun datar
// Mengimplementasikan interface Shape
// Menyimpan properti umum: nama bangun
abstract class BangunDatar implements Shape {
    protected String nama; // atribut nama untuk semua bentuk

    // Konstruktor BangunDatar untuk memberikan nama pada setiap objek turunan
    public BangunDatar(String nama) {
        this.nama = nama;
    }

    // Method untuk mengembalikan nama bangun datar
    public String getName() {
        return nama;
    }
}

// Class Rectangle: turunan dari BangunDatar
// Memiliki atribut khusus: width (lebar) dan height (tinggi)
class Rectangle extends BangunDatar {
    private double width;
    private double height;

    // Konstruktor Rectangle
    // Memanggil konstruktor superclass dengan nama “Persegi Panjang”
    public Rectangle(double width, double height) {
        super("Persegi Panjang");
        this.width = width;
        this.height = height;
    }

    // Override method getArea() untuk menghitung luas persegi panjang
    @Override
    public double getArea() {
        return width * height;
    }
}

// Class Circle: turunan dari BangunDatar
// Memiliki atribut radius (jari-jari)
class Circle extends BangunDatar {
    private double radius;

    // Konstruktor Circle, memanggil superclass dengan nama “Lingkaran”
    public Circle(double radius) {
        super("Lingkaran");
        this.radius = radius;
    }

    // Override method getArea() untuk menghitung luas lingkaran
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

// Class Triangle: turunan dari BangunDatar
// Memiliki atribut base (alas) dan height (tinggi)
class Triangle extends BangunDatar {
    private double base;
    private double height;

    // Konstruktor Triangle, memanggil superclass dengan nama “Segitiga”
    public Triangle(double base, double height) {
        super("Segitiga");
        this.base = base;
        this.height = height;
    }

    // Override method getArea() untuk menghitung luas segitiga
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}

// Class utama (main class) bernama jaris
// Digunakan untuk mengeksekusi program
public class jaris {
    public static void main(String[] args) {
        // Membuat array of object berisi 3 objek BangunDatar
        BangunDatar[] shapes = new BangunDatar[3];

        // Mengisi array dengan berbagai bentuk
        shapes[0] = new Rectangle(5, 10); // Persegi panjang dengan lebar 5 dan tinggi 10
        shapes[1] = new Circle(7);        // Lingkaran dengan jari-jari 7
        shapes[2] = new Triangle(6, 4);   // Segitiga dengan alas 6 dan tinggi 4

        // Menampilkan daftar semua bangun datar dan luasnya
        System.out.println("=== DAFTAR BANGUN DATAR ===");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(
                "Objek ke-" + (i + 1) + ": " +                 // Menampilkan urutan objek
                shapes[i].getName() +                          // Menampilkan nama bangun
                " memiliki luas = " + shapes[i].getArea()      // Menampilkan luas hasil perhitungan
            );
        }
    }
}
