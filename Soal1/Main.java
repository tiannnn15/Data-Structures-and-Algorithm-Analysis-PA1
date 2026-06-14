public class Main {
    public static void main(String[] args) {
        
        //simpan minimal 3 objek Mahasiswa ke dalam array
        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Cici", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Doni", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Eca", "2440005", "Akuntansi", 3.20);

        //menampilkan data mahasiswa
        System.out.println("=== DATA MAHASISWA ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfoMahasiswa();
        }
    }
}
