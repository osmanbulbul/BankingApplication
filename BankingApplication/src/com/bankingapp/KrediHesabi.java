package com.bankingapp;

public class KrediHesabi extends Hesap {
    
    private double krediLimiti;
    private double borc;

    public KrediHesabi(String hesapNo,String hesapSahibi,double krediLimiti){
        super(hesapNo,hesapSahibi,0,"Kredi Hesabi");
        this.krediLimiti=krediLimiti;
        this.borc=0;
        islemKaydet("Kredi Limiti Tanimlandi: "+krediLimiti+" TL");
    }

    @Override
    public void paraYatir(double miktar){
        if(miktar<=0){
            System.out.println("Hata: Yatirilacak miktar 0'dan buyuk olmalidir.");
            return;
        }

        if(miktar>borc){
            System.out.println("Hta: Odeme miktari borctan fazla olamaz.Mevcut Borc: "+borc+" TL");
            return;
        }

        borc-=miktar;
        islemKaydet("Borc Odendi: -"+miktar+" TL| Kalan Borc: "+borc+" TL");
        System.out.println(miktar+" TL odendi. Kalan borc: "+borc+" TL");
    }

    @Override
    public void paraCek(double miktar){
        if(miktar<=0){
            System.out.println("Hata: Cekilecek miktar 0'dan buyuk olmalidir.");
            return;
        }

        if(borc+miktar>krediLimiti){
            System.out.println("Hata: Kredi Limitiniz yetersiz.");
            System.out.println("Kullanilabilir Bakiye: "+(krediLimiti-borc)+" TL");
            return;
        }
        borc+=miktar;
        islemKaydet("Kredi Kullanildi: +"+miktar+" TL| Toplam borc: "+borc+" TL");
        System.out.println(miktar+" TL kredi kullanildi. Toplam borc: "+borc+" TL");
    }

    @Override
    public void transferYap(Hesap hedefHesap, double miktar) {
        if (miktar <= 0) {
            System.out.println("Hata: Transfer miktari 0'dan buyuk olmalidir.");
            return;
        }
        if (borc + miktar > krediLimiti) {
            System.out.println("Hata: Kredi limitiniz yetersiz.");
            System.out.println("Kullanilabilir limit: " + (krediLimiti - borc) + " TL");
            return;
        }
        borc += miktar;
        hedefHesap.paraYatir(miktar);
        islemKaydet("Kredi ile transfer: +" + miktar + " TL borç -> " + hedefHesap.getHesapNo());
        System.out.println(miktar + " TL kredi ile transfer edildi -> Hesap: " + hedefHesap.getHesapNo());
    }

    @Override
    public void bakiyeGoster() {
        System.out.println("Hesap No        : " + hesapNo);
        System.out.println("Hesap Tipi      : " + hesapTipi);
        System.out.println("Kredi Limiti    : " + krediLimiti + " TL");
        System.out.println("Mevcut Borc     : " + borc + " TL");
        System.out.println("Kullanilabilir  : " + (krediLimiti - borc) + " TL");
    }

    public double getKrediLimiti() {
        return krediLimiti; 
    }
    public double getBorc(){
        return borc; 
    }

    
}
