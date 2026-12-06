/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;


public class DaftarKamarKode extends JFrame{
    private JTable kamarTable;
    private JLabel statusLabel;
    private JButton addButton;
    private JButton refreshButton;
    private JButton clearRoomButton;

    public DaftarKamarKode() {
        setTitle("SITEMAN-KOS - Daftar Kamar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"No. Kamar", "Penghuni", "Skema Sewa"}, 0
        );
        model.addRow(new Object[]{"Kamar 01", "Tanra", "Bulanan"});
        model.addRow(new Object[]{"Kamar 02", "Nala", "Tahunan"});
        model.addRow(new Object[]{"Kamar 03", "(Kosong)", "-"});

        kamarTable = new JTable(model);
        mainPanel.add(new JScrollPane(kamarTable), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(8, 0));
        statusLabel = new JLabel("Status: Menampilkan data awal");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        addButton = new JButton("Tambah");
        refreshButton = new JButton("Refresh");
        clearRoomButton = new JButton("Kosongkan");
        clearRoomButton.setEnabled(false);

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(clearRoomButton);

        bottomPanel.add(statusLabel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DaftarKamarKode().setVisible(true));
    }
}
