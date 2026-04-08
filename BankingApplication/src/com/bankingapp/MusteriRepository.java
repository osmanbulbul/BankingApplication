package com.bankingapp;

import java.util.ArrayList;
import java.util.List;

public class MusteriRepository {
    private List<Musteri> musteriler;
    private int musteriSayaci;

    public MusteriRepository() {
        this.musteriler = new ArrayList<>();
        this.musteriSayaci = 1000;
    }

    public String musteriEkle(Musteri musteri){
        for(Musteri m : musteriler){
            if (m.getTcKimlikNo().equals(musteri.getTcKimlikNo())){
                System.out.println("Hata: Bu TC Kimlik No ile zaten bir musteri kayitli.");
                return null;
            }
        }
        musteriler.add(musteri);
        musteriSayaci++;
        return musteri.getMusteriID();
    }

    public Musteri tcIleGetir(String tcKimlikNo){
        for (Musteri m : musteriler){
            if (m.getTcKimlikNo().equals(tcKimlikNo)){
                return m;
            }
        }
        System.out.println("Hata: Bu TC Kimlik No ile musteri bulunamadi.");
        return null;
    }

    public Musteri idIleGetir(String musteriID){
        for (Musteri m : musteriler){
            if (m.getMusteriID().equals(musteriID)){
                return m;
            }
        }
        System.out.println("Hata: Bu musteri ID ile musteri bulunamadi.");
        return null;
    }

    public boolean girisKontrol(String tcKimlikNo,String sifre){
        Musteri musteri=tcIleGetir(tcKimlikNo);
        if(musteri!=null&& musteri.getSifre().equals(sifre)){
            return true;
        }
        return false;
    }

    public void tumMusterileriGoster(){
        if(musteriler.isEmpty()){
            System.out.println("Kayitli musteri bulunamadi.");
            return;
        }
        System.out.println("------------------- Tum Musteriler------------");
        System.out.println("╠═══════════╦══════════════════╦════════════╦═════════════════╣");
        System.out.println("║ MusteriID ║ Ad Soyad         ║ Hesap Sayi ║ Toplam Bakiye   ║");
        System.out.println("╠═══════════╬══════════════════╬════════════╬═════════════════╣");

        for(Musteri m: musteriler){
            double toplamBakiye=0;
            for(Hesap h:m.getHesaplar()){
                toplamBakiye+=h.getBakiye();
            }
            // String 9 karakter genisliginde sola hizali
            // string 16 karakter genisliginde sola hizali
            // int 10 karakter genisliginde sola hizali
            //ondalik sayi 13 karakter genisliginde 2 ondalik basamak.
            // - olunca sola hizalar. olmazsa saga hizalar.
            System.out.printf("║ %-9s ║ %-16s ║ %-10d ║ %-13.2f TL ║%n",
                    m.getMusteriID(),
                    m.getAd() + " " + m.getSoyad(),
                    m.getHesaplar().size(),
                    toplamBakiye);
        }
        System.out.println("Toplam Kayit: " + musteriler.size() + " musteri");
    }

    public List<MNusteri> getTumMusteriler(){
        return musteriler;
    }

    public int getMusteriSayaci(){
        return musteriSayaci;
    }


}
