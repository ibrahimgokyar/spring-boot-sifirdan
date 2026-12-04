package com.opendart.oop;

public class Test {

    public static void main(String[] args) {

        System.out.println("Merhaba Dunya");
        //bir class'tan nesne olusturma
        //ClassIsmi nesneAdi = new ClassIsmi();
        Insan i = new Insan();
        i.adi = "hakan";
        i.soyadi = "yilmaz";
        i.yas = 33;
        i.maas = 3.14;
        i.cinsiyet = false;
        //Insan class'i icindeki uyu metodunu cagirdim
        i.uyu();
    }
}
