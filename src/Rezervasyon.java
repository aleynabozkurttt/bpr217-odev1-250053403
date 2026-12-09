public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null || oda == null) {
            throw new IllegalArgumentException("Misafir ve oda boş olamaz.");
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kişi sayısı oda kapasitesine uygun olmalıdır.");
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayısı 1-30 arasında olmalıdır.");
        }
        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() { return misafir; }
    public Oda getOda() { return oda; }
    public int getKisiSayisi() { return kisiSayisi; }
    public int getGeceSayisi() { return geceSayisi; }

    public double toplamUcret() {
        double ucret = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            ucret = ucret * 0.90;
        }
        return ucret;
    }

    public void ozetYazdir() {
        System.out.println(misafir.tamAd() + " | Oda: " + oda.getOdaNumarasi() + " | Gece: " + geceSayisi + " | Toplam: " + toplamUcret() + " TL");
    }
}
