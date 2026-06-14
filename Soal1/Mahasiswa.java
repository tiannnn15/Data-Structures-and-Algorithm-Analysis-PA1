public class Mahasiswa {
    
    //enkapsulasi atribut dengan modifier private
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    //constructor untuk data mahasiswa dengan modifier public
    public Mahasiswa(String nama, String nim, String jurusan, double ipk){
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    //method untuk menampilkan informasi mahasiswa
    public void tampilkanInfoMahasiswa(){
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK : " + ipk);
        System.out.println("\n");
    }
}
