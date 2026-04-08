package com.bankingapp;

import java.util.ArrayList;
import java.util.List;

public class Musteri {
    
    private String musteriID;
    private String ad;
    private String soyad;
    private String tcKimlikNo;
    private String sifre;
    private List<Hesap> hesaplar;

    public Musteri(String musteriID, String ad, String soyad, String tcKimlikNo, String sifre) {
        this.musteriID = musteriID;
        this.ad = ad;
        this.soyad = soyad;
        this.tcKimlikNo = tcKimlikNo;
        this.sifre = sifre;
        this.hesaplar = new ArrayList<>();

    }

    public void hesapEkle(Hesap hesap){
        hesaplar.add(hesap);
        System.out.println(hesap.getHesapTipi()+" eklendi. Hesap No: "+hesap.getHesapNo());
    }

    public Hesap hesapGetir(String hesapNo){
        for (Hesap hesap : hesaplar){
            if (hesap.getHesapNo().equals(hesapNo)){
                return hesap;
            }
        }
        System.out.println("Hata: Hesap bulunamadi. Hesap No: "+hesapNo);
        return null;
    }

    public void hesaplariGoster() {
        if (hesaplar.isEmpty()) {
            System.out.println("Kayitli  hesap bulunamadi.");
            return;
        }
        System.out.println("\n--- " + ad + " " + soyad + " Hesapları ---");
        for (int i = 0; i < hesaplar.size(); i++) {
            System.out.println((i + 1) + ". " + hesaplar.get(i).getHesapNo()
                    + " | " + hesaplar.get(i).getHesapTipi()
                    + " | " + hesaplar.get(i).getBakiye() + " TL");
        }
    }

    public String getMusteriID(){
        return musteriID;
    }

    public String getAd(){
        return ad;
    }
    public String getSoyad(){
        return soyad;
    }
    public String getTcKimlikNo(){
        return tcKimlikNo;
    }
    public String getSifre(){
        return sifre;
    }
    public List<Hesap> getHesaplar(){
        return hesaplar;
    }

}
