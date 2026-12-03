/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package app;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
/**
 *
 * @author Veronica
 */
public class PerfumesForm extends javax.swing.JFrame {
    
    private final Connect db;
    private final PerfumeRepository perfumeRepo;

private List<Perfume> items = new ArrayList<>();

private DefaultTableModel tableModel;

private static final String[] COLUMNS = {
    "Код",
    "Име",
    "Марка",
    "Пол",
    "Концентрация",
    "Ароматно семейство",
    "Милилитри",
    "Цена (€)",
    "Наличност"
};

    public PerfumesForm(Connect db) {
    this.db = db;
    perfumeRepo = new PerfumeRepository(db);

    initComponents();
    setLocationRelativeTo(null);

    tableModel = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblPerfumes.setModel(tableModel);

   loadFromDb();
fillBrands();

tblPerfumes.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) {
        showPerfumePhoto();
    }
});
}
private void loadFromDb() {
    try {
        items = perfumeRepo.loadAll();
        refreshTable();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

private void refreshTable() {
    tableModel.setRowCount(0);

    for (Perfume perfume : items) {
        tableModel.addRow(perfume.getProperties());
    }

    lblCount.setText("Показани: " + items.size());
}
private void showPerfumePhoto() {

    int row = tblPerfumes.getSelectedRow();

    lblPhoto.setIcon(null);

    if (row == -1) {
        lblPhoto.setText("Няма избран парфюм");
        return;
    }

    int modelRow = tblPerfumes.convertRowIndexToModel(row);

    Perfume p = items.get(modelRow);

    String path = p.getImagePath();

    if (path == null || path.isBlank()) {
        lblPhoto.setText("Няма снимка");
        return;
    }

    URL url = getClass().getResource(path);

    if (url == null) {
        lblPhoto.setText("Липсва снимка");
        return;
    }

    lblPhoto.setText("");

    ImageIcon icon = new ImageIcon(url);

    Image image = icon.getImage().getScaledInstance(
            170, 170, Image.SCALE_SMOOTH);

    lblPhoto.setIcon(new ImageIcon(image));
}
private void deleteSelected() {

    int row = tblPerfumes.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Изберете парфюм за изтриване!");
        return;
    }

    int modelRow = tblPerfumes.convertRowIndexToModel(row);

    Perfume p = items.get(modelRow);

    int answer = JOptionPane.showConfirmDialog(
            this,
            "Сигурни ли сте, че искате да изтриете "
                    + p.getName() + "?",
            "Потвърждение",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (answer != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        if (perfumeRepo.delete(p.getId()) == 0) {
            JOptionPane.showMessageDialog(this,
                    "Парфюмът не е намерен в базата!");
            return;
        }

        reloadCatalog();

        JOptionPane.showMessageDialog(this,
                "Парфюмът е изтрит успешно!");

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}
public void reloadCatalog() {
    txtSearch.setText("");
    fillBrands();
    cmbBrand.setSelectedIndex(0);
    loadFromDb();
}
private void fillBrands() {
    cmbBrand.removeAllItems();
    cmbBrand.addItem("Всички марки");

    try {
        for (String brand : perfumeRepo.loadBrands()) {
            cmbBrand.addItem(brand);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}

private String selectedBrand() {
    if (cmbBrand.getSelectedIndex() <= 0) {
        return null;
    }

    return (String) cmbBrand.getSelectedItem();
}

private void applyFilter() {
    try {
        items = perfumeRepo.search(
                selectedBrand(),
                txtSearch.getText().trim()
        );

        refreshTable();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}

public void openAddPerfume() {
    new AddPerfumeForm(db, this).setVisible(true);
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCatalog = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        cmbBrand = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPerfumes = new javax.swing.JTable();
        lblCount = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        lblPhoto = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ESSENZA - Каталог");
        setFocusCycleRoot(false);

        pnlCatalog.setForeground(new java.awt.Color(245, 239, 230));
        pnlCatalog.setPreferredSize(new java.awt.Dimension(1100, 650));

        lblTitle.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(197, 165, 114));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("КАТАЛОГ НА ПАРФЮМИТЕ");

        lblSearch.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblSearch.setForeground(new java.awt.Color(28, 25, 27));
        lblSearch.setText("Търсене:");

        txtSearch.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(28, 25, 27));
        txtSearch.setToolTipText("");
        txtSearch.setPreferredSize(new java.awt.Dimension(260, 38));
        txtSearch.addActionListener(this::txtSearchActionPerformed);

        btnSearch.setBackground(new java.awt.Color(28, 25, 27));
        btnSearch.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(197, 165, 114));
        btnSearch.setText("Търси");
        btnSearch.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSearch.setFocusPainted(false);
        btnSearch.setPreferredSize(new java.awt.Dimension(110, 38));
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnAdd.setBackground(new java.awt.Color(28, 25, 27));
        btnAdd.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(197, 165, 114));
        btnAdd.setText("Добави");
        btnAdd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAdd.setFocusPainted(false);
        btnAdd.setPreferredSize(new java.awt.Dimension(110, 38));
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnEdit.setBackground(new java.awt.Color(28, 25, 27));
        btnEdit.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnEdit.setForeground(new java.awt.Color(197, 165, 114));
        btnEdit.setText("Редактирай");
        btnEdit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEdit.setFocusPainted(false);
        btnEdit.setPreferredSize(new java.awt.Dimension(110, 38));
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnBack.setBackground(new java.awt.Color(28, 25, 27));
        btnBack.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(197, 165, 114));
        btnBack.setText("Назад");
        btnBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBack.setFocusPainted(false);
        btnBack.setPreferredSize(new java.awt.Dimension(110, 38));
        btnBack.addActionListener(this::btnBackActionPerformed);

        btnClear.setBackground(new java.awt.Color(28, 25, 27));
        btnClear.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnClear.setForeground(new java.awt.Color(197, 165, 114));
        btnClear.setText("Изчисти филтрите");
        btnClear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnClear.setFocusPainted(false);
        btnClear.setPreferredSize(new java.awt.Dimension(110, 38));
        btnClear.addActionListener(this::btnClearActionPerformed);

        cmbBrand.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cmbBrand.setForeground(new java.awt.Color(28, 25, 27));
        cmbBrand.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbBrand.setPreferredSize(new java.awt.Dimension(200, 38));
        cmbBrand.addActionListener(this::cmbBrandActionPerformed);

        tblPerfumes.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        tblPerfumes.setForeground(new java.awt.Color(28, 25, 27));
        tblPerfumes.setModel(new javax.swing.table.DefaultTableModel(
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
        tblPerfumes.setGridColor(new java.awt.Color(225, 215, 200));
        tblPerfumes.setRowHeight(32);
        tblPerfumes.setSelectionBackground(new java.awt.Color(197, 165, 114));
        tblPerfumes.setSelectionForeground(new java.awt.Color(28, 25, 27));
        tblPerfumes.setShowHorizontalLines(true);
        tblPerfumes.setShowVerticalLines(true);
        jScrollPane1.setViewportView(tblPerfumes);

        lblCount.setText("Показани: 0");

        btnDelete.setBackground(new java.awt.Color(28, 25, 27));
        btnDelete.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(197, 165, 114));
        btnDelete.setText("Изтрий");
        btnDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDelete.setFocusPainted(false);
        btnDelete.setPreferredSize(new java.awt.Dimension(110, 38));
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        lblPhoto.setBackground(new java.awt.Color(128, 108, 96));
        lblPhoto.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblPhoto.setForeground(new java.awt.Color(245, 239, 230));
        lblPhoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPhoto.setText("Няма избран парфюм");
        lblPhoto.setToolTipText("");
        lblPhoto.setOpaque(true);

        javax.swing.GroupLayout pnlCatalogLayout = new javax.swing.GroupLayout(pnlCatalog);
        pnlCatalog.setLayout(pnlCatalogLayout);
        pnlCatalogLayout.setHorizontalGroup(
            pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCatalogLayout.createSequentialGroup()
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCatalogLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlCatalogLayout.createSequentialGroup()
                                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlCatalogLayout.createSequentialGroup()
                                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCatalogLayout.createSequentialGroup()
                                        .addComponent(lblSearch)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 623, Short.MAX_VALUE))
                                .addGap(39, 39, 39)))
                        .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblPhoto, javax.swing.GroupLayout.DEFAULT_SIZE, 195, Short.MAX_VALUE)
                            .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnlCatalogLayout.createSequentialGroup()
                        .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlCatalogLayout.createSequentialGroup()
                                .addGap(143, 143, 143)
                                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCatalogLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lblCount)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlCatalogLayout.setVerticalGroup(
            pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCatalogLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCatalogLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblSearch))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCatalogLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                .addComponent(lblCount)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCatalog, javax.swing.GroupLayout.PREFERRED_SIZE, 885, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 36, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlCatalog, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        new AddPerfumeForm(db, this).setVisible(true);
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        applyFilter();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void cmbBrandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbBrandActionPerformed
        applyFilter();
    }//GEN-LAST:event_cmbBrandActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        applyFilter();
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtSearch.setText("");
cmbBrand.setSelectedIndex(0);
applyFilter();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
       deleteSelected();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int row = tblPerfumes.getSelectedRow();

if (row == -1) {
    JOptionPane.showMessageDialog(this,
        "Изберете парфюм за редактиране!");
    return;
}

int modelRow = tblPerfumes.convertRowIndexToModel(row);

Perfume p = items.get(modelRow);

new EditPerfumeForm(db, this, p).setVisible(true);
    }//GEN-LAST:event_btnEditActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbBrand;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlCatalog;
    private javax.swing.JTable tblPerfumes;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}