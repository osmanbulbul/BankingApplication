package com.bankingapp;

import java.util.ArrayList;
import java.util.List;

public abstract class Hesap implements HesapIslemleri{
    // alt siniflardan erisim icin protected kullandim
    protected String hesapNo;
    protected String hesapSahibi;
    protected double bakiye;
    protected String hesapTipi;

    protected List<String> islemGecmisi;

    public Hesap(String hesapNo,String hesapSahibi, double baslangicBakiye, String hesapTipi) {
        this.hesapNo = hesapNo;
        this.hesapSahibi = hesapSahibi;
        this.bakiye = baslangicBakiye;
        this.hesapTipi = hesapTipi;
        this.islemGecmisi = new ArrayList<>();
        islemGecmisi.add("Hesap Acildi - Baslangic Bakiyesi:"+baslangicBakiye+" TL");
    }

    protected void islemKaydet(String islem){
        islemGecmisi.add(islem);
    }

    @Override // tum alt siniflar miras alir
    public void islemGecmisiGoster(){
        System.out.println("/n------- "+hesapNo+" Islem Gecmisi -----");
        for (int i=0;i<islemGecmisi.size();i++){
            System.out.println((i+1)+ "."+islemGecmisi.get(i));
        }
    }

    @Override // tum alt siniflar miras alir
    public void bakiyeGoster(){
        System.out.println("Hesap No:"+hesapNo);
        System.out.println("Hesap Tipi:"+hesapTipi);
        System.out.println("Bakiye: "+bakiye+" TL");
    }

    public String getHesapNo(){
        return hesapNo;
    }

    public String getHesapSahibi(){
        return hesapSahibi;
    }

    public double getBakiye(){
        return bakiye;
    }

    public String getHesapTipi(){
        return hesapTipi;
    }

    public List<String> getIslemGecmisi(){
        return islemGecmisi;
    }

    @Override 
    public abstract void paraYatir(double miktar);

    @Override 
    public abstract void paraCek(double miktar);

    @Override
    public abstract void transferYap(Hesap hedefHesap, double miktar);



    
}
