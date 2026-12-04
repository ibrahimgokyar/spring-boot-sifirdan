package com.opendart.oop.constructors;

// EK: test sinifi bir sonraki bolumde ekranda gorunuyor; bu bolumun kodunu calistirabilmek icin eklendi.
public class RandevuKayitTest {

    public static void main(String[] args) {

        Goz goz = new Goz("Kahverengi");
        Kulak kulak = new Kulak("Genis");
        Burun burun = new Burun("Kemer");
        Kafa kafa = new Kafa(goz, kulak, burun);
        YeniInsan y = new YeniInsan("ibrahim", "gokyar", kafa);
        y.randevuKaydet();
    }
}
