package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FormCrud extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> searchCombo;
    private JButton previousButton, nextButton;
    private JLabel pageLabel;
    private int currentPage = 1;
    private final int totalPages = 2;

    public FormCrud() {
        setTitle("Artist Records");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel (Add Record + Search)
        JPanel topPanel = new JPanel(new BorderLayout());

        JButton addButton = new JButton("Add Record");
        addButton.setBackground(new Color(76, 175, 80)); // Green
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Add Record clicked"));
        topPanel.add(addButton, BorderLayout.WEST);

        JPanel searchPanel = new JPanel();
        searchField = new JTextField(20);
        searchCombo = new JComboBox<>(new String[]{"Username","Id","Lastnam"});
        JButton okButton = new JButton("OK");
        okButton.setBackground(new Color(76, 175, 80)); // Green
        okButton.setForeground(Color.WHITE);
        okButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Search: " + searchField.getText()));
        searchPanel.add(searchField);
        searchPanel.add(searchCombo);
        searchPanel.add(okButton);

        topPanel.add(searchPanel, BorderLayout.EAST);
        //ajout au conteneur
        add(topPanel, BorderLayout.NORTH);

        // Table
        String[] columnNames = {"ID", "Username", "Fullname", "Date", "", ""};
        tableModel = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 4 || column == 5;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(30);

        // Add data for first page
        loadPageData(currentPage);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Custom renderers for buttons
        table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer("Edit", new Color(255, 152, 0)));
        table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox(), "Edit"));
        table.getColumnModel().getColumn(5).setCellRenderer(new ButtonRenderer("Delete", new Color(244, 67, 54)));
        table.getColumnModel().getColumn(5).setCellEditor(new ButtonEditor(new JCheckBox(), "Delete"));

        // Bottom panel (pagination)
        JPanel bottomPanel = new JPanel();

        previousButton = new JButton("Previous");
        previousButton.addActionListener(e -> changePage(currentPage - 1));
        bottomPanel.add(previousButton);

        pageLabel = new JLabel("  " + currentPage + "  ");
        bottomPanel.add(pageLabel);

        nextButton = new JButton("Next");
        nextButton.addActionListener(e -> changePage(currentPage + 1));
        bottomPanel.add(nextButton);

        add(bottomPanel, BorderLayout.SOUTH);

        updatePaginationButtons();

        setVisible(true);
    }
    private void loadPageData(int page) {
        tableModel.setRowCount(0);
        if (page == 1) {
            tableModel.addRow(new Object[]{"1", "Pablo", "Pablo Picasso", "1881-1973", "", ""});
            tableModel.addRow(new Object[]{"2", "Johannes", "Johannes Vermeer", "1632-1675", "", ""});
            tableModel.addRow(new Object[]{"3", "Claude", "Claude Monet", "1840-1926", "", ""});
            tableModel.addRow(new Object[]{"4", "Rembrandt", "Rembrandt van Rijn", "1606-1669", "", ""});
            tableModel.addRow(new Object[]{"5", "Leonardo", "Leonardo da Vinci", "1452-1519", "", ""});
        } else if (page == 2) {
            tableModel.addRow(new Object[]{"6", "Vincent", "Vincent van Gogh", "1853-1890", "", ""});
            tableModel.addRow(new Object[]{"7", "Michelangelo", "Michelangelo Buonarroti", "1475-1564", "", ""});
            tableModel.addRow(new Object[]{"8", "Salvador", "Salvador Dalí", "1904-1989", "", ""});
        }
    }

    private void changePage(int newPage) {
        if (newPage >= 1 && newPage <= totalPages) {
            currentPage = newPage;
            loadPageData(currentPage);
            pageLabel.setText("  " + currentPage + "  ");
            updatePaginationButtons();
        }
    }

    private void updatePaginationButtons() {
        previousButton.setEnabled(currentPage > 1);
        nextButton.setEnabled(currentPage < totalPages);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormCrud::new);
    }
}

// Renderer for buttons in table
class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
    public ButtonRenderer(String text, Color color) {
        setText(text);
        setForeground(Color.WHITE);
        setBackground(color);
        setFocusPainted(false);
    }
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        return this;
    }
}

// Editor for buttons in table
class ButtonEditor extends DefaultCellEditor {
    protected JButton button;
    private String label;

    public ButtonEditor(JCheckBox checkBox, String label) {
        super(checkBox);
        button = new JButton();
        button.setOpaque(true);
        button.setForeground(Color.WHITE);
        this.label = label;
        button.addActionListener(e -> fireEditingStopped());
    }

    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        button.setText(label);
        button.setBackground(label.equals("Edit") ? new Color(255, 152, 0) : new Color(244, 67, 54));
        button.addActionListener(e -> JOptionPane.showMessageDialog(button, label + " clicked on row " + (row + 1)));
        return button;
    }

    public Object getCellEditorValue() {
        return label;
    }
}
