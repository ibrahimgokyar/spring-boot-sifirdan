package com.opendart.oop;

public class TestAraba {

    public static void main(String[] args) {
        // Debug: bu satira breakpoint koyup F6 / F5 ile ilerleyin
        Araba a = new Araba();
        a.marka = "Bmw";
        a.model = "x5";
        a.kapiSayisi = 4;
        a.pencereSayisi = 4;
        System.out.println("Siparis verilen arabanin markasi : " +
                a.marka + " modeli : " + a.model +
                " kapi sayisi : " + a.kapiSayisi +
                " pencere sayisi : " + a.pencereSayisi);

        a.git("Bmw", "X5");
    }
}
