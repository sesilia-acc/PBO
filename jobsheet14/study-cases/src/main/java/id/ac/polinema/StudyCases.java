/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.ac.polinema;

import id.ac.polinema.ui.TambahPenghuniDialog;

public class StudyCases {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            TambahPenghuniDialog dialog = new TambahPenghuniDialog(new javax.swing.JFrame(), null);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }
}
