// [Poin C] Inheritance: Super Class (Induk)
// [Poin A] Class & Constructor
public abstract class Orang {
    protected String nama;
    protected String id;

    public Orang(String nama, String id) {
        this.nama = nama;
        this.id = id;
    }

    // Abstract method untuk Polymorphism
    public abstract String getRole();
}