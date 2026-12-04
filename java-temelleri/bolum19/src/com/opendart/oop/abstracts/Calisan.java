package com.opendart.oop.abstracts;

//abstract class'larin nesnesi olusturulamaz
//abstract metot iceren class abstract olmak zorundadir
public abstract class Calisan {

    public void mesaiyeBasla()
    {
        System.out.println("Mesaiye baslandi");
    }

    //govdesiz (abstract) metot: alt siniflar doldurmak zorunda
    public abstract double maasinizNedir();

}
