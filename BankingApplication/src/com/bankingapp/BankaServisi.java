package com.bankingapp;

public class BankaServisi {
    
    private MusteriRepository musteriRepository;
    private int hesapSayaci;

    public BankaServisi(){
        this.musteriRepository=new MusteriRepository();
        this.hesapSayaci=1000;
    }

    //Musteri islemleri.

    public Musteri musteriKaydet(String ad, String soyad, String tcKimlikNo, String sifre) {
        String musteriId = "M" + (musteriRepository.getMusteriSayaci() + 1);
        Musteri yeniMusteri = new Musteri(musteriId, ad, soyad, tcKimlikNo, sifre);
        String sonuc = musteriRepository.musteriEkle(yeniMusteri);
        if (sonuc != null) {
            System.out.println("\nKayıt başarılı!");
            System.out.println("Müşteri ID : " + musteriId);
            System.out.println("Ad Soyad   : " + ad + " " + soyad);
            System.out.println("TC Kimlik  : " + tcKimlikNo);
            return yeniMusteri;
        }
        return null;
    }

    public Musteri girisYap(String tcKimlikNo, String sifre) {
        if (musteriRepository.girisKontrol(tcKimlikNo, sifre)) {
            Musteri musteri = musteriRepository.tcIleGetir(tcKimlikNo);
            System.out.println("\nGiriş başarılı! Hoş geldiniz, " + musteri.getAd() + " " + musteri.getSoyad());
            return musteri;
        }
        System.out.println("\nHata: TC Kimlik No veya şifre hatali.");
        return null;
    }

    // hesap islemleri

    public VadesizHesap vadesizHesapAc(Musteri musteri,double baslangicBakiye){
        String hesapNo="VD"+(++hesapSayaci);
        VadesizHesap hesap=new VadesizHesap(hesapNo,musteri.getAd()+" "+musteri.getSoyad(),baslangicBakiye);
        musteri.hesapEkle(hesap);
        return hesap;
    }

    public VadeliHesap vadeliHesapAc(Musteri musteri, double baslangicBakiye, int vadeSuresiGun, double faizOrani) {
        String hesapNo = "VL" + (++hesapSayaci);
        VadeliHesap hesap = new VadeliHesap(hesapNo, musteri.getAd() + " " + musteri.getSoyad(), baslangicBakiye, vadeSuresiGun, faizOrani);
        musteri.hesapEkle(hesap);
        return hesap;
    }

    public KrediHesabi krediHesabiAc(Musteri musteri, double krediLimiti) {
        String hesapNo = "KR" + (++hesapSayaci);
        KrediHesabi hesap = new KrediHesabi(hesapNo, musteri.getAd() + " " + musteri.getSoyad(), krediLimiti);
        musteri.hesapEkle(hesap);
        return hesap;
    }

    //kredi basvurusus

    public void krediBasvurusuYap(Musteri musteri, double talepEdilenLimit) {
        System.out.println("\n--- Kredi Basvurusu Degerlendiriliyor ---");

        int skor = 0;
        double toplamBakiye = 0;

        for (Hesap h : musteri.getHesaplar()) {
            toplamBakiye += h.getBakiye();
        }

        // skor hesapplmasi
        if (toplamBakiye >= 50000) skor += 40;
        else if (toplamBakiye >= 20000) skor += 25;
        else if (toplamBakiye >= 5000) skor += 10;

        if (musteri.getHesaplar().size() >= 2) skor += 30;
        else if (musteri.getHesaplar().size() == 1) skor += 15;

        if (talepEdilenLimit <= 10000) skor += 30;
        else if (talepEdilenLimit <= 50000) skor += 15;

        System.out.println("Toplam Bakiye : " + toplamBakiye + " TL");
        System.out.println("Hesap Sayisi  : " + musteri.getHesaplar().size());
        System.out.println("Kredi Skoru   : " + skor + " / 100");

        if (skor >= 60) {
            System.out.println("Sonuc: ONAYLANDI ");
            System.out.println("Onaylanan limit: " + talepEdilenLimit + " TL");
            krediHesabiAc(musteri, talepEdilenLimit);
        } else if (skor >= 40) {
            double onaylananLimit = talepEdilenLimit / 2;
            System.out.println("Sonuc: KISMI ONAY ");
            System.out.println("Onaylanan limit: " + onaylananLimit + " TL (talep edilenin yarisi)");
            krediHesabiAc(musteri, onaylananLimit);
        } else {
            System.out.println("Sonuc: REDDEDILDI ✗");
            System.out.println("Kredi skorunuz yetersiz. Lutfen bakiyenizi artiriniz.");
        }
    }


    // ozeti gosyterme 
    public void hesapOzetiGoster(Musteri musteri) {
        System.out.println("-----------------HESAP OZETI---------------");

        System.out.println("Musteri    : " + musteri.getAd() + " " + musteri.getSoyad());
        System.out.println("Musteri ID : " + musteri.getMusteriID());
        System.out.println("TC Kimlik  : " + musteri.getTcKimlikNo());
        System.out.println("----------------------------------------");
        for (Hesap h : musteri.getHesaplar()) {
            h.bakiyeGoster();
            System.out.println("----------------------------------------");
        }
    }

    public void veritabaniGoster(){
        musteriRepository.tumMusterileriGoster();
    }

    public MusteriRepository getMusteriRepository(){ 
        return musteriRepository;
    }
}
