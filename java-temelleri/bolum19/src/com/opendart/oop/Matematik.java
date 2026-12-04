package com.opendart.oop;

public class Matematik {

    //disaridan 2 tane int tipinde parametre alan
    //ve geriye int tipinde deger donen
    //adi topla olan bir metot yazacagiz
    //overload: metodun adi ayni, parametreleri farkli
    public int topla(int sayi1, int sayi2)
    {
        int sonuc = 0;
        sonuc = sayi1 + sayi2;
        return sonuc;
    }

    public int topla(int sayi1, int sayi2, int sayi3)
    {
        return sayi1 + sayi2 + sayi3;
    }

    public int topla(int sayi1, int sayi2, int sayi3, int sayi4)
    {
        return sayi1 + sayi2 + sayi3 + sayi4;
    }

    //dizi parametresiyle istedigimiz kadar sayi
    public int topla(int[] sayilar)
    {
        int sonuc = 0;
        for (int i = 0; i < sayilar.length; i++)
        {
            sonuc += sayilar[i];
        }
        return sonuc;
    }

    // EK: cikar, carp, bol metotlari kursa alinmayan bir arada yazildi; Test'te ekranda kullaniliyor.
    public int cikar(int sayi1, int sayi2) { return sayi1 - sayi2; }
    public int carp(int sayi1, int sayi2) { return sayi1 * sayi2; }
    public int bol(int sayi1, int sayi2) { return sayi1 / sayi2; }

}
