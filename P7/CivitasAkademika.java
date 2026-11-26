// Class induk / superclass
class Civitas {
    String nama;

    Civitas(String nama) {
        this.nama = nama;
    }

    void tampilkanIdentitas() {
        System.out.println("Nama: " + nama);
    }
}

// Class turunan / subclass
class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama);
    }
}

class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        super(nama);
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        super(nama);
    }
}

public class CivitasAkademika {
    public static void main(String[] args) {
        Dosen dosen = new Dosen("Bapak Andi");
        Mahasiswa mahasiswa = new Mahasiswa("Valdi");
        Staff staff = new Staff("Ibu Siti");

        System.out.println("=== Dosen ===");
        dosen.tampilkanIdentitas();

        System.out.println("=== Mahasiswa ===");
        mahasiswa.tampilkanIdentitas();

        System.out.println("=== Staff ===");
        staff.tampilkanIdentitas();
    }
}