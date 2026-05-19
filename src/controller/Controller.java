/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import View.Karyawan.MainView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.*;
//import View.Karyawan.ViewData;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class Controller {
    private MainView view;
    private KaryawanDAO dao;
    private int selectedId = -1;
    
    public Controller(MainView view){
        this.view = view;
        this.dao = new KaryawanDAOImpl();
        this.view.getBtnAdd().addActionListener(e -> addData());
        this.view.getBtnClear().addActionListener(e -> clearFields());
        this.view.getBtnUpdate().addActionListener(e -> updateData());
        this.view.getBtnDelete().addActionListener(e -> deleteData());
        this.view.getTable().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt){
                selectData();
            }
        });
        renderTable();
    }
    
    public void renderTable(){
        DefaultTableModel model = (DefaultTableModel) view.getTable().getModel();
        model.setRowCount(0);
        List<KaryawanModel> list = dao.getAll();
        for (KaryawanModel k : list){
            Object[] row = {
                k.getNama(), k.getDivisi(), k.getNilai_target(), k.getNilai_disiplin(), k.getNilai_inovasi(), k.getNilai_akhir(),k.getStatus()
            };
            model.addRow(row);
        }
    }
    
    public void addData(){
        try {
            String nama = view.getTfNama().getText();
            String divisi = view.getCbDivisi().getSelectedItem().toString();
            int nilai_target = Integer.parseInt(view.getTfTarget().getText());
            int nilai_disiplin = Integer.parseInt(view.getTfDisiplin().getText());
            int nilai_inovasi = Integer.parseInt(view.getTfInovasi().getText());
            KaryawanModel newKaryawan = new KaryawanModel(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi);
            dao.insert(newKaryawan);
            
            JOptionPane.showMessageDialog(view, "Kandidat berhasil ditambahkan");
            clearFields();
            renderTable();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Pastikan nilai berupa angka");
        }
    }
    
    public void updateData() {
        if (selectedId == -1){
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu");
            return;
        }
        try {
            String nama = view.getTfNama().getText();
            String divisi = view.getCbDivisi().getSelectedItem().toString();
            int nilai_target = Integer.parseInt(view.getTfTarget().getText());
            int nilai_disiplin = Integer.parseInt(view.getTfDisiplin().getText());
            int nilai_inovasi = Integer.parseInt(view.getTfInovasi().getText());
            KaryawanModel target = new KaryawanModel(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi);
            target.setId(selectedId);
            dao.update(target);
            JOptionPane.showMessageDialog(view, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Pastikan nilai berupa angka");
        }
    }
    
    public void deleteData(){
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(view, "Apakah kamu yakin ingin menghapus data ini ?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION){
            dao.delete(selectedId);
            JOptionPane.showMessageDialog(view, "data berhasil dihapus");
            clearFields();
            renderTable();
        }
    }
    
    public void selectData(){
        int row = view.getTable().getSelectedRow();
        if (row != -1){
            List<KaryawanModel> list = dao.getAll();
            KaryawanModel target = list.get(row);
            selectedId = target.getId();
            
            view.getTfNama().setText(target.getNama());
            view.getCbDivisi().setSelectedItem(target.getDivisi());
            view.getTfTarget().setText(String.valueOf(target.getNilai_target()));
            view.getTfDisiplin().setText(String.valueOf(target.getNilai_disiplin()));
            view.getTfInovasi().setText(String.valueOf(target.getNilai_inovasi()));
        }
    }
    
    public void clearFields(){
        view.getTfNama().setText("");
        view.getCbDivisi().setSelectedIndex(0);
        view.getTfTarget().setText("");
        view.getTfDisiplin().setText("");
        view.getTfInovasi().setText("");
        selectedId = -1;
    }
}
