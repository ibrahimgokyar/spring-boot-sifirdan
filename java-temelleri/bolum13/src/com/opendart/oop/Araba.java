package com.opendart.oop;

// EK: Araba sinifi kursa alinmayan onceki derste (odev olarak) yazildi;
// bu bolumde debug ornegi olarak ekranda kullaniliyor. Icerik ekrandan alindi.
public class Araba {

    //properties
    public String marka;
    public String model;
    public int kapiSayisi;
    public int pencereSayisi;

    //methodlar
    public void git(String brand, String modeli)
    {
        System.out.println(brand + " " + modeli + " gidiyor");
    }
}
