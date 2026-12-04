package com.opendart.oop.arrays;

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

    }
}
