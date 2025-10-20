package views;

import controllers.KendaraanController;
import models.BahanBakar;
import models.Kendaraan;
import utils.CLIUtils;

public class KendaraanView {
    KendaraanController kendaraanController;

    public KendaraanView() {
        kendaraanController = new KendaraanController();
    }

    public void render() {
        this.printMenu();
        int menu = CLIUtils.getInt();
        while (menu != 0) {
            switch (menu) {
                case 1:
                    this.handleTambahKendaraan();
                    break;
                case 2:
                    this.handlePrintKendaraan();
                    break;
                case 3:
                    this.handleSortKendaraan();
                    break;
                case 0:
                    return;
            }
            this.printMenu();
            menu = CLIUtils.getInt();
        }
    }

    private void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Tambah kendaraan");
        System.out.println("2. Tampilkan semua kendaraan");
        System.out.println("3. Urutkan kendaraan berdasarkan kapasitas");
        System.out.println("0. Keluar");
    }

    private void handleTambahKendaraan() {
        System.out.println("Pilih kendaraan: \n1. Mobil\n2. Truk\n3. Helikopter\n4. Pesawat");
        int tipe = CLIUtils.getInt();
        CLIUtils.flush();
        String nama = CLIUtils.askForString("Masukkan nama kendaraan: ");
        switch (tipe) {
            case 1:
                int noBahanBakarMobil = CLIUtils.askForInt("Masukkan bahan bakar: \n1. Diesel\n2. Avtur\n3. Bensin");
                BahanBakar bahanBakarMobil = null;
                switch(noBahanBakarMobil) {
                    case 1:
                        bahanBakarMobil = BahanBakar.DIESEL;
                        break;
                    case 2:
                        bahanBakarMobil = BahanBakar.AVTUR;
                        break;
                    case 3:
                        bahanBakarMobil = BahanBakar.BENSIN;
                        break;
                }
                int kapasitasOrangMobil = CLIUtils.askForInt("Masukkan kapasitas orang: ");
                kendaraanController.addKendaraan(bahanBakarMobil, kapasitasOrangMobil, nama);
                break;
            case 2:
                int jumlahRodaTruk = CLIUtils.askForInt("Masukkan jumlah roda truk: ");
                kendaraanController.addKendaraan(nama, jumlahRodaTruk);
                break;
            case 3:
                int kapasitasOrangHelikopter = CLIUtils.askForInt("Masukkan kapasitas orang: ");
                CLIUtils.flush();
                int jumlahBalingBaling = CLIUtils.askForInt("Masukkan jumlah baling-baling: ");
                kendaraanController.addKendaraan(kapasitasOrangHelikopter, nama, jumlahBalingBaling);
                break;
            case 4:
                int kapasitasOrangPesawat = CLIUtils.askForInt("Masukkan kapasitas pesawat: ");
                CLIUtils.flush();
                int jumlahRodaPesawat = CLIUtils.askForInt("Masukkan jumlah roda: ");
                CLIUtils.flush();
                String isTempurString = CLIUtils.askForString("Apakah ini pesawat tempur: (y/n)");
                boolean isTempur = false;
                if(isTempurString.equalsIgnoreCase("y")) {
                    isTempur = true;
                }
                kendaraanController.addKendaraan(kapasitasOrangPesawat, nama, jumlahRodaPesawat, isTempur);
                break;
        }
    }

    private void handlePrintKendaraan() {
        for(Kendaraan currentKendaraan : kendaraanController.getAllKendaraan()) {
            System.out.println(currentKendaraan.getDetails());
        }
    }

    private void handleSortKendaraan() {
        kendaraanController.sortKendaraan();
    }
}
