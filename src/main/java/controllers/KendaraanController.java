package controllers;

import models.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KendaraanController {
    private List<Kendaraan> listKendaraan;

    public List<Kendaraan> getAllKendaraan() {
        return listKendaraan;
    }

    public void sortKendaraan() {
        listKendaraan.sort(new Object3DComparator(true));
    }

    class Object3DComparator implements Comparator<Kendaraan> {
        boolean isAscending;

        public Object3DComparator() {
            this(true);
        }

        public Object3DComparator(boolean isAscending) {
            this.isAscending = isAscending;
        }

        @Override
        public int compare(Kendaraan k1, Kendaraan k2) {
            boolean isO1LargerThanO2 = k1.getKapasitasOrang() > k2.getKapasitasOrang();
            if (isAscending != isO1LargerThanO2) {
                return -1;
            }
            return 1;
        }
    }

    public KendaraanController() {
        listKendaraan = new ArrayList<>();
    }

    //add mobil
    public void addKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama) {
        listKendaraan.add(new Mobil(bahanBakar, kapasitasOrang, nama));
    }

    //add truk
    public void addKendaraan(String nama, int jumlahRoda) {
        listKendaraan.add(new Truk(nama, jumlahRoda));
    }

    //add helikopter
    public void addKendaraan(int kapasitasOrang, String nama, int jumlahBalingBaling) {
        listKendaraan.add(new Helikopter(kapasitasOrang, nama, jumlahBalingBaling));
    }

    //add pesawat
    public void addKendaraan(int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        listKendaraan.add(new Pesawat(kapasitasOrang, nama, jumlahRoda, isPesawatTempur));
    }
}
