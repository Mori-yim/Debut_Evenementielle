package graphic;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TodoListPro extends JFrame {
    private JTextField taskField;//champs de saisi pour entrer une tache
    private JPanel taskpanel;  //panneau contenant toutes les taches
    public List<TaskItem> tasks= new ArrayList<>(); //Tableau dynamique de taches

    //constructeur
    public TodoListPro(){
        this.setTitle("Sa super TodoList");
        this.setSize(500,600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setUndecorated(true);
        this.setResizable(false);
        this.setLayout(new BorderLayout(10,10));  //Disposition en 5 zones
        initcomportement();
        this.setVisible(true);
    }

    private void initcomportement() {
      //Haut de l'interface(zone de saisi + bouton"ajouter")
        JPanel inputPanel = new JPanel(new BorderLayout(5,5));
        taskField = new JTextField();  //Champs de texte vide
        JButton addButton = new JButton("➕ Ajouter");
        addButton.setFont(new Font("Arial",Font.BOLD,14));
        addButton.addActionListener(e->ajouterTache()); //Appel d'une methode
        inputPanel.add(taskField,BorderLayout.CENTER);  //Zone de texte au centre
        inputPanel.add(addButton,BorderLayout.EAST);  //Bouton a droite

        this.add(inputPanel,BorderLayout.NORTH);  //Placement de l'ensemble en haut

        //Centre : panneau vertival qui contiendra les taches
        taskpanel = new JPanel();
        taskpanel.setLayout(new BoxLayout(taskpanel,BoxLayout.Y_AXIS));  //taches en colonne
        JScrollPane scrollPane = new JScrollPane(taskpanel);  //Permet de defiler s'il y'a beaucoup de taches
        this.add(scrollPane,BorderLayout.CENTER);

        //Bas de page: boutons sauvegarder , garder et effacer
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,10));
        JButton saveButton = new JButton("\uD83D\uDCBE Sauvegarder");
        saveButton.addActionListener(e->sauvegarder());
        JButton loadButton = new JButton("\uD83D\uDCC2 charger");
        loadButton.addActionListener(e->charger());
        JButton clearButton = new JButton("\uD83E\uDDF9  ❌ Tout Effacer");
        clearButton.addActionListener(e->toutEffacer());

        bottomPanel.add(loadButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(clearButton);
        this.add(bottomPanel,BorderLayout.SOUTH);


    }

    //Ajouter une nouvelle tache
    private void ajouterTache() {
        String texte = taskField.getText().trim(); //Recupere et nettoie le texte
        if(!texte.isEmpty()){
            TaskItem task = new TaskItem(texte); //creation d'un objet task
            tasks.add(task); //ajoute a la liste
            taskpanel.add(task.getPanel()); //Ajoute l'affichage a l'ecran
            taskField.setText(""); //Vide le champs
            refresList(); //rafraichit l'affichage
        }
    }

    //Mise a jour de l'affichage
    private void refresList() {
        taskpanel.revalidate();//Redessine les composants
        taskpanel.repaint();
    }

    //Ecriture dans le fichier tache.txt
    private void sauvegarder() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("taches.txt")))
        {
            for(TaskItem task : tasks){
                bw.write(task.getTexte());
                bw.newLine();
            }
            JOptionPane.showMessageDialog(this,"Taches sauvegarder");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //lecture de taches.txt et recreation de l'affichage
    private void charger() {
        try (BufferedReader br = new BufferedReader(new FileReader("taches.txt")))
        {
            taskpanel.removeAll(); //vide l'ecran
            tasks.clear(); //vide la memoire
            String line;
            while ((line = br.readLine()) != null){
                TaskItem task = new TaskItem(line);
                tasks.add(task);
                taskpanel.add(task.getPanel());

            }
            refresList();
            JOptionPane.showMessageDialog(this,"taches chargees");
        }catch (IOException e){
    }
    }

   private void toutEffacer() {
            int confirm = JOptionPane.showConfirmDialog(this,"Voulez vous vraiment tout supprimer?","Confirmation",JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION){
                tasks.clear();
                taskpanel.removeAll();
                refresList();
            }
        }

        private class TaskItem{
        private String texte;
        private JPanel panel;
        private JLabel label;

        public TaskItem(String texte){
            this.texte=texte;
            createUI();
        }

        private void createUI(){
            panel = new JPanel(new BorderLayout());
            panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1));
            panel.setMaximumSize(new Dimension( Integer.MAX_VALUE,40));

            label = new JLabel(texte);
            label.setFont(new Font("segoe UI",Font.PLAIN,16));
            panel.add(label,BorderLayout.CENTER);
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,5,5));
            JButton buttonEdit = new JButton(new ImageIcon("icones/edit.png"));
            buttonEdit.setText("modifier");
            buttonEdit.addActionListener(e->modifier());
            JButton buttonDelete = new JButton(new ImageIcon("icones/delete.png"));
            buttonDelete.setText("Supprimer");
            buttonDelete.addActionListener(e->supprimer());
            buttonPanel.add(buttonDelete);
            buttonPanel.add(buttonEdit);
            panel.add(buttonPanel,BorderLayout.EAST);
        }

            public void supprimer() {
                tasks.remove(panel);
                taskpanel.remove(panel);
                refresList();
            }

            public void modifier() {
                String nouveau = JOptionPane.showInputDialog("Modifier la tâche :", texte);
                if (nouveau != null && !nouveau.trim().isEmpty()) {
                    texte = nouveau.trim();
                    label.setText(texte);
                }
            }

            public String getTexte() {
                return texte;
            }

            public JPanel getPanel() {
                return panel;
            }
        }
}
