public class Mobil {

  String warna;
  String merek;
  int tahun;
  int kecepatan;
  Boolean mesinMenyala;
  Boolean matikan;
  Boolean gas;
  Boolean rem;

  public Mobil(String warna, String merek, int tahun) {
    this.warna = warna;
    this.merek = merek;
    this.tahun = tahun;
    this.kecepatan = 0;
    this.mesinMenyala = false;
  }

  void nyalakan() {
    mesinMenyala = true;
    kecepatan = 0;
    System.out.println("mesin menyala, kecepatan " + kecepatan);
  }

  void matikan() {
    matikan = true;
    kecepatan += 0;
    System.out.println("mesin mati, kecepatan " + kecepatan);
  }

  void gas() {
    if(mesinMenyala) {
      kecepatan = kecepatan + 5;
      System.out.println("gasss, kecepatan " + kecepatan);
    } else {
      System.out.println("mesin mati, gk bisa gas");
    }
  }

  void rem() {
    if(!mesinMenyala) {
      System.out.println("mesin mati");
      return;
    }

    while (kecepatan > 0) {
      if(kecepatan >= 5) {
        kecepatan -= 5;
      } else {
        kecepatan = 0;
      }
      System.out.println("remmm, kecepatan " + kecepatan);
    }
  }
}