package com.opendart.oop;

public class Insan
{   //baslangic scope

    //access modifiers (public, protected, default, private) dataType degiskenAdi
    //NOT: Videoda bu satirda "finally" de yaziyor; erisim belirleyicisi degildir.
    //     Dorduncu erisim duzeyi default (package-private) olandir.
    //String degiskenlerde alfanumerik degerler saklanir
    public String adi = "ibrahim123";
    public String soyadi = null;
    //tam sayisal 2,1372837
    public int yas = 0;   //videonun sonunda bir an "boy" yaziliyor, sonraki bolumlerde "yas" kullaniliyor
    //kesirli ifadelerde verileri saklamak icin
    public double maas = 0.0;
    //true ya da false seklinde deger alir
    public boolean cinsiyet;

    //static: nesne olusturmadan sinif adiyla erisilir
    public static int boy;

    //metotlar 2'ye ayrilir: deger donduren ve deger dondurmeyen metotlar
    // EK: uyu metodu kursa alinmayan bir arada iki parametre alacak sekilde degistirildi (ekranda boyle).
    public static void uyu(String isim, String soyIsim)
    {
        System.out.println(isim + " " + soyIsim + " uyuyor");
    }

    // EK: yasHesapla kursa alinmayan bir arada yazildi; Test'te ekranda kullaniliyor.
    public int yasHesapla(int dogumYili) {
        int sonuc = 0;
        sonuc = 2026 - dogumYili;
        return sonuc;
    }

    // EK: Bolum 07 alistirmasinin cozumu olarak eklenen metot (ekranda boyle).
    public void adSoyadGoster(String isim, String soyIsim)
    {
        System.out.println("Kisinin adi : " + isim + " kisinin soyadi : " + soyIsim);
    }

    //constructor class'in ismi ile ayni
    //geri donus tipi olmayan metotlara denir
    //bos constructor
    public Insan()
    {

    }

    //parametre alan constructor
    public Insan(String isim, String soyIsim)
    {
        adi = isim;
        soyadi = soyIsim;
    }

    //5 parametre alan constructor: this ile class'in kendi degiskenini parametreden ayiriyoruz
    public Insan(String adi, String soyadi, int yas, double maas, boolean cinsiyet)
    {
        this.adi = adi;
        this.soyadi = soyadi;
        this.yas = yas;
        this.maas = maas;
        this.cinsiyet = cinsiyet;
    }
}   //bitis scope
