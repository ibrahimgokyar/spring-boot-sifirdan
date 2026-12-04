package com.opendart.oop;

public class Test {

    public static void main(String[] args) {

        System.out.println("Merhaba Dunya");
        //bir class'tan nesne olusturma
        //ClassIsmi nesneAdi = new ClassIsmi();
        //static degiskene nesne olusturmadan sinif adiyla erisiyoruz
        Insan.boy = 180;
        Insan.uyu("Ibrahim", "Gokyar");
        System.out.println(Math.max(3, 7));   //hazir static metot ornegi: Math
        Insan i = new Insan();
        i.adi = "hakan";
        i.soyadi = "yilmaz";
        i.yas = 33;
        i.maas = 3.14;
        i.cinsiyet = false;
        //Insan class'i icindeki uyu metodunu cagirdim
        i.uyu("Hakan", "Yilmaz");

        //2 parametre alan constructor'i kullanarak nesne olusturduk
        Insan i2 = new Insan("metin", "yildiz");
        //5 parametre alan constructor'i kullanarak nesne olusturduk
        Insan i4 = new Insan("hakan", "tas", 44, 3.14, true);
        System.out.println(i2.adi + " " + i4.adi + " " + i4.yas);

        Matematik m = new Matematik();
        //1. yontem
        int gelenDeger = m.topla(15, 15);
        System.out.println("Toplam : " + gelenDeger);
        //2. yontem
        System.out.println("Toplam 2: " + m.topla(20, 20));
        System.out.println("Uc sayi : " + m.topla(1, 2, 3));
        System.out.println("Dort sayi : " + m.topla(1, 2, 3, 4));
        System.out.println("Dizi : " + m.topla(new int[] {1, 2, 3, 4, 5}));

        System.out.println("Kalan Sonuc : " + m.cikar(10, 10));
        System.out.println("Carpim Sonucu : " + m.carp(5, 5));
        System.out.println("Bolme Sonucu : " + m.bol(5, 5));

        int gelenYas = i.yasHesapla(1980);
        System.out.println("Yasiniz : " + gelenYas);

        int yasiniz = 33;
        //if(kosul) { yapilmasi gereken } else { }
        //Ilk hali:
        //if (yasiniz > 18) { System.out.println("Sisteme giris yapabilirsiniz"); }
        //else { System.out.println("Sisteme giris yapamazsiniz"); }
        if (yasiniz > 0 && yasiniz <= 18)
        {
            System.out.println("cocuksunuz");
        }
        else if (yasiniz > 18 && yasiniz <= 35)
        {
            System.out.println("gencsiniz");
        }
        else
        {
            System.out.println("Sisteme giris yapamazsiniz");
        }

        Anne a = new Anne();
        a.adi = "fahriye";
        a.soyadi = "Gokyar";
        a.uyu(a.adi, a.soyadi);
        a.adSoyadGoster(a.adi, a.soyadi);
        a.oku("Fahriye");

        Baba b = new Baba();
        b.adi = "Kasim";
        b.soyadi = "Gokyar";
        b.adSoyadGoster(b.adi, b.soyadi);

        Cocuk c = new Cocuk();
        c.adSoyadGoster("Ibrahim", "Gokyar");

        AkilliCocuk ak = new AkilliCocuk();
        ak.adi = "Hakan";
        ak.soyadi = "Yilmaz";
        ak.sifat = "Akillidir";
        ak.adSoyadSifatGoster(ak.adi, ak.soyadi, ak.sifat);

        UsluCocuk us = new UsluCocuk();
        us.dinle("Mehmet");
        b.oku(b.adi);
        b.dinle(b.adi);
        b.yaz(b.adi);
    }
}
