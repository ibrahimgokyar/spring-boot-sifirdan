package com.opendart.oop;

import com.opendart.oop.interfaces.IDinle;

// Yalnizca ihtiyac duydugu yetenegi (dinleme) interface ile aliyor.
public class UsluCocuk extends Cocuk implements IDinle {

    @Override
    public void dinle(String isim) {

        System.out.println(isim + " dinliyor");

    }
}
