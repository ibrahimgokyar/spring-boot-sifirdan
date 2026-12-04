package com.opendart.oop;

import com.opendart.oop.interfaces.IDinle;
import com.opendart.oop.interfaces.IOku;
import com.opendart.oop.interfaces.IYaz;

// EK: Babanin uc yetenegi birden alma hali; videoda "implements A, B" ile anlatiliyor,
// metot govdeleri konsol ciktisina ("Kasim okuyor / dinliyor / yaziyor") gore yazildi.
public class Baba extends Insan implements IOku, IDinle, IYaz {

    @Override
    public void oku(String isim) { System.out.println(isim + " okuyor"); }

    @Override
    public void dinle(String isim) { System.out.println(isim + " dinliyor"); }

    @Override
    public void yaz(String isim) { System.out.println(isim + " yaziyor"); }
}
