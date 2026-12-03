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
/**
 *
 * @author Veronica
 */
public class StockForm extends javax.swing.JFrame {
    
   private final PerfumeRepository perfumeRepo;

private List<Perfume> items = new ArrayList<>();

private DefaultTableModel tableModel;

private static final String[] COLUMNS = {
    "Код",
    "Парфюм",
    "Марка",
    "Цена (€)",
    "Наличност",
    "Статус"
};
private void loadStock() {
    try {
        items = perfumeRepo.loadAll();

        refreshTable();
        calculateStatistics();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

private String getStockStatus(int quantity) {
    if (quantity == 0) {
        return "Изчерпан";
    }

    if (quantity <= 5) {
        return "Ниска наличност";
    }

    return "В наличност";
}

private void refreshTable() {
    tableModel.setRowCount(0);

    int filter = cmbFilter.getSelectedIndex();

    for (Perfume p : items) {
        int quantity = p.getQuantity();

        if (filter == 1 && quantity <= 5) {
            continue;
        }

        if (filter == 2 && (quantity == 0 || quantity > 5)) {
            continue;
        }

        if (filter == 3 && quantity != 0) {
            continue;
        }

        tableModel.addRow(new Object[]{
            p.getId(),
            p.getName(),
            p.getBrand(),
            p.getPrice(),
            p.getQuantity(),
            getStockStatus(quantity)
        });
    }

    lblCount.setText("Показани: " + tableModel.getRowCount());
}

private void calculateStatistics() {
    int totalQuantity = 0;
    double totalValue = 0;
    int lowCount = 0;

    for (Perfume p : items) {
        totalQuantity += p.getQuantity();

        totalValue += p.getPrice() * p.getQuantity();

        if (p.getQuantity() > 0 && p.getQuantity() <= 5) {
            lowCount++;
        }
    }

    lblTotalQuantity.setText(String.valueOf(totalQuantity));

    lblTotalValue.setText(
            String.format("%.2f €", totalValue)
    );

    lblTotalQuantity1.setText(String.valueOf(lowCount));
}
private Perfume getSelectedPerfume() {
    int row = tblStock.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Изберете парфюм от таблицата!"
        );
        return null;
    }

    int modelRow = tblStock.convertRowIndexToModel(row);
    int id = (int) tableModel.getValueAt(modelRow, 0);

    for (Perfume p : items) {
        if (p.getId() == id) {
            return p;
        }
    }

    return null;
}

private void changeQuantity(boolean increase) {
    Perfume p = getSelectedPerfume();

    if (p == null) {
        return;
    }

    String input = JOptionPane.showInputDialog(
            this,
            "Въведете количество за " + p.getName() + ":"
    );

    if (input == null) {
        return;
    }

    int quantity;

    try {
        quantity = Integer.parseInt(input.trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Въведете валидно цяло число!"
        );
        return;
    }

    if (quantity <= 0) {
        JOptionPane.showMessageDialog(
                this,
                "Количеството трябва да бъде положително!"
        );
        return;
    }

    long newQuantity;

    if (increase) {
        newQuantity = (long) p.getQuantity() + quantity;
    } else {
        newQuantity = (long) p.getQuantity() - quantity;
    }

    if (newQuantity < 0) {
        JOptionPane.showMessageDialog(
                this,
                "Няма достатъчна наличност!"
        );
        return;
    }

    if (newQuantity > Integer.MAX_VALUE) {
        JOptionPane.showMessageDialog(
                this,
                "Количеството е прекалено голямо!"
        );
        return;
    }

    try {
        if (perfumeRepo.updateQuantity(
                p.getId(), (int) newQuantity) == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Парфюмът не е намерен!"
            );
            loadStock();
            return;
        }

        loadStock();

        JOptionPane.showMessageDialog(
                this,
                "Наличността е обновена успешно!"
        );

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
public StockForm(Connect db) {
    this.perfumeRepo = new PerfumeRepository(db);

    initComponents();
    setLocationRelativeTo(null);

    tableModel = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblStock.setModel(tableModel);

    loadStock();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlStock = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        btnRestock = new javax.swing.JButton();
        btnDecrease = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStock = new javax.swing.JTable();
        lblFilter = new javax.swing.JLabel();
        btnRefresh = new javax.swing.JButton();
        lblCount = new javax.swing.JLabel();
        pnlTotal = new javax.swing.JPanel();
        lblTotalTitle = new javax.swing.JLabel();
        lblTotalQuantity = new javax.swing.JLabel();
        cmbFilter = new javax.swing.JComboBox<>();
        pnlTotal2 = new javax.swing.JPanel();
        lblValueTitle = new javax.swing.JLabel();
        lblTotalValue = new javax.swing.JLabel();
        pnlTotal1 = new javax.swing.JPanel();
        lblLowTitle = new javax.swing.JLabel();
        lblTotalQuantity1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ESSENZA - Наличности");
        setPreferredSize(new java.awt.Dimension(1100, 650));

        pnlStock.setBackground(new java.awt.Color(245, 239, 230));

        lblTitle.setBackground(new java.awt.Color(197, 165, 114));
        lblTitle.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        lblTitle.setText("УПРАВЛЕНИЕ НА НАЛИЧНОСТИТЕ");

        lblSubtitle.setFont(new java.awt.Font("Serif", 0, 24)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(128, 108, 96));
        lblSubtitle.setText("E S S E N Z A");

        btnRestock.setBackground(new java.awt.Color(28, 25, 27));
        btnRestock.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnRestock.setForeground(new java.awt.Color(197, 165, 114));
        btnRestock.setText("Зареди количество");
        btnRestock.addActionListener(this::btnRestockActionPerformed);

        btnDecrease.setBackground(new java.awt.Color(28, 25, 27));
        btnDecrease.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnDecrease.setForeground(new java.awt.Color(197, 165, 114));
        btnDecrease.setText("Намали количество");
        btnDecrease.addActionListener(this::btnDecreaseActionPerformed);

        btnBack.setBackground(new java.awt.Color(28, 25, 27));
        btnBack.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(197, 165, 114));
        btnBack.setText("Назад");
        btnBack.addActionListener(this::btnBackActionPerformed);

        tblStock.setBackground(new java.awt.Color(28, 25, 27));
        tblStock.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        tblStock.setForeground(new java.awt.Color(197, 165, 114));
        tblStock.setModel(new javax.swing.table.DefaultTableModel(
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
        tblStock.setRowHeight(32);
        jScrollPane1.setViewportView(tblStock);

        lblFilter.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblFilter.setText("Филтър:");

        btnRefresh.setBackground(new java.awt.Color(28, 25, 27));
        btnRefresh.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(197, 165, 114));
        btnRefresh.setText("Обнови");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        lblCount.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lblCount.setText("Показани: 0");

        pnlTotal.setBackground(new java.awt.Color(28, 25, 27));

        lblTotalTitle.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblTotalTitle.setForeground(new java.awt.Color(245, 239, 230));
        lblTotalTitle.setText("Общо налични бройки");

        lblTotalQuantity.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        lblTotalQuantity.setForeground(new java.awt.Color(197, 165, 114));
        lblTotalQuantity.setText("0");

        javax.swing.GroupLayout pnlTotalLayout = new javax.swing.GroupLayout(pnlTotal);
        pnlTotal.setLayout(pnlTotalLayout);
        pnlTotalLayout.setHorizontalGroup(
            pnlTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotalLayout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addComponent(lblTotalTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
            .addGroup(pnlTotalLayout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(lblTotalQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTotalLayout.setVerticalGroup(
            pnlTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotalLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTotalTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalQuantity)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        cmbFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Всички парфюми", "В наличност", "Ниска наличност", "Изчерпани" }));
        cmbFilter.addActionListener(this::cmbFilterActionPerformed);

        pnlTotal2.setBackground(new java.awt.Color(28, 25, 27));

        lblValueTitle.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblValueTitle.setForeground(new java.awt.Color(245, 239, 230));
        lblValueTitle.setText("Стойност на стоката");

        lblTotalValue.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        lblTotalValue.setForeground(new java.awt.Color(197, 165, 114));
        lblTotalValue.setText("0.00 €");

        javax.swing.GroupLayout pnlTotal2Layout = new javax.swing.GroupLayout(pnlTotal2);
        pnlTotal2.setLayout(pnlTotal2Layout);
        pnlTotal2Layout.setHorizontalGroup(
            pnlTotal2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotal2Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(pnlTotal2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTotal2Layout.createSequentialGroup()
                        .addComponent(lblValueTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTotal2Layout.createSequentialGroup()
                        .addComponent(lblTotalValue)
                        .addGap(87, 87, 87))))
        );
        pnlTotal2Layout.setVerticalGroup(
            pnlTotal2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotal2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblValueTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalValue)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlTotal1.setBackground(new java.awt.Color(28, 25, 27));

        lblLowTitle.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblLowTitle.setForeground(new java.awt.Color(245, 239, 230));
        lblLowTitle.setText("Ниска наличност");

        lblTotalQuantity1.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        lblTotalQuantity1.setForeground(new java.awt.Color(197, 165, 114));
        lblTotalQuantity1.setText("0");

        javax.swing.GroupLayout pnlTotal1Layout = new javax.swing.GroupLayout(pnlTotal1);
        pnlTotal1.setLayout(pnlTotal1Layout);
        pnlTotal1Layout.setHorizontalGroup(
            pnlTotal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotal1Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addComponent(lblLowTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
            .addGroup(pnlTotal1Layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(lblTotalQuantity1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTotal1Layout.setVerticalGroup(
            pnlTotal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotal1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblLowTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalQuantity1)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlStockLayout = new javax.swing.GroupLayout(pnlStock);
        pnlStock.setLayout(pnlStockLayout);
        pnlStockLayout.setHorizontalGroup(
            pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStockLayout.createSequentialGroup()
                .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlStockLayout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 557, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlStockLayout.createSequentialGroup()
                        .addGap(380, 380, 380)
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlStockLayout.createSequentialGroup()
                .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlStockLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlStockLayout.createSequentialGroup()
                                .addComponent(btnRestock)
                                .addGap(18, 18, 18)
                                .addComponent(btnDecrease)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnBack))
                            .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlStockLayout.createSequentialGroup()
                                    .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(pnlStockLayout.createSequentialGroup()
                                            .addComponent(pnlTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(68, 68, 68)
                                            .addComponent(pnlTotal2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(pnlStockLayout.createSequentialGroup()
                                            .addComponent(lblFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(107, 107, 107)
                                            .addComponent(cmbFilter, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGap(72, 72, 72)
                                    .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(pnlTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnRefresh))))))
                    .addGroup(pnlStockLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblCount, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 104, Short.MAX_VALUE))
        );
        pnlStockLayout.setVerticalGroup(
            pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStockLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(37, 37, 37)
                .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pnlTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlTotal2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(pnlTotal1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFilter)
                    .addComponent(cmbFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRestock)
                    .addComponent(btnDecrease)
                    .addComponent(btnBack))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(lblCount))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRestockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestockActionPerformed
        changeQuantity(true);
    }//GEN-LAST:event_btnRestockActionPerformed

    private void btnDecreaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDecreaseActionPerformed
       changeQuantity(false);
    }//GEN-LAST:event_btnDecreaseActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        loadStock();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
      dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void cmbFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterActionPerformed
       if (tableModel != null) {
    refreshTable();
}
       
    }//GEN-LAST:event_cmbFilterActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDecrease;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnRestock;
    private javax.swing.JComboBox<String> cmbFilter;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblLowTitle;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotalQuantity;
    private javax.swing.JLabel lblTotalQuantity1;
    private javax.swing.JLabel lblTotalTitle;
    private javax.swing.JLabel lblTotalValue;
    private javax.swing.JLabel lblValueTitle;
    private javax.swing.JPanel pnlStock;
    private javax.swing.JPanel pnlTotal;
    private javax.swing.JPanel pnlTotal1;
    private javax.swing.JPanel pnlTotal2;
    private javax.swing.JTable tblStock;
    // End of variables declaration//GEN-END:variables
}
