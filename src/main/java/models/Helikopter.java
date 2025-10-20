package models;

public class Helikopter extends KendaraanUdara {
    private int jumlahBalingBaling;

    public Helikopter (int kapasitasOrang, String nama, int jumlahBalingBaling) {
        super(kapasitasOrang, nama);
        this.jumlahBalingBaling = jumlahBalingBaling;
    }

    @Override
    public String getDetails() {
        return "Helikopter " + getNama() + ", kapasitas orang: " + getKapasitasOrang() + ", Jumlah Baling-Baling: " + getJumlahBalingBaling();
    }

    public int getJumlahBalingBaling() {
        return this.jumlahBalingBaling;
    }
}
