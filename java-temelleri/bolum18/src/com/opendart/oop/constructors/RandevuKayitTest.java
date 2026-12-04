package com.opendart.oop.constructors;

public class RandevuKayitTest {

    public static void main(String[] args) {

        Goz goz = new Goz("Kahverengi", "retina", 2, 2);
        Kulak kulak = new Kulak("Genis");
        Burun burun = new Burun("Kemer");
        Kafa kafa = new Kafa(goz, kulak, burun);
        Musteri m = new Musteri("ibrahim", "gokyar", kafa);
        m.randevuKaydet();
    }
}
