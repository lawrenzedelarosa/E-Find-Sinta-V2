/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package forms;

import Swing.RoundedPanel;
import Swing.WrapLayout;
import models.User;
import dao.ItemDAO;
import models.Item;

/**
 *
 * @author Lawrenze
 */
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
public class UnclaimedItemForm extends javax.swing.JFrame {
    private User currentUser;
    private String category;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UnclaimedItemForm.class.getName());

    /**
     * Creates new form UnclaimedForm
     */
    public UnclaimedItemForm() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(255, 255, 255));
        setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);
        setBackgroundImage();
        setback();
        
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.setBorder(null);


    }
    
    public UnclaimedItemForm(User user, String category) {
        initComponents();
        
        this.currentUser = user;
        this.category = category;
        
        ImageIcon icons = new ImageIcon(
        getClass().getResource("/images/lgg.png"));

        setIconImage(icons.getImage());
        
        pnlItems.setBorder(
    javax.swing.BorderFactory.createEmptyBorder(
        20, 52, 20, 40));

        pnlItems.setLayout(
    new WrapLayout(
        FlowLayout.LEFT,
        30,
        30));
        
    
        getContentPane().setBackground(new java.awt.Color(255, 255, 255));
        setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);
        setBackgroundImage();
        setback();
        loadItems();
        
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.setBorder(null);
        
        lblCategory.setText(category);
        
        
        
        
        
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

    ImageIcon icon;

try {

    if(item.getImagePath() != null
            && !item.getImagePath().isEmpty()
            && new File(
                    item.getImagePath())
                    .exists()) {

        icon =
            new ImageIcon(
                    item.getImagePath());

    } else {

        icon =
            new ImageIcon(
                getClass().getResource(
                    "/images/imagefallback.png"));
    }

} catch(Exception e) {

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

                    ItemDetailsForm details =
        new ItemDetailsForm(
                currentUser,
                item);

details.setVisible(true);

dispose();
                }
            });

    return card;
}
    
    private void searchItems() {

    String keyword =
            txtSearch.getText().trim();

    if(keyword.isEmpty()) {

        

        loadItems();

        return;
    }

    

    ItemDAO dao =
            new ItemDAO();

    ArrayList<Item> items =
            dao.searchClaimItems(
        category,
        txtSearch.getText().trim());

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
    private void setBackgroundImage() {
        ImageIcon icon = new ImageIcon(
        getClass().getResource("/images/graybg.png"));

Image img = icon.getImage();

Image scaledImg = img.getScaledInstance(
        lblBackground.getWidth(),
        lblBackground.getHeight(),
        Image.SCALE_SMOOTH);

lblBackground.setIcon(
        new ImageIcon(scaledImg));
        }
    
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
            dao.getItemsByCategory(
                    category);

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
        lblCategory = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lessRoundedButton1 = new Swing.LessRoundedButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlItems = new javax.swing.JPanel();
        lblBackground = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(69, 1, 1));

        lblCategory.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblCategory.setForeground(new java.awt.Color(255, 255, 255));
        lblCategory.setText("BACK");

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCategory)
                .addContainerGap(1324, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblCategory, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1540, 70));

        lessRoundedButton1.setBackground(new java.awt.Color(195, 165, 38));
        lessRoundedButton1.setForeground(new java.awt.Color(102, 0, 25));
        lessRoundedButton1.setText("UNCLAIMED ITEMS");
        lessRoundedButton1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        lessRoundedButton1.addActionListener(this::lessRoundedButton1ActionPerformed);
        getContentPane().add(lessRoundedButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 100, 390, 70));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setOpaque(false);

        pnlItems.setOpaque(false);

        javax.swing.GroupLayout pnlItemsLayout = new javax.swing.GroupLayout(pnlItems);
        pnlItems.setLayout(pnlItemsLayout);
        pnlItemsLayout.setHorizontalGroup(
            pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1530, Short.MAX_VALUE)
        );
        pnlItemsLayout.setVerticalGroup(
            pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 710, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(pnlItems);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 1540, 710));

        lblBackground.setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().add(lblBackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1540, 820));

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
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSearchKeyTyped(evt);
            }
        });
        getContentPane().add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 310, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseEntered
        btnBack.setBackground(new Color(235, 205, 50));        // TODO add your handling code here:
    }//GEN-LAST:event_btnBackMouseEntered

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        UnclaimedCategoryForm category =
        new UnclaimedCategoryForm(currentUser);

        category.setVisible(true);

        dispose();  // TODO add your handling code here:
    }//GEN-LAST:event_btnBackActionPerformed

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

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
        txtSearch.setText(""); // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchKeyTyped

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
        java.awt.EventQueue.invokeLater(() -> new UnclaimedItemForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblCategory;
    private Swing.LessRoundedButton lessRoundedButton1;
    private javax.swing.JPanel pnlItems;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
