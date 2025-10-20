package models;

public class Truk extends KendaraanDarat implements Kargoable{
    public Truk (String nama, int jumlahRoda) {
        super(BahanBakar.DIESEL, 3, nama, jumlahRoda);
    }

    @Override
    public void loadKargo() {
        System.out.println("Loading kargo from truk " + getNama());
    }

    @Override
    public void unloadKargo() {
        System.out.println("Unloading kargo from truk " + getNama());
    }

    @Override
    public String getDetails() {
        return "Truk " + getNama() + ", kapasitas orang: " + getKapasitasOrang() + ", Jumlah Roda: " + getJumlahRoda();
    }
}
