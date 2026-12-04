package com.opendart.oop.collections;

import java.util.ArrayList;

public class ArrayListTest {

    public static void main(String[] args) {

        // Videodaki gibi tip belirtmeden (raw) ArrayList: Eclipse sari uyari gosterir
        ArrayList liste = new ArrayList();
        liste.add(35);
        liste.add(3.14);
        liste.add(true);
        liste.add("ibrahim");
        liste.add("hakan");
        liste.add("Metin");
        //add(index, eleman): elemani istenen siraya ekler
        liste.add(0, "hande");
        liste.add(44);
        if (liste.contains("ibrahim2"))
        {
            System.out.println("Boyle biri listede var");
        }
        else
        {
            System.out.println("Boyle biri listede yok");
        }

        System.out.println("Bu listede : " + liste.size() + " eleman var");
        liste.remove(0);
        System.out.println("Bu listede : " + liste.size() + " eleman var");

        //convert etme, cast etme, casting
        //bir type'i baska bir type'a donusturmek
        String str = "35";
        int sayi = Integer.valueOf(str);
        String str2 = String.valueOf(sayi);
        System.out.println(sayi + 1);
        System.out.println(str2 + 1);

        String[] renkler = {"sari", "kirmizi", "yesil", "beyaz"};
        for (String st : renkler)
        {
            System.out.println(st);
        }

        //icine personel tipinde veri alan bir listemiz olsun
        //icine 3 tane personel ekleyip
        //bu 3 personel adini soyadini maasini ve toplam maaslarini yazdiralim
        ArrayList<Personel> personelListesi = new ArrayList<Personel>();
        Personel p1 = new Personel("ibrahim", "gokyar", 50000.0);
        Personel p2 = new Personel("Hakan", "Yilmaz", 60000.0);
        personelListesi.add(p1);
        personelListesi.add(p2);
        personelListesi.add(new Personel("Metin", "Yildiz", 80000.0));
        double toplamMaas = 0.0;
        for (Personel p : personelListesi)
        {
            System.out.println("personelin adi : " + p.adi + " soyadi : " + p.soyadi
                    + " maasi : " + p.maasi);
            toplamMaas += p.maasi;
        }
        System.out.println("Personellerin toplam maasi : " + toplamMaas + " TL dir");
    }
}
