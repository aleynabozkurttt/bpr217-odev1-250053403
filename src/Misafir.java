public class Misafir {
    private String ad;
    private String soyad;
    private String telefon;

    public Misafir(String ad, String soyad, String telefon) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Ad boş olamaz.");
        }
        if (soyad == null || soyad.isBlank()) {
            throw new IllegalArgumentException("Soyad boş olamaz.");
        }
        this.ad = ad;
        this.soyad = soyad;
        setTelefon(telefon);
    }

    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getTelefon() { return telefon; }

    public void setTelefon(String telefon) {
        if (telefon == null || (telefon.length() != 10 && telefon.length() != 11)) {
            throw new IllegalArgumentException("Telefon 10 veya 11 haneli olmalıdır.");
        }
        for (int i = 0; i < telefon.length(); i++) {
            if (telefon.charAt(i) < '0' || telefon.charAt(i) > '9') {
                throw new IllegalArgumentException("Telefon yalnızca rakamlardan oluşmalıdır.");
            }
        }
        this.telefon = telefon;
    }

    public String tamAd() { return ad + " " + soyad; }
}
