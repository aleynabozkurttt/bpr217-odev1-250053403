public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Aleyna Bozkurt | 250053403");
        Oda tekOda = new Oda(101, "Tek", 1, 1000);
        Oda ciftOda = new Oda(202, "Çift", 2, 1500);
        Oda aileOda = new Oda(303, "Aile", 4, 2500);
        Misafir ilkMisafir = new Misafir("Deniz", "Kaya", "05550000001");
        Misafir ikinciMisafir = new Misafir("Ece", "Demir", "05550000002");
        Rezervasyon kisaKonaklama = new Rezervasyon(ilkMisafir, ciftOda, 2, 3);
        Rezervasyon uzunKonaklama = new Rezervasyon(ikinciMisafir, ciftOda, 1, 7);
        Rezervasyon aileKonaklama = new Rezervasyon(ilkMisafir, aileOda, 4, 2);

        tekOda.bilgiYazdir();
        ciftOda.bilgiYazdir();
        aileOda.bilgiYazdir();
        System.out.println("Fiyat güncellemesinden önce:");
        kisaKonaklama.ozetYazdir();
        uzunKonaklama.ozetYazdir();
        aileKonaklama.ozetYazdir();
        ciftOda.fiyatGuncelle(20);
        System.out.println("Yüzde 20 fiyat artışından sonra:");
        kisaKonaklama.ozetYazdir();
        uzunKonaklama.ozetYazdir();

        // Misafir hataliMisafir = new Misafir("Ali", "Yılmaz", "123456789012");
        // Rezervasyon hataliRezervasyon = new Rezervasyon(ilkMisafir, tekOda, 3, 2);
    }
}
