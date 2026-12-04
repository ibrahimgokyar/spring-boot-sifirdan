package com.opendart.oop.arrays;

import com.opendart.oop.abstracts.Calisan;
import com.opendart.oop.abstracts.GenelMudur;
import com.opendart.oop.abstracts.Mudur;
import com.opendart.oop.abstracts.Programci;
import com.opendart.oop.abstracts.Stajyer;

public class TestArray {

    public static void main(String[] args) {

        //for dongusu: baslangic; kosul; artis
        for (int i = 1; i <= 10; i++)
        {
            System.out.println(i);
        }

        //ic ice for dongusu
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                System.out.println("i : " + i + " j : " + j);
            }
        }

        // veritip[] diziadi = new veritip[7];
        //sabit boyutlu bir dizi tanimladim
        String[] gunler = new String[7];
        gunler[0] = "Pazartesi";
        gunler[1] = "Sali";
        gunler[2] = "Carsamba";
        gunler[3] = "Persembe";
        gunler[4] = "Cuma";
        gunler[5] = "Cumartesi";
        gunler[6] = "Pazar";

        for (int i = 0; i < gunler.length; i++)
        {
            System.out.println(gunler[i]);
        }

        //2. yontem: n elemanli bir dizi tanimladik
        int[] sayilar = {1, 2, 3, 4, 5, 7, 11, 22, 33, 44, 66, 88};
        int toplam = 0;
        for (int i = 0; i < sayilar.length; i++)
        {
            //toplam = toplam + sayilar[i];
            toplam += sayilar[i];
        }
        System.out.println("Sayilarin toplami : " + toplam);

        //icine Calisan tipinde veri alan bir array'imiz ve
        //array icinde calisan tipinde nesnelere ekleyip
        //tum calisanlarin toplam ne kadar maas aldiklarini ekrana yazdiralim
        GenelMudur gm = new GenelMudur();
        Mudur m = new Mudur();
        Programci p = new Programci();
        Stajyer s = new Stajyer();
        Calisan[] calisanlar = {gm, m, p, s};
        double toplamMaas = 0.0;
        for (int i = 0; i < calisanlar.length; i++)
        {
            toplamMaas += calisanlar[i].maasinizNedir();
        }
        System.out.println("Calisanlarin toplam maasi : " + toplamMaas + " TL dir");
    }
}
