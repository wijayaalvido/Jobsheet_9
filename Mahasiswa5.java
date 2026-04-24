public class Mahasiswa5 {
    String nim;
    String nama;
    String kelas;
    int nilai;

    public Mahasiswa5(String nim, String nama, String kelas) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        nilai = -1;
    }

    public void tugasDinilai(int nilai) {
        this.nilai = nilai;
    }
}