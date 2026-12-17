/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROJECTAKHIR;

/**
 *
 * @author LENOVO
 */
public class MaintenanceRecord{
    private String idPemeliharaan;
    private String kodeAlat;
    private String namaAlat;
    private String tanggal;
    private String jenis;
    private String keterangan;
    
    public MaintenanceRecord(String idPemeliharaan,String kodeAlat,String namaAlat,String tanggal,String jenis, String keterangan){
        this.idPemeliharaan=idPemeliharaan;
        this.kodeAlat = kodeAlat;
        this.namaAlat = namaAlat;
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.keterangan = keterangan;
        
    }

    public String getIdPemeliharaan() {
        return idPemeliharaan;
    }

    public String getKodeAlat() {
        return kodeAlat;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getJenis() {
        return jenis;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
