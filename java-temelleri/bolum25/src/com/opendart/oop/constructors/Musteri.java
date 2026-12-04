package com.opendart.oop.constructors;

public class Musteri {

    public String adi;
    public String soyadi;
    public Kafa kafa;

    public Musteri(String adi, String soyadi, Kafa kafa)
    {
        this.adi = adi;
        this.soyadi = soyadi;
        this.kafa = kafa;
    }

    public void randevuKaydet()
    {
        System.out.println("Randevu alan kisinin adi : " + adi
                + " soyadi : " + soyadi
                + " goz rengi : " + kafa.goz.renk
                + " kulagi " + kafa.kulak.sekil
                + " burnu " + kafa.burun.tip
                + " retina : " + kafa.goz.retina
                + " gozyukseklik : " + kafa.goz.gozYukseklik
                + " gozGenislik : " + kafa.goz.gozGenislik);
    }
}
