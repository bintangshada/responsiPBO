/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;
import java.util.List;
/**
 *
 * @author Lab Informatika
 */
public interface KaryawanDAO {
    void insert(KaryawanModel karyawan);

    void update(KaryawanModel karyawan);

    void delete(int id);
    
    List<KaryawanModel> getAll();
}
