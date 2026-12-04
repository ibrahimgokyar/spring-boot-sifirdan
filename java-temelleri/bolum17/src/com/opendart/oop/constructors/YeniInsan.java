package com.opendart.oop.constructors;

public class YeniInsan {

    public String adi;
    public String soyadi;
    public Kafa kafa;

    public YeniInsan(String adi, String soyadi, Kafa kafa)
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
                + " burnu " + kafa.burun.tip);
    }
}
