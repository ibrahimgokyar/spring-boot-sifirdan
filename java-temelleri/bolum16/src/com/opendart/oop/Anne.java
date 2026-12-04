package com.opendart.oop;

import com.opendart.oop.interfaces.IOzellik;

//Anne class'i Insan class'indan turemistir
//Anne class'i Insan class'indaki public olan
//tum degiskenlere ve metotlara erisebilir
public class Anne extends Insan implements IOzellik {

    @Override
    public void oku(String isim) {

        System.out.println(isim + " okuyor");

    }
}
