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
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
public class SalesForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SalesForm.class.getName());

    private final PerfumeRepository perfumeRepo;
private final SaleRepository saleRepo;

private List<Perfume> perfumes = new ArrayList<>();
private List<Sale> sales = new ArrayList<>();

private DefaultTableModel tableModel;

private static final String[] COLUMNS = {
    "Код",
    "Дата",
    "Парфюм",
    "Марка",
    "Количество",
    "Цена (€)",
    "Общо (€)",
    "Плащане"
};

public SalesForm(Connect db) {

    this.perfumeRepo = new PerfumeRepository(db);
    this.saleRepo = new SaleRepository(db);

    initComponents();

    setLocationRelativeTo(null);

    tableModel = new DefaultTableModel(COLUMNS, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblSales.setModel(tableModel);
    tblSales.setRowHeight(32);

    loadPerfumes();
    loadSales();
    calculateAmount();

    cmbPerfume.addActionListener(e -> calculateAmount());

    txtQuantity.getDocument().addDocumentListener(
            new DocumentListener() {

        @Override
        public void insertUpdate(DocumentEvent e) {
            calculateAmount();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            calculateAmount();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            calculateAmount();
        }
    });
}
private void loadPerfumes() {

    try {

        perfumes = perfumeRepo.loadAvailable();

        cmbPerfume.removeAllItems();

        for (Perfume p : perfumes) {
            cmbPerfume.addItem(p.toString());
        }

        calculateAmount();

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}

private void loadSales() {

    try {

        sales = saleRepo.loadAll();

        tableModel.setRowCount(0);

        for (Sale sale : sales) {
            tableModel.addRow(sale.getProperties());
        }

        lblCount.setText("Продажби: " + sales.size());

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка в базата",
                JOptionPane.ERROR_MESSAGE);
    }
}

private Perfume getSelectedPerfume() {

    int index = cmbPerfume.getSelectedIndex();

    if (index < 0 || index >= perfumes.size()) {
        return null;
    }

    return perfumes.get(index);
}

private void calculateAmount() {

    Perfume p = getSelectedPerfume();

    if (p == null) {

        lblUnitPrice.setText("Единична цена: 0.00 €");
        lblAvailable.setText("Наличност: 0 бр.");
        lblTotalAmount.setText("0.00 €");
        btnSell.setEnabled(false);

        return;
    }

    lblUnitPrice.setText(String.format(
            "Единична цена: %.2f €", p.getPrice()));

    lblAvailable.setText(
            "Наличност: " + p.getQuantity() + " бр.");

    try {

        int quantity = Integer.parseInt(
                txtQuantity.getText().trim());

        if (quantity <= 0 || quantity > p.getQuantity()) {

            lblTotalAmount.setText("0.00 €");
            btnSell.setEnabled(false);
            return;
        }

        double total = p.getPrice() * quantity;

        lblTotalAmount.setText(
                String.format("%.2f €", total));

        btnSell.setEnabled(true);

    } catch (NumberFormatException ex) {

        lblTotalAmount.setText("0.00 €");
        btnSell.setEnabled(false);
    }
}

private void registerSale() {

    Perfume p = getSelectedPerfume();

    if (p == null) {

        JOptionPane.showMessageDialog(this,
                "Изберете парфюм!");

        return;
    }

    int quantity;

    try {

        quantity = Integer.parseInt(
                txtQuantity.getText().trim());

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this,
                "Въведете валидно цяло число!");

        return;
    }

    if (quantity <= 0 || quantity > p.getQuantity()) {

        JOptionPane.showMessageDialog(this,
                "Невалидно количество!");

        return;
    }

    String paymentMethod =
            cmbPayment.getSelectedItem().toString().trim();

    int answer = JOptionPane.showConfirmDialog(this,
            "Потвърждавате ли продажбата?\n"
            + "Парфюм: " + p.getName() + "\n"
            + "Количество: " + quantity + "\n"
            + "Обща сума: " + lblTotalAmount.getText(),
            "Потвърждение",
            JOptionPane.YES_NO_OPTION);

    if (answer != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        saleRepo.registerSale(
                p.getId(), quantity, paymentMethod);

        JOptionPane.showMessageDialog(this,
                "Продажбата е регистрирана успешно!");

        txtQuantity.setText("1");

        loadPerfumes();
        loadSales();
        calculateAmount();

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Грешка при продажбата",
                JOptionPane.ERROR_MESSAGE);

        loadPerfumes();
        loadSales();
    }
}
   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSales = new javax.swing.JPanel();
        pnlNewSale = new javax.swing.JPanel();
        lblNewSale = new javax.swing.JLabel();
        lblPerfume = new javax.swing.JLabel();
        lblQuantity = new javax.swing.JLabel();
        lblPayment = new javax.swing.JLabel();
        cmbPerfume = new javax.swing.JComboBox<>();
        txtQuantity = new javax.swing.JTextField();
        cmbPayment = new javax.swing.JComboBox<>();
        lblUnitPrice = new javax.swing.JLabel();
        lblAvailable = new javax.swing.JLabel();
        pnlAmount = new javax.swing.JPanel();
        lblTotalAmount = new javax.swing.JLabel();
        lblAmountTitle = new javax.swing.JLabel();
        btnSell = new javax.swing.JButton();
        btnRefresh1 = new javax.swing.JButton();
        lblHistory = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblCount = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSales = new javax.swing.JTable();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ESSENZA - Продажби");
        setPreferredSize(new java.awt.Dimension(1100, 750));
        setResizable(false);

        pnlSales.setForeground(new java.awt.Color(245, 239, 230));

        pnlNewSale.setBackground(new java.awt.Color(233, 223, 208));

        lblNewSale.setFont(new java.awt.Font("Serif", 1, 22)); // NOI18N
        lblNewSale.setForeground(new java.awt.Color(128, 108, 96));
        lblNewSale.setText("Нова продажба");

        lblPerfume.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPerfume.setForeground(new java.awt.Color(28, 25, 27));
        lblPerfume.setText("Изберете парфюм:");

        lblQuantity.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblQuantity.setForeground(new java.awt.Color(28, 25, 27));
        lblQuantity.setText("Количество:");

        lblPayment.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPayment.setForeground(new java.awt.Color(28, 25, 27));
        lblPayment.setText("Начин на плащане:");

        cmbPerfume.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cmbPerfume.setForeground(new java.awt.Color(28, 25, 27));

        txtQuantity.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtQuantity.setForeground(new java.awt.Color(28, 25, 27));
        txtQuantity.setText("1");

        cmbPayment.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cmbPayment.setForeground(new java.awt.Color(28, 25, 27));
        cmbPayment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "В брой", "С карта " }));

        lblUnitPrice.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblUnitPrice.setForeground(new java.awt.Color(28, 25, 27));
        lblUnitPrice.setText("Единична цена: 0.00 €");

        lblAvailable.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblAvailable.setForeground(new java.awt.Color(28, 25, 27));
        lblAvailable.setText("Наличност: 0 бр.");

        pnlAmount.setBackground(new java.awt.Color(28, 25, 27));
        pnlAmount.setForeground(new java.awt.Color(28, 25, 27));
        pnlAmount.setPreferredSize(new java.awt.Dimension(350, 100));

        lblTotalAmount.setFont(new java.awt.Font("Serif", 1, 32)); // NOI18N
        lblTotalAmount.setForeground(new java.awt.Color(197, 165, 114));
        lblTotalAmount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalAmount.setText("0.00 €");

        lblAmountTitle.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblAmountTitle.setForeground(new java.awt.Color(245, 239, 230));
        lblAmountTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAmountTitle.setText("ОБЩА СУМА");

        javax.swing.GroupLayout pnlAmountLayout = new javax.swing.GroupLayout(pnlAmount);
        pnlAmount.setLayout(pnlAmountLayout);
        pnlAmountLayout.setHorizontalGroup(
            pnlAmountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAmountLayout.createSequentialGroup()
                .addContainerGap(67, Short.MAX_VALUE)
                .addGroup(pnlAmountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAmountLayout.createSequentialGroup()
                        .addComponent(lblAmountTitle)
                        .addGap(122, 122, 122))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAmountLayout.createSequentialGroup()
                        .addComponent(lblTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48))))
        );
        pnlAmountLayout.setVerticalGroup(
            pnlAmountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAmountLayout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addComponent(lblAmountTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalAmount)
                .addGap(12, 12, 12))
        );

        btnSell.setBackground(new java.awt.Color(28, 25, 27));
        btnSell.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnSell.setForeground(new java.awt.Color(197, 165, 114));
        btnSell.setText("Регистрирай продажба");
        btnSell.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSell.addActionListener(this::btnSellActionPerformed);

        javax.swing.GroupLayout pnlNewSaleLayout = new javax.swing.GroupLayout(pnlNewSale);
        pnlNewSale.setLayout(pnlNewSaleLayout);
        pnlNewSaleLayout.setHorizontalGroup(
            pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNewSaleLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbPerfume, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPerfume, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNewSale, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 81, Short.MAX_VALUE)
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblUnitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAvailable, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnSell, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlAmount, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 344, Short.MAX_VALUE)))
                .addGap(28, 28, 28))
        );
        pnlNewSaleLayout.setVerticalGroup(
            pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNewSaleLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNewSale)
                    .addComponent(lblUnitPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPerfume)
                    .addComponent(lblAvailable, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlNewSaleLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(cmbPerfume, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblQuantity)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lblPayment))
                    .addGroup(pnlNewSaleLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(pnlNewSaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbPayment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSell))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        btnRefresh1.setBackground(new java.awt.Color(28, 25, 27));
        btnRefresh1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnRefresh1.setForeground(new java.awt.Color(197, 165, 114));
        btnRefresh1.setText("Обнови");
        btnRefresh1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRefresh1.addActionListener(this::btnRefresh1ActionPerformed);

        lblHistory.setFont(new java.awt.Font("Serif", 1, 22)); // NOI18N
        lblHistory.setForeground(new java.awt.Color(128, 108, 96));
        lblHistory.setText("История на продажбите");

        btnBack.setBackground(new java.awt.Color(28, 25, 27));
        btnBack.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(197, 165, 114));
        btnBack.setText("Назад");
        btnBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblCount.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lblCount.setForeground(new java.awt.Color(128, 108, 96));
        lblCount.setText("Продажби: 0");

        tblSales.setBackground(new java.awt.Color(28, 25, 27));
        tblSales.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        tblSales.setForeground(new java.awt.Color(197, 165, 114));
        tblSales.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblSales);

        javax.swing.GroupLayout pnlSalesLayout = new javax.swing.GroupLayout(pnlSales);
        pnlSales.setLayout(pnlSalesLayout);
        pnlSalesLayout.setHorizontalGroup(
            pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSalesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefresh1)
                .addGap(28, 28, 28)
                .addComponent(btnBack)
                .addContainerGap())
            .addGroup(pnlSalesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCount, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlSalesLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlNewSale, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlSalesLayout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(pnlSalesLayout.createSequentialGroup()
                        .addComponent(lblHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        pnlSalesLayout.setVerticalGroup(
            pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalesLayout.createSequentialGroup()
                .addComponent(pnlNewSale, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblHistory)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack)
                    .addComponent(btnRefresh1))
                .addGap(45, 45, 45)
                .addComponent(lblCount, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(656, 656, 656))
        );

        lblTitle.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(197, 165, 114));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("УПРАВЛЕНИЕ НА ПРОДАЖБИТЕ");

        lblSubtitle.setFont(new java.awt.Font("Serif", 0, 24)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(128, 108, 96));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("E S S E N Z A");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlSales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(215, 215, 215)
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(pnlSales, javax.swing.GroupLayout.PREFERRED_SIZE, 595, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSellActionPerformed
        registerSale();
    }//GEN-LAST:event_btnSellActionPerformed

    private void btnRefresh1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefresh1ActionPerformed
       	loadPerfumes(); loadSales();
    }//GEN-LAST:event_btnRefresh1ActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        	dispose();
    }//GEN-LAST:event_btnBackActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRefresh1;
    private javax.swing.JButton btnSell;
    private javax.swing.JComboBox<String> cmbPayment;
    private javax.swing.JComboBox<String> cmbPerfume;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAmountTitle;
    private javax.swing.JLabel lblAvailable;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblHistory;
    private javax.swing.JLabel lblNewSale;
    private javax.swing.JLabel lblPayment;
    private javax.swing.JLabel lblPerfume;
    private javax.swing.JLabel lblQuantity;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotalAmount;
    private javax.swing.JLabel lblUnitPrice;
    private javax.swing.JPanel pnlAmount;
    private javax.swing.JPanel pnlNewSale;
    private javax.swing.JPanel pnlSales;
    private javax.swing.JTable tblSales;
    private javax.swing.JTextField txtQuantity;
    // End of variables declaration//GEN-END:variables
}
