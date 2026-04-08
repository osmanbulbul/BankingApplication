package com.bankingapp;

import java.util.Scanner;

public class BankingApplication {

    private static BankaServisi bankaServisi = new BankaServisi();
    private static Scanner scanner = new Scanner(System.in);
    private static Musteri aktifMusteri = null;

    public static void main(String[] args) {

        System.out.println(" BANKING APPLICATION ");
        ornekVerilerYukle();

        boolean devam = true;
        while (devam) {
            if (aktifMusteri == null) {
                anaMenuGoster();
                int secim = scannerIntAl();
                switch (secim) {
                    case 1 -> musteriKayitEkrani();
                    case 2 -> girisEkrani();
                    case 3 -> bankaServisi.veritabaniGoster();
                    case 0 -> {
                        System.out.println("\nGule gule!");
                        devam = false;
                    }
                    default -> System.out.println("Geçersiz seçim!");
                }
            } else {
                musteriMenuGoster();
                int secim = scannerIntAl();
                switch (secim) {
                    case 1 -> bankaServisi.hesapOzetiGoster(aktifMusteri);
                    case 2 -> hesapAcEkrani();
                    case 3 -> paraYatirEkrani();
                    case 4 -> paraCekEkrani();
                    case 5 -> transferEkrani();
                    case 6 -> islemGecmisiEkrani();
                    case 7 -> bankaServisi.krediBasvurusuYap(aktifMusteri, krediLimitiAl());
                    case 8 -> bankaServisi.veritabaniGoster();
                    case 0 -> {
                        System.out.println("\n Cikis Yapildi.");
                        aktifMusteri = null;
                    }
                    default -> System.out.println("Gecersiz Secim ");
                }
            }
        }
        scanner.close();
    }

    // menuler

    static void anaMenuGoster() {

        System.out.println("--------ANA MENU---------");

        System.out.println("1 Musteri Kaydi");
        System.out.println("2 Giris Yap");
        System.out.println("3 Veritabanini Goruntule");
        System.out.println("0 Cikis");
        System.out.print("Seciminiz: ");
    }

    static void musteriMenuGoster() {
        System.out.println("\n-------------------------------------");
        System.out.println("║  Merhavba, " + aktifMusteri.getAd());
        System.out.println("1)Hesap Ozeti");
        System.out.println("2)Yeni Hesap Ac");
        System.out.println("3)Para Yatir");
        System.out.println("4)Para Cek");
        System.out.println("5)Transfer Yap");
        System.out.println("6)Islem Gecmisi");
        System.out.println("7) Kredi Basvurusu");
        System.out.println("8)Veritabanini Goruntule");
        System.out.println("0) Cikis");
        System.out.println("-------------------------------------");
        System.out.print("Seciminiz: ");
    }


    static void musteriKayitEkrani() {
        System.out.println("\n--- Musteri Kaydi ---");
        System.out.print("Ad           : ");
        String ad = scanner.nextLine();
        System.out.print("Soyad        : ");
        String soyad = scanner.nextLine();
        System.out.print("TC Kimlik No : ");
        String tcKimlikNo = scanner.nextLine();
        System.out.print("Sifre        : ");
        String sifre = scanner.nextLine();
        bankaServisi.musteriKaydet(ad, soyad, tcKimlikNo, sifre);
    }

    static void girisEkrani() {
        System.out.println("\n--- Giris Yap ---");
        System.out.print("TC Kimlik No : ");
        String tcKimlikNo = scanner.nextLine();
        System.out.print("Sifre        : ");
        String sifre = scanner.nextLine();
        aktifMusteri = bankaServisi.girisYap(tcKimlikNo, sifre);
    }

    static void hesapAcEkrani() {
        System.out.println("\n--- Yeni Hesap Aç ---");
        System.out.println("1)Vadesiz Hesap");
        System.out.println("2)Vadeli Hesap");
        System.out.println("3)Kredi Hesabi");
        System.out.print("Seciminiz: ");
        int secim = scannerIntAl();

        System.out.print("Baslangic Bakiyesi: ");
        double bakiye = scannerDoubleAl();

        switch (secim) {
            case 1 -> bankaServisi.vadesizHesapAc(aktifMusteri, bakiye);
            case 2 -> {
                System.out.print("Vade Suresi (gun): ");
                int vade = scannerIntAl();
                System.out.print("Faiz Orani (%): ");
                double faiz = scannerDoubleAl();
                bankaServisi.vadeliHesapAc(aktifMusteri, bakiye, vade, faiz);
            }
            case 3 -> bankaServisi.krediHesabiAc(aktifMusteri, bakiye);
            default -> System.out.println("Gecersiz Secim");
        }
    }

    static void paraYatirEkrani() {
        aktifMusteri.hesaplariGoster();
        System.out.print("Hesap No: ");
        String hesapNo = scanner.nextLine();
        Hesap hesap = aktifMusteri.hesapGetir(hesapNo);
        if (hesap == null) { System.out.println("Hesap bulunamadi"); return; }
        System.out.print("Miktar (TL): ");
        hesap.paraYatir(scannerDoubleAl());
    }

    static void paraCekEkrani() {
        aktifMusteri.hesaplariGoster();
        System.out.print("Hesap No: ");
        String hesapNo = scanner.nextLine();
        Hesap hesap = aktifMusteri.hesapGetir(hesapNo);
        if (hesap == null) { System.out.println("Hesap bulunamadi"); return; }
        System.out.print("Miktar (TL): ");
        hesap.paraCek(scannerDoubleAl());
    }

    static void transferEkrani() {
        aktifMusteri.hesaplariGoster();
        System.out.print("Gönderen Hesap No: ");
        String gondereHesapNo = scanner.nextLine();
        Hesap gondereHesap = aktifMusteri.hesapGetir(gondereHesapNo);
        if (gondereHesap == null) { System.out.println("Hesap bulunamadi"); return; }

        System.out.print("Alici Hesap No: ");
        String aliciHesapNo = scanner.nextLine();

        Hesap aliciHesap = aktifMusteri.hesapGetir(aliciHesapNo);
        if (aliciHesap == null) {
            //baska musterilerin hesaplarinda ara
            for (Musteri m : bankaServisi.getMusteriRepository().getTumMusteriler()) {
                aliciHesap = m.hesapGetir(aliciHesapNo);
                if (aliciHesap != null) break;
            }
        }
        if (aliciHesap == null) { System.out.println("Alici hesap bulunamadi"); return; }

        System.out.print("Miktar (TL): ");
        gondereHesap.transferYap(aliciHesap, scannerDoubleAl());
    }

    static void islemGecmisiEkrani() {
        aktifMusteri.hesaplariGoster();
        System.out.print("Hesap No: ");
        String hesapNo = scanner.nextLine();
        Hesap hesap = aktifMusteri.hesapGetir(hesapNo);
        if (hesap == null) { System.out.println("Hesap bulunamadi"); return; }
        hesap.islemGecmisiGoster();
    }

    static double krediLimitiAl() {
        System.out.print("\nTalep ettiginiz kredi limiti (TL): ");
        return scannerDoubleAl();
    }


    //ornek veriler
    static void ornekVerilerYukle() {
        System.out.println("\nOrnek veriler yukleniyor...");

        Musteri m1 = bankaServisi.musteriKaydet("Ali", "Yilmaz", "12345678901", "1234");
        bankaServisi.vadesizHesapAc(m1, 15000);
        bankaServisi.vadeliHesapAc(m1, 20000, 90, 12.5);

        Musteri m2 = bankaServisi.musteriKaydet("Ayse", "Kaya", "98765432109", "5678");
        bankaServisi.vadesizHesapAc(m2, 8000);

        System.out.println("\nOrnek veriler yuklendi. Sisteme giris yapabilirsiniz.");
    }


    static int scannerIntAl() {
        try {
            int sayi = Integer.parseInt(scanner.nextLine());
            return sayi;
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lutfen gecerli bir sayi girin.");
            return -1;
        }
    }

    static double scannerDoubleAl() {
        try {
            double sayi = Double.parseDouble(scanner.nextLine());
            return sayi;
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lutfen gecerli bir tutar girin.");
            return -1;
        }
    }
}