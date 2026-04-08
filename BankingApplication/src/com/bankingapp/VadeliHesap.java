package com.bankingapp;

import java.time.LocalDate;

public class VadeliHesap extends Hesap {
    
    private LocalDate vadeTarihi;
    private double faizOrani;

    public VadeliHesap(String hesapNo,String hesapSahibi,double baslangicBakiye, int vadeSuresiGun, double faizOrani){
        
        super(hesapNo,hesapSahibi,baslangicBakiye,"Vadeli Hesap");
        this.vadeTarihi=LocalDate.now().plusDays(vadeSuresiGun);
        this.faizOrani=faizOrani;
        islemKaydet("Vade Tarihi:"+vadeTarihi+" Faiz Orani: %"+faizOrani);
    }

    @Override
    public void paraYatir(double miktar){
        if(miktar<=0){
            System.out.println("Hata: Yatirilacak miktar 0'dan buyuk olmalidir.");
            return;
        }
        bakiye+=miktar;
        islemKaydet("Para Yatirildi: +"+miktar+" TL | Yeni bBakiye: "+bakiye+" TL");
        System.out.println(miktar+" TL yatirildi. Güncel bakiye: "+bakiye+" TL");
    }

    @Override
    public void paraCek(double miktar){
        if(LocalDate.now().isBefore(vadeTarihi)){
            System.out.println("Hata: Vade Tarihi dolmadan para cekemezsiniz. Vade Tarihi:"+vadeTarihi);
            System.out.println("Ërken cekim yapamazsin.");
            return;
        }

        if (miktar<=0){
            System.out.println("Hata: Cekilecek miktar 0'dan buyuk olmalidir.");
            return;
        }

        if (miktar>0){
            System.out.println("Hata: Yetersiz Bakiye. Mevcut Bakiye: "+bakiye+" TL");
            return;
        }
        bakiye-=miktar;
        islemKaydet("Para Cekildi: -"+miktar+" TL| Yeni Bakiye: "+bakiye+" TL");
        System.out.println(miktar + " TL cekildi. Güncel bakiye: " + bakiye + " TL");

    }

    @Override
    public void transferYap(Hesap hedefHesap, double miktar) {
        if (LocalDate.now().isBefore(vadeTarihi)) {
            System.out.println("Hata: Vadeli hesaptan vade dolmadan transfer yapilamaz.");
            System.out.println("Vade tarihi: " + vadeTarihi);
            return;
        }
        if (miktar <= 0) {
            System.out.println("Hata: Transfer miktari 0'dan buyuk olmalıdır.");
            return;
        }
        if (miktar > bakiye) {
            System.out.println("Hata: Yetersiz bakiye. Mevcut bakiye: " + bakiye + " TL");
            return;
        }
        bakiye -= miktar;
        hedefHesap.paraYatir(miktar);
        islemKaydet("Transfer gonderildi: -" + miktar + " TL -> " + hedefHesap.getHesapNo());
        System.out.println(miktar + " TL transfer edildi -> Hesap: " + hedefHesap.getHesapNo());
    }

    public void faizHesapla(){
        if(LocalDate.now().isBefore(vadeTarihi)){
            System.out.println("Vade henuz dolmadi. Vade Tarihi: "+vadeTarihi);
            return;
        }
        
        double faizMiktari=bakiye*(faizOrani/100);
        bakiye+=faizMiktari;
        islemKaydet("Faiz Eklendi: +"+ faizMiktari+" TL | Yeni Bakiye: "+bakiye+" TL");
        System.out.println("Faiz eklendi: " + faizMiktari + " TL. Yeni bakiye: " + bakiye + " TL");

    }
    

    @Override
    public void bakiyeGoster(){
        super.bakiyeGoster();
        System.out.println("Vade Tarihi: "+vadeTarihi);
        System.out.println("Faiz Orani: %"+faizOrani);
    }

    public LocalDate getVadeTarihi(){
        return vadeTarihi;
    }

    public double getFaizOrani(){
        return faizOrani;
    }

}
