package models;

public class Pesawat extends KendaraanUdara implements Kargoable{
    private boolean isPesawatTempur;
    private int jumlahRoda;

    public Pesawat (int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        super(kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
        this.isPesawatTempur = isPesawatTempur;
    }

    @Override
    public void loadKargo() {
        System.out.println("Loading kargo from pesawat " + getNama());
    }

    @Override
    public void unloadKargo() {
        System.out.println("Unloading kargo from pesawat " + getNama());
    }

    @Override
    public String getDetails() {
        return "Pesawat " + getNama() + ", kapasitas orang: " + getKapasitasOrang() + ", Jumlah Roda: " + getJumlahRoda();
    }

    public int getJumlahRoda() {
        return this.jumlahRoda;
    }
}
