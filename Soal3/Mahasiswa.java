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

    //untuk mendapatkan inputan nim dari user yang akan dicari
    public String getNim() {
        return nim;
    }
    //untuk mendapatkan inputan ipk yang baru dari user
    public double getIpk(){
        return ipk;
    }

    //untuk set ipk baru dari inputan user
    public void setIpk(double ipk){
        this.ipk = ipk;
    }

    //method untuk memperbarui ipk salah satu mahasiswa dari inputan user
    public void updateIpk(double ipkBaru){
        this.ipk = ipkBaru;
    }

    //method untuk mengecek dan menampilkan kelulusan mahasiswa
    public void cekKelulusan(){
        if (ipk >= 3.00){
            System.out.println("Status : Lulus");
        } else {
            System.out.println("Status : Belum Lulus");
        }
    }

    //method untuk menentukan predikat akademik mahasiswa berdasarkan nilai ipk
    public void hitungPredikat(){
        if (ipk >= 3.75){
            System.out.println("Predikat : Dengan Pujian");
        } else if (ipk >= 3.50 && ipk < 3.75){
            System.out.println("Predikat : Sangat Memuaskan");
        } else if (ipk >= 3.00 && ipk < 3.50){
            System.out.println("Predikat : Memuaskan");
        } else {
            System.err.println("Predikat : Perlu Perbaikan");
        }
    }

    //method untuk menampilkan informasi mahasiswa
    public void tampilkanInfoMahasiswa(){
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK : " + ipk);
        cekKelulusan();
        hitungPredikat();
    }
}
