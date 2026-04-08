package com.bankingapp;

public interface HesapIslemleri {

    // vadeli vadesiz hesaplariun hepsinde bu emetodlari kullanilacak
    void paraYatir(double miktar);
    void paraCek(double miktar);
    void transferYap(Hesap hedefHesap, double miktar);
    void bakiyeGoster();
    void islemGecmisiGoster();

}
