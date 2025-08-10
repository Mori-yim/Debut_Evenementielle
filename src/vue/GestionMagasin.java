package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Vector;

public class GestionMagasin extends JFrame {

    // Déclaration des composants de l'interface
    private JTextField productIdField, productNameField, priceField, qtyField;
    private JButton addButton, updateButton, deleteButton;
    private JTable productTable;
    private DefaultTableModel tableModel;

    public GestionMagasin() {
        // Configuration de la fenêtre principale
        setTitle("Gestion des Commandes d'un Petit Magasin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        initializeUI();
        addTestData();
        setupInteractions();
    }

    // Méthode pour initialiser et organiser les composants de l'UI
    private void initializeUI() {
        // Utilise un gestionnaire de mise en page BorderLayout
        setLayout(new BorderLayout(10, 10));

        // Panneau principal avec un fond blanc
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        // Panneau pour le formulaire de saisie
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Produit"));

        formPanel.add(new JLabel("ID Produit:"));
        productIdField = new JTextField();
        productIdField.setEditable(false);
        formPanel.add(productIdField);

        formPanel.add(new JLabel("Nom du produit:"));
        productNameField = new JTextField();
        formPanel.add(productNameField);

        formPanel.add(new JLabel("Prix:"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("Quantité:"));
        qtyField = new JTextField();
        formPanel.add(qtyField);

        // Panneau pour les boutons d'action
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton("Ajouter");
        updateButton = new JButton("Mettre à jour");
        deleteButton = new JButton("Supprimer");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        mainPanel.add(formPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15))); // Espace
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15))); // Espace

        // Panneau pour le tableau de données
        String[] columnNames = {"ID Produit", "Nom du produit", "Prix", "Quantité"};
        tableModel = new DefaultTableModel(columnNames, 0);
        productTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(productTable);

        add(mainPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    // Ajout de données de test
    private void addTestData() {
        tableModel.addRow(new Object[]{1, "Clavier", 50.00, 10});
        tableModel.addRow(new Object[]{2, "Souris", 25.50, 15});
        tableModel.addRow(new Object[]{3, "Écran", 150.75, 5});
    }

    // Configuration des interactions des boutons et de la table
    private void setupInteractions() {
        // Clic sur une ligne du tableau remplit les champs de texte
        productTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow != -1) {
                productIdField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                productNameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                priceField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                qtyField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            }
        });

        // Action du bouton "Ajouter"
        addButton.addActionListener(e -> {
            String name = productNameField.getText();
            String priceStr = priceField.getText();
            String qtyStr = qtyField.getText();

            if (name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tous les champs sont requis.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                int qty = Integer.parseInt(qtyStr);

                int newId = tableModel.getRowCount() + 1;
                tableModel.addRow(new Object[]{newId, name, price, qty});

                clearFields();
                JOptionPane.showMessageDialog(this, "Produit ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer des valeurs numériques valides pour le prix et la quantité.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Action du bouton "Mettre à jour"
        updateButton.addActionListener(e -> {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow != -1) {
                String name = productNameField.getText();
                String priceStr = priceField.getText();
                String qtyStr = qtyField.getText();

                if (name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Tous les champs sont requis.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    double price = Double.parseDouble(priceStr);
                    int qty = Integer.parseInt(qtyStr);

                    tableModel.setValueAt(name, selectedRow, 1);
                    tableModel.setValueAt(price, selectedRow, 2);
                    tableModel.setValueAt(qty, selectedRow, 3);

                    clearFields();
                    JOptionPane.showMessageDialog(this, "Produit mis à jour avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Veuillez entrer des valeurs numériques valides pour le prix et la quantité.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une ligne à mettre à jour.", "Mise à jour", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Action du bouton "Supprimer"
        deleteButton.addActionListener(e -> {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow != -1) {
                int confirm = JOptionPane.showConfirmDialog(this, "Êtes-vous sûr de vouloir supprimer ce produit ?", "Confirmer la suppression", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    tableModel.removeRow(selectedRow);
                    clearFields();
                    JOptionPane.showMessageDialog(this, "Produit supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une ligne à supprimer.", "Suppression", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    private void clearFields() {
        productIdField.setText("");
        productNameField.setText("");
        priceField.setText("");
        qtyField.setText("");
        productTable.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GestionMagasin().setVisible(true));
    }
}
