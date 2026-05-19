/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class KaryawanModel {

    public int getNilai_inovasi() {
        return nilai_inovasi;
    }

    public void setNilai_inovasi(int nilai_inovasi) {
        this.nilai_inovasi = nilai_inovasi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public int getNilai_target() {
        return nilai_target;
    }

    public void setNilai_target(int nilai_target) {
        this.nilai_target = nilai_target;
    }

    public int getNilai_disiplin() {
        return nilai_disiplin;
    }

    public void setNilai_disiplin(int nilai_disiplin) {
        this.nilai_disiplin = nilai_disiplin;
    }

    public float getNilai_akhir() {
        return nilai_akhir;
    }

    public void setNilai_akhir(float nilai_akhir) {
        this.nilai_akhir = nilai_akhir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    private int id;
    private String nama;
    private String divisi;
    private int nilai_target;
    private int nilai_disiplin;
    private int nilai_inovasi;
    private float nilai_akhir;
    private String status;

    public KaryawanModel() {}
    
    public KaryawanModel(String nama, String divisi, int nilai_target, int nilai_disiplin, int nilai_inovasi){
        this.nama = nama;
        this.divisi = divisi;
        this.nilai_target = nilai_target;
        this.nilai_disiplin = nilai_disiplin;
        this.nilai_inovasi = nilai_inovasi;
        
        this.nilai_akhir = (nilai_target*(50/100)) + (nilai_disiplin * (30 / 100)) + (nilai_inovasi * (20 / 100));
        
        if ("teknis".equals(this.divisi)){
            if (this.nilai_akhir >= 80){
                this.status = "PROMOSI";
            } else {
                this.status = "TETAP";
            }
        } else {
            if (this.nilai_akhir >= 85) {
                this.status = "PROMOSI";
            } else {
                this.status = "TETAP";
            }
        }
    }
    
}
