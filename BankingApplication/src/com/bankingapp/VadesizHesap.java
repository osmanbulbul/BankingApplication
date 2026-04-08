package com.bankingapp;

public class VadesizHesap extends Hesap{
    public VadesizHesap(String hesapNo,String hesapSahibi,double baslangicBakiye){
        super(hesapNo,hesapSahibi,baslangicBakiye,"Vadesiz Hesap");

    }

    @Override
    public void paraYatir(double miktar){
        if (miktar<=0){
            System.out.println("Hata: Yatirilacak Miktar 0'dan buyuk olmaldiir.");
            return;
        }
        bakiye+=miktar;
        islemKaydet("Para Yatirildi: +" +miktar+ " TL|Yeni Bakiye: "+bakiye+" TL");
        System.out.println(miktar + " TL yatırıldı. Güncel bakiye: " + bakiye + " TL");
    }

    @Override
    public void paraCek(double miktar){
        if (miktar<=0){
            System.out.println("Hata: Cekilecek Miktar 0'dan buyuk olmaldiir.");
            return;
        }

        if (miktar>bakiye){
            System.out.println("Hata: Yetersiz Bakiye. Mevcut Bakiye: "+bakiye+" TL");
            return;
        }
        bakiye-=miktar;
        islemKaydet("Para çekildi: -" + miktar + " TL | Yeni bakiye: " + bakiye + " TL");
        System.out.println(miktar + " TL çekildi. Güncel bakiye: " + bakiye + " TL");

    }

    @Override 
    public void transferYap(Hesap hedefHesap,double miktar){
        if(miktar<=0){
            System.out.println("Hata:Transfer Miktari 0'dan buyuk olmalidir.");
            return;
        }

        if(miktar>bakiye){
            System.out.println("Hata: Yetersiz Bakiye.Mevcutt Bakiye: "+bakiye+" TL");
            return;
        }
        bakiye-=miktar;
        hedefHesap.paraYatir(miktar);
        islemKaydet("Transfer Gonderildi: -"+miktar+" TL-->"+hedefHesap.getHesapNo());
        System.out.println(miktar+" TL transfer edildi --> Hesap: "+hedefHesap.getHesapNo());
        
    }
    
}
