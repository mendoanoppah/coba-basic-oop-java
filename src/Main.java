public class Main {
  public static void main(String[] args) {
    // Mobil mobil1 = new Mobil();
    // mobil1.warna = "Merah";
    // mobil1.merek = "Honda";
    // mobil1.tahun = 2020;
    // System.out.println("Warna: " + mobil1.warna);
    // System.out.println("Merek: " + mobil1.merek);
    // System.out.println("Tahun: " + mobil1.tahun);
    // mobil1.maju();
    // mobil1.mundur();
    // mobil1.belok();

    Mobil mobil = new Mobil("biru", "honda", 2000);

    mobil.nyalakan();
    mobil.gas();
    mobil.gas();
    mobil.gas();
    mobil.gas();
    mobil.gas();
    mobil.rem();
    mobil.matikan();
  }
}

