/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

/**
 *
 * @author USer
 */

/**
 * Titik awal aplikasi. Perbedaan dengan Pertemuan 10 hanya baris pembuatan DAO
 * (BukuDaoMemori diganti BukuDaoJdbc) dan keterangan MySQL pada judul jendela,
 * sedangkan view dan controller tetap sama.
 */
public class AplikasiBuku {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
//            BukuDao dao = new BukuDaoJdbc();
            BukuDao dao = BukuDaoMemori.denganContoh();
            JendelaBuku jendela = new JendelaBuku("SiPerpus: Data Buku (MySQL)");
            new BukuController(dao, jendela.getBukuPanel());
            jendela.setVisible(true);
        });
    }
}
