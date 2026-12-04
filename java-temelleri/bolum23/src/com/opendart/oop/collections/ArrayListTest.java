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
    }
}
