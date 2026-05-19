/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class KaryawanDAOImpl implements KaryawanDAO{
    private Connection conn = Connector.getConnection();
    
    @Override
    public void insert(KaryawanModel k){
        String sql = "INSERT INTO evaluasi (nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status) VALUES (?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, k.getNama());
            ps.setString(2, k.getDivisi());
            ps.setInt(3, k.getNilai_target());
            ps.setInt(4, k.getNilai_disiplin());
            ps.setInt(5, k.getNilai_inovasi());
            ps.setFloat(6, k.getNilai_akhir());
            ps.setString(7, k.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error insert: " + e.getMessage());
        }
    }
    
    @Override
    public void update(KaryawanModel k) {
        String sql = "UPDATE evaluasi SET nama=?, divisi=?, nilai_target=?, nilai_disiplin=?, nilai_inovasi=?, nilai_akhir=?, status=? WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, k.getNama());
            ps.setString(2, k.getDivisi());
            ps.setInt(3, k.getNilai_target());
            ps.setInt(4, k.getNilai_disiplin());
            ps.setInt(5, k.getNilai_inovasi());
            ps.setFloat(6, k.getNilai_akhir());
            ps.setString(7, k.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Update: " + e.getMessage());
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM evaluasi WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Delete: " + e.getMessage());
        }
    }
    
    public List<KaryawanModel> getAll(){
        List<KaryawanModel> list = new ArrayList<>();
        String sql = "SELECT * FROM evaluasi";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                KaryawanModel k = new KaryawanModel();
                k.setId(rs.getInt("id"));
                k.setNama(rs.getString("nama"));
                k.setDivisi(rs.getString("divisi"));
                k.setNilai_target(rs.getInt("nilai_target"));
                k.setNilai_disiplin(rs.getInt("nilai_disiplin"));
                k.setNilai_inovasi(rs.getInt("nilai_inovasi"));
                k.setNilai_akhir(rs.getFloat("nilai_akhir"));
                k.setStatus(rs.getString("status"));
                list.add(k);
            }
        } catch (SQLException e) {
            System.out.println("Error GET ALL : " + e.getMessage());
        }
        return list;
    }
}
