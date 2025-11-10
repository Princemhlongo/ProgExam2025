/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package productsalesdata;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

/**
 *
 * @author Nqobile
 */
public class ProductSaleGUI extends javax.swing.JFrame {

    private ProductSales productSales;
    private final int SALES_LIMIT = 500;

    // Sample data from the requirement
    private int[][] sampleData = {
        {300, 150, 700}, // Year 1: Microphone, Speakers, Mixing Desk
        {250, 200, 600} // Year 2: Microphone, Speakers, Mixing Desk
    };

    /**
     * Creates new form ProductSaleGUI
     */
    public ProductSaleGUI() {
        initComponents();
        initComponents();
        productSales = new ProductSales();
        initializeResultsPanel();
        addEventListeners();
    }

    // INSERT ALL THESE METHODS RIGHT AFTER the constructor:
    private void initializeResultsPanel() {
        // Add results labels to the existing jLabel1 or create new ones
        // Since jLabel1 already exists, we'll use it for years processed
        jLabel1.setText("Years Processed: 0");

        // Create additional labels for other results
        totalSalesLabel = new javax.swing.JLabel("Total Sales: 0");
        averageSalesLabel = new javax.swing.JLabel("Average Sales: 0");
        salesOverLimitLabel = new javax.swing.JLabel("Sales over limit: 0");
        salesUnderLimitLabel = new javax.swing.JLabel("Sales under limit: 0");

        // You might want to add these to a panel in your GUI
        // For now, I'll assume you'll add them manually to your form
    }

    private void addEventListeners() {
        // Button listeners
        btnLoadProduct.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loadProductData();
            }
        });

        btnSaveProduct.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                saveProductData();
            }
        });

        // Menu item listeners
        mnuExit.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                System.exit(0);
            }
        });

        mnuLoadProduct.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loadProductData();
            }
        });

        mnuSaveProduct.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                saveProductData();
            }
        });

        mnuClear.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                clearData();
            }
        });
    }

    private void loadProductData() {
        // Load sample data into ProductSales
        productSales.setProductSales(sampleData);

        // Update the text area with the data
        updateTextAreaWithData();

        // Calculate and display results
        calculateAndDisplayResults();

        // Update years processed
        jLabel1.setText("Years Processed: " + productSales.getProductsProcessed());
    }

    private void updateTextAreaWithData() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product Sales Data:\n");
        sb.append("===================\n\n");
        sb.append(String.format("%-15s %-15s %-15s %-15s\n",
                "Year", "Microphone", "Speakers", "Mixing Desk"));
        sb.append(String.format("%-15s %-15s %-15s %-15s\n",
                "Sales for year 1", "300", "150", "700"));
        sb.append(String.format("%-15s %-15s %-15s %-15s\n",
                "Sales for year 2", "250", "200", "600"));

        txtAreaReport.setText(sb.toString());
    }

    private void calculateAndDisplayResults() {
        int totalSales = productSales.getTotalSales();
        double averageSales = productSales.getAverageSales();
        int salesOverLimit = productSales.getSalesOverLimit();
        int salesUnderLimit = productSales.getSalesUnderLimit();

        totalSalesLabel.setText("Total Sales: " + totalSales);
        averageSalesLabel.setText(String.format("Average Sales: %.0f", averageSales));
        salesOverLimitLabel.setText("Sales over limit: " + salesOverLimit);
        salesUnderLimitLabel.setText("Sales under limit: " + salesUnderLimit);
    }

    private void saveProductData() {
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Save Product Data");
        fileChooser.setSelectedFile(new java.io.File("data.txt"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            try (java.io.PrintWriter writer = new java.io.PrintWriter(fileToSave)) {
                writer.println("DATA LOG");
                writer.println("*******************************");
                writer.println(totalSalesLabel.getText());
                writer.println(averageSalesLabel.getText());
                writer.println(salesOverLimitLabel.getText());
                writer.println(salesUnderLimitLabel.getText());
                writer.println("*******************************");

                javax.swing.JOptionPane.showMessageDialog(this,
                        "Data saved successfully to " + fileToSave.getName(),
                        "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } catch (java.io.IOException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Error saving file: " + ex.getMessage(),
                        "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearData() {
        txtAreaReport.setText("");
        totalSalesLabel.setText("Total Sales: 0");
        averageSalesLabel.setText("Average Sales: 0");
        salesOverLimitLabel.setText("Sales over limit: 0");
        salesUnderLimitLabel.setText("Sales under limit: 0");
        jLabel1.setText("Years Processed: 0");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        btnLoadProduct = new javax.swing.JButton();
        btnSaveProduct = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaReport = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        mnuFile = new javax.swing.JMenu();
        mnuExit = new javax.swing.JMenuItem();
        mnuTools = new javax.swing.JMenu();
        mnuLoadProduct = new javax.swing.JMenuItem();
        mnuSaveProduct = new javax.swing.JMenuItem();
        mnuClear = new javax.swing.JMenuItem();

        jMenuItem1.setText("jMenuItem1");

        jMenuItem2.setText("jMenuItem2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnLoadProduct.setText("Load Product Data");

        btnSaveProduct.setText("Save Product Data");

        txtAreaReport.setColumns(20);
        txtAreaReport.setRows(5);
        jScrollPane1.setViewportView(txtAreaReport);

        mnuFile.setText("File");

        mnuExit.setText("Exit");
        mnuFile.add(mnuExit);

        jMenuBar1.add(mnuFile);

        mnuTools.setText("Tools");

        mnuLoadProduct.setText("Load Product Data");
        mnuTools.add(mnuLoadProduct);

        mnuSaveProduct.setText("Save Product Data");
        mnuTools.add(mnuSaveProduct);

        mnuClear.setText("Clear");
        mnuTools.add(mnuClear);

        jMenuBar1.add(mnuTools);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 347, Short.MAX_VALUE)
                        .addComponent(btnSaveProduct, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLoadProduct, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnLoadProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(btnSaveProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ProductSaleGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductSaleGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductSaleGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductSaleGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductSaleGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLoadProduct;
    private javax.swing.JButton btnSaveProduct;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuItem mnuClear;
    private javax.swing.JMenuItem mnuExit;
    private javax.swing.JMenu mnuFile;
    private javax.swing.JMenuItem mnuLoadProduct;
    private javax.swing.JMenuItem mnuSaveProduct;
    private javax.swing.JMenu mnuTools;
    private javax.swing.JTextArea txtAreaReport;
    // End of variables declaration//GEN-END:variables
}
