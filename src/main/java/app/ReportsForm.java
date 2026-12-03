/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package app;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JFileChooser;
public class ReportsForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReportsForm.class.getName());

    /**
     * Creates new form ReportsForm
     */
    private final SaleRepository saleRepo;
private final PerfumeRepository perfumeRepo;
private DefaultTableModel tableModel;

public ReportsForm(Connect db) {

    this.saleRepo = new SaleRepository(db);
    this.perfumeRepo = new PerfumeRepository(db);

    initComponents();
    setLocationRelativeTo(null);

    tableModel = new DefaultTableModel() {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblReports.setModel(tableModel);

    generateReport();
}
private void generateReport() {

    tableModel.setRowCount(0);

    double total = 0;
    int count = 0;

    try {

        switch (cmbReportType.getSelectedIndex()) {

            case 0:

                tableModel.setColumnIdentifiers(new String[]{
                    "Код", "Дата", "Парфюм", "Марка",
                    "Количество", "Цена (€)",
                    "Общо (€)", "Плащане"
                });

                for (Sale sale : saleRepo.loadAll()) {

                    tableModel.addRow(sale.getProperties());

                    total += sale.getTotalPrice();
                }

                lblTotal.setText(String.format(
                        "Общ оборот: %.2f €", total));

                break;

            case 1:

                tableModel.setColumnIdentifiers(new String[]{
                    "Парфюм", "Марка",
                    "Продадени бройки", "Оборот (€)"
                });

                for (Object[] row : saleRepo.loadBestSellers()) {

                    tableModel.addRow(row);

                    total += (double) row[3];
                }

                lblTotal.setText(String.format(
                        "Общ оборот: %.2f €", total));

                break;

            case 2:

                tableModel.setColumnIdentifiers(new String[]{
                    "Код", "Парфюм", "Марка",
                    "Цена (€)", "Наличност"
                });

                for (Perfume p : perfumeRepo.loadAll()) {

                    if (p.getQuantity() > 0
                            && p.getQuantity() <= 5) {

                        tableModel.addRow(new Object[]{
                            p.getId(),
                            p.getName(),
                            p.getBrand(),
                            p.getPrice(),
                            p.getQuantity()
                        });

                        count++;
                    }
                }

                lblTotal.setText(
                        "Парфюми с ниска наличност: " + count);

                break;
        }

    } catch (SQLException ex) {

        tableModel.setRowCount(0);
        lblTotal.setText("Грешка при зареждане");

        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}
private void exportCsv() {

    if (tableModel.getRowCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "Няма данни за експортиране!");

        return;
    }

    JFileChooser chooser = new JFileChooser();

    chooser.setSelectedFile(new File("essenza-report.csv"));

    if (chooser.showSaveDialog(this)
            != JFileChooser.APPROVE_OPTION) {

        return;
    }

    File file = chooser.getSelectedFile();

    if (!file.getName().toLowerCase().endsWith(".csv")) {
        file = new File(file.getPath() + ".csv");
    }

    if (file.exists()) {

        int answer = JOptionPane.showConfirmDialog(this,
                "Файлът съществува. Да бъде ли заменен?",
                "Потвърждение",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
    }

    try (PrintWriter writer = new PrintWriter(file, "UTF-8")) {

        writer.print('\uFEFF');

        for (int col = 0;
                col < tableModel.getColumnCount(); col++) {

            if (col > 0) {
                writer.print(";");
            }

            writer.print(csvValue(
                    tableModel.getColumnName(col)));
        }

        writer.println();

        for (int row = 0;
                row < tableModel.getRowCount(); row++) {

            for (int col = 0;
                    col < tableModel.getColumnCount(); col++) {

                if (col > 0) {
                    writer.print(";");
                }

                writer.print(csvValue(
                        tableModel.getValueAt(row, col)));
            }

            writer.println();
        }

        if (writer.checkError()) {
            throw new IOException("Грешка при запис.");
        }

        JOptionPane.showMessageDialog(this,
                "Справката е експортирана успешно!");

    } catch (IOException ex) {

        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка при запис",
                JOptionPane.ERROR_MESSAGE);
    }
}

private String csvValue(Object value) {

    String text = value == null ? "" : value.toString();

    return "\"" + text.replace("\"", "\"\"") + "\"";
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlReports = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        cmbReportType = new javax.swing.JComboBox<>();
        btnGenerate = new javax.swing.JButton();
        btnExport = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReports = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ESSENZA - Справки");
        setPreferredSize(new java.awt.Dimension(900, 550));
        setResizable(false);

        pnlReports.setBackground(new java.awt.Color(245, 239, 230));

        lblTitle.setFont(new java.awt.Font("Serif", 1, 34)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(197, 165, 114));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("СПРАВКИ");

        lblSubtitle.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(128, 108, 96));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("E S S E N Z A");

        cmbReportType.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cmbReportType.setForeground(new java.awt.Color(28, 25, 27));
        cmbReportType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Всички продажби", "Най-продавани парфюми", "Ниска наличност" }));

        btnGenerate.setBackground(new java.awt.Color(28, 25, 27));
        btnGenerate.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnGenerate.setForeground(new java.awt.Color(197, 165, 114));
        btnGenerate.setText("Покажи справка");
        btnGenerate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGenerate.addActionListener(this::btnGenerateActionPerformed);

        btnExport.setBackground(new java.awt.Color(28, 25, 27));
        btnExport.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnExport.setForeground(new java.awt.Color(197, 165, 114));
        btnExport.setText("Експорт CSV");
        btnExport.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExport.addActionListener(this::btnExportActionPerformed);

        btnBack.setBackground(new java.awt.Color(28, 25, 27));
        btnBack.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(197, 165, 114));
        btnBack.setText("Назад");
        btnBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBack.addActionListener(this::btnBackActionPerformed);

        tblReports.setBackground(new java.awt.Color(28, 25, 27));
        tblReports.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        tblReports.setForeground(new java.awt.Color(197, 165, 114));
        tblReports.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblReports.setRowHeight(32);
        jScrollPane1.setViewportView(tblReports);

        lblTotal.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(128, 108, 96));
        lblTotal.setText("Общо: 0.00 €");

        javax.swing.GroupLayout pnlReportsLayout = new javax.swing.GroupLayout(pnlReports);
        pnlReports.setLayout(pnlReportsLayout);
        pnlReportsLayout.setHorizontalGroup(
            pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlReportsLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(340, 340, 340))
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlReportsLayout.createSequentialGroup()
                        .addComponent(btnExport, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlReportsLayout.createSequentialGroup()
                            .addComponent(cmbReportType, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnGenerate, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 766, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addComponent(lblTotal)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlReportsLayout.setVerticalGroup(
            pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbReportType, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerate, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExport, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                .addComponent(lblTotal)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlReports, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateActionPerformed
        generateReport();
    }//GEN-LAST:event_btnGenerateActionPerformed

    private void btnExportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportActionPerformed
       exportCsv();
    }//GEN-LAST:event_btnExportActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
       dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnExport;
    private javax.swing.JButton btnGenerate;
    private javax.swing.JComboBox<String> cmbReportType;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlReports;
    private javax.swing.JTable tblReports;
    // End of variables declaration//GEN-END:variables
}
