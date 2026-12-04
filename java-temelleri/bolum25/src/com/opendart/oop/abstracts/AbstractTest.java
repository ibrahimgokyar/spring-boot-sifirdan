package com.opendart.oop.abstracts;

public class AbstractTest {

    public static void main(String[] args) {

        //Calisan c = new Calisan();   // derlenmez: abstract class'tan nesne olusturulamaz
        GenelMudur gm = new GenelMudur();
        Mudur m = new Mudur();
        Programci p = new Programci();
        Stajyer s = new Stajyer();
        double toplamMaas = 0.0;

        toplamMaas = gm.maasinizNedir() + m.maasinizNedir() + p.maasinizNedir() + s.maasinizNedir();
        System.out.println("Calisanlar : " + toplamMaas + " toplam TL maas aliyorlar");
    }
}
