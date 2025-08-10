package graphic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TodoList extends JFrame {
    private DefaultListModel<String> model;// Modèle de données
     private JList<String> list; // Affichage de la liste des tâches
     private JTextField taskField; // Champ de saisie pour nouvelle tâche
     public TodoList() {
         setTitle("Ma ToDo List"); // Titre
         setSize(400, 500); // Taille fenêtre
         setLocationRelativeTo(null); // Centrer
         setDefaultCloseOperation(EXIT_ON_CLOSE);
         setLayout(new BorderLayout(10, 10)); // Layout principal
         model = new DefaultListModel<>();
         list = new JList<>(model); // Création de la JList
         list.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // Style
         JScrollPane scrollPane = new JScrollPane(list); // Scroll si liste trop longue
         add(scrollPane, BorderLayout.CENTER);
         JPanel inputPanel = new JPanel();
         inputPanel.setLayout(new BorderLayout(5, 5));
         taskField = new JTextField(); // Champ pour saisir la tâche
          JButton addButton = new JButton("Ajouter");
          addButton.addActionListener(new ActionListener() {
              public void actionPerformed(ActionEvent e) {
                  String task = taskField.getText().trim();
                  if (!task.isEmpty()) {
                      model.addElement(task); // Ajout de la tâche
                      taskField.setText(""); // Nettoyer le champ
                  }
              }
          });
          inputPanel.add(taskField, BorderLayout.CENTER);
          inputPanel.add(addButton, BorderLayout.EAST);
          add(inputPanel, BorderLayout.NORTH); // Champ + bouton en haut
          JButton deleteButton = new JButton("Supprimer la tâche sélectionnée");
          deleteButton.addActionListener(new ActionListener() {
              public void actionPerformed(ActionEvent e) {
                  int selected = list.getSelectedIndex();
                  if (selected != -1) {
                      model.remove(selected); // Supprimer la tâche sélectionnée
                  }
              }
          });
          add(deleteButton, BorderLayout.SOUTH); // Bouton en bas
          setVisible(true);
     }
     public static void main(String[] args) {
         new TodoList();
     }
}
