/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package forms;

/**
 *
 * @author Lawrenze
 */

import models.User;
import dao.ItemDAO;
import dao.DonationDAO;
import models.Item;
import models.Donation;
import Swing.RoundedPanel;
import Swing.WrapLayout;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class DonationItemForm extends javax.swing.JFrame {
    private User currentUser;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DonationItemForm.class.getName());

    /**
     * Creates new form DonationForm
     */
    public DonationItemForm() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(237, 237, 237));
        setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);
        
        setback();
        
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.setBorder(null);
    }

    public DonationItemForm(User user) {
        initComponents();
        
        this.currentUser = user;
        ImageIcon icons = new ImageIcon(
        getClass().getResource("/images/lgg.png"));

        setIconImage(icons.getImage());
        
        
        getContentPane().setBackground(new java.awt.Color(237, 237, 237));
        setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);
        
        setback();
        
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        pnlItems.setBorder(
    javax.swing.BorderFactory.createEmptyBorder(
        20, 52, 20, 40));

        pnlItems.setLayout(
    new WrapLayout(
        FlowLayout.LEFT,
        30,
        30));   
        
        jScrollPane1.getVerticalScrollBar()
        .setUnitIncrement(20);
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.setBorder(null);
        
        ItemDAO itemDAO =
            new ItemDAO();
        
        lblTotalDonated.setText(
            String.valueOf(
                    itemDAO.getTotalDonatedItems()));
        
        loadItems();   
    }
    
    private JPanel createItemCard(
        Item item) {

    RoundedPanel card =
        new RoundedPanel();

    card.setPreferredSize(
            new Dimension(250, 340));

    card.setBackground(Color.WHITE);

    
    JLabel lblImage =
        new JLabel();

    lblImage.setPreferredSize(
        new Dimension(220, 180));
    
    ImageIcon icon;

if(item.getImageData() != null) {

    icon =
            new ImageIcon(
                    item.getImageData());

} else {

    icon =
            new ImageIcon(
                    getClass().getResource(
                            "/images/imagefallback.png"));
}

Image img =
        icon.getImage();

Image scaledImg =
        img.getScaledInstance(
                220,
                180,
                Image.SCALE_SMOOTH);

lblImage.setIcon(
        new ImageIcon(
                scaledImg));
    
    JLabel lblName =
        new JLabel(
                item.getItemName());

    lblName.setFont(
        new Font(
                "Segoe UI",
                Font.BOLD,
                20));

    JLabel lblStatus =
        new JLabel(
                "Status: " +
                item.getStatus());
    
    lblStatus.setFont(
        new Font(
                "Segoe UI",
                Font.BOLD,
                12));

lblStatus.setForeground(
        new Color(
                102,
                0,
                25));

    LocalDate date =
        LocalDate.parse(
                item.getDateFound());

    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern(
                "MMM dd, yyyy");

    JLabel lblDate =
        new JLabel(
                "Found: "
                + date.format(formatter));
    
    long days =
        java.time.temporal.ChronoUnit.DAYS
                .between(
                        date,
                        LocalDate.now());

JLabel lblDays =
        new JLabel(
                days +
                " Days Ago");

lblDays.setForeground(
        Color.GRAY);

lblDays.setFont(
        new Font(
                "Segoe UI",
                Font.ITALIC,
                14));

    lblName.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    16));

    lblDate.setFont(
            new Font(
                    "Segoe UI",
                    Font.PLAIN,
                    12));

    card.setLayout(
            new BoxLayout(
                    card,
                    BoxLayout.Y_AXIS));

    card.add(Box.createVerticalStrut(10));
    card.add(lblImage);
    card.add(Box.createVerticalStrut(10));
    card.add(lblName);
    card.add(lblStatus);
    card.add(lblDate);
    card.add(lblDays);

    lblName.setAlignmentX(
        JLabel.CENTER_ALIGNMENT);
    
    lblStatus.setAlignmentX(
        JLabel.CENTER_ALIGNMENT);

    lblDate.setAlignmentX(
        JLabel.CENTER_ALIGNMENT);

    lblDays.setAlignmentX(
        JLabel.CENTER_ALIGNMENT);

    lblImage.setAlignmentX(
        JLabel.CENTER_ALIGNMENT);
    
    card.setCursor(
            new Cursor(
                    Cursor.HAND_CURSOR));

    card.addMouseListener(
            new MouseAdapter() {

                @Override
                public void mouseClicked(
                        MouseEvent e) {

                    DonationDAO dao =
        new DonationDAO();
                    
        Donation itemDonate =
        dao.getDonationByItemId(
                item.getItemId());
                    
                    DonationForm donations =
        new DonationForm(
                currentUser, item, 
                itemDonate);

        donations.setVisible(true);

        dispose();
                }
            });

    return card;
}
    
    private void searchItems() {

    String keyword =
        txtSearch.getText().trim();

    if (keyword.equalsIgnoreCase("Search item name...")) {
    keyword = "";
}

    

    

    String status =
        cmbStatus.getSelectedItem().toString();

        ItemDAO dao = new ItemDAO();

        ArrayList<Item> items =
        dao.searchDonationItems(keyword, status);

    pnlItems.removeAll();

    for(Item item : items) {

        pnlItems.add(
                createItemCard(item));
    }

    pnlItems.revalidate();
    pnlItems.repaint();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    
    
    
    private void setback() {
ImageIcon backicon = new ImageIcon(
        getClass().getResource("/images/back.png"));

Image backimg = backicon.getImage();

Image scaledback = backimg.getScaledInstance(
        40,
        40,
        Image.SCALE_SMOOTH);

btnBack.setIcon(
        new ImageIcon(scaledback));
        }
    
    private void loadItems() {

    ItemDAO dao =
            new ItemDAO();

    ArrayList<Item> items =
        dao.getDonationItems();
    
    pnlItems.removeAll();

    for(Item item : items) {

        pnlItems.add(
                createItemCard(item));
    }

    pnlItems.revalidate();
    pnlItems.repaint();
    
    
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblTotalDonated = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblCategory2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlItems = new javax.swing.JPanel();
        lblCategory1 = new javax.swing.JLabel();
        lblCategory = new javax.swing.JLabel();
        lessRoundedButton1 = new Swing.LessRoundedButton();
        txtSearch = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Total Donated:");

        lblTotalDonated.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblTotalDonated.setForeground(new java.awt.Color(255, 255, 255));

        btnBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/back.png"))); // NOI18N
        btnBack.setBorderPainted(false);
        btnBack.setContentAreaFilled(false);
        btnBack.setFocusPainted(false);
        btnBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnBackMouseEntered(evt);
            }
        });
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblCategory2.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblCategory2.setForeground(new java.awt.Color(255, 255, 255));
        lblCategory2.setText("Back");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCategory2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 974, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTotalDonated, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTotalDonated, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblCategory2)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1540, 70));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setOpaque(false);

        pnlItems.setOpaque(false);
        jScrollPane1.setViewportView(pnlItems);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 1540, 710));

        lblCategory1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblCategory1.setForeground(new java.awt.Color(220, 186, 44));
        lblCategory1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCategory1.setText("UNCLAIMED ITEMS");
        lblCategory1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblCategory1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 90, 390, 40));

        lblCategory.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblCategory.setForeground(new java.awt.Color(220, 186, 44));
        lblCategory.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCategory.setText("Back");
        lblCategory.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 130, 390, 30));

        lessRoundedButton1.setBackground(new java.awt.Color(102, 0, 0));
        lessRoundedButton1.setForeground(new java.awt.Color(220, 186, 44));
        lessRoundedButton1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        lessRoundedButton1.addActionListener(this::lessRoundedButton1ActionPerformed);
        getContentPane().add(lessRoundedButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 80, 390, 90));

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        txtSearch.setText("Search item name...");
        txtSearch.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtSearch.setOpaque(true);
        txtSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtSearchMouseClicked(evt);
            }
        });
        txtSearch.addActionListener(this::txtSearchActionPerformed);
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });
        getContentPane().add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 310, -1));

        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Statuses", "Found", "Donated" }));
        cmbStatus.setBorder(null);
        cmbStatus.addActionListener(this::cmbStatusActionPerformed);
        getContentPane().add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 130, 150, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lessRoundedButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lessRoundedButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lessRoundedButton1ActionPerformed

    private void txtSearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtSearchMouseClicked
        txtSearch.setText("");
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchMouseClicked

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        searchItems();
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchKeyReleased

    private void btnBackMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBackMouseEntered

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        UnclaimedItemNotice category =
        new UnclaimedItemNotice(currentUser);

        category.setVisible(true);

        dispose();  // TODO add your handling code here:
    }//GEN-LAST:event_btnBackActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        searchItems();
// TODO add your handling code here:
    }//GEN-LAST:event_cmbStatusActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DonationItemForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JLabel lblCategory1;
    private javax.swing.JLabel lblCategory2;
    private javax.swing.JLabel lblTotalDonated;
    private Swing.LessRoundedButton lessRoundedButton1;
    private javax.swing.JPanel pnlItems;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
