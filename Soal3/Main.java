import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        //simpan minimal 3 objek Mahasiswa ke dalam array
        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Cici", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Doni", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Eca", "2440005", "Akuntansi", 3.20);

        //disini saya buat program dengan user memilih pilihan untuk menampilkan data atau ubah ipk
        Scanner input = new Scanner(System.in);
        System.out.println("1. Tampilkan Data Mahasiswa");
        System.out.println("2. Ubah IPK");
        System.out.println("Pilihan : ");
        int pilih = input.nextInt();

        if (pilih == 1){
            System.out.println("=== DATA MAHASISWA ===");
            for (int i = 0; i < daftar.length; i++) {
                daftar[i].tampilkanInfoMahasiswa();
                System.out.println("\n");
            }
        } else if (pilih == 2){
            input.nextLine();
            
            //meminta inputan nim yang akan diubah
            System.out.println("Masukkan NIM mahasiswa yang ingin diupdate : " );
            String cariNim = input.nextLine();

            //inisialisasi nim belum ditemukan
            boolean valid = false;

            //mencari mahasiswa berdasarkan inputan nim dari user
            for (Mahasiswa mahasiswa : daftar) {
                if (mahasiswa.getNim().equals(cariNim)) {

                    System.out.print("Masukkan IPK baru : ");
                    double ipkBaru = input.nextDouble();

                    mahasiswa.updateIpk(ipkBaru);

                    System.out.print("Data berhasil diperbarui!");

                    System.out.println("\n\n=== Data Mahasiswa ===");
                    mahasiswa.tampilkanInfoMahasiswa();

                    valid = true;
                } 
            }

            //pesan jika user salah menginput nim
            if (!valid) {
                System.out.println("NIM tidak ditemukan");
            }

        } else {
            System.out.println("Anda salah menginputkan pilihan!");
        }

        input.close(); 
    }
}