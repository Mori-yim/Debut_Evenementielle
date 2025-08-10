package graphic;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TodoListpro1 extends JFrame{
    private JTextField taskField;
    private JPanel taskPanel;
    private List<TaskItem> tasks = new ArrayList<TaskItem>();

    public TodoListpro1() {
        this.setUndecorated(true);
        this.setSize(700, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(Color.LIGHT_GRAY);
        initUI();
        this.setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setPreferredSize(new Dimension(600,550));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setOpaque(false);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setPreferredSize(new Dimension(600,40));
        topBar.setBounds(0,0,600,40);

        JLabel title = new JLabel("Ma Super To Do List");
        //title.setBounds(30,5,50,30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        topBar.add(title, BorderLayout.CENTER);

        ImageIcon imgup = new ImageIcon("images/icon1.png");
        Image imgu = imgup.getImage();
        Image imgrup = imgu.getScaledInstance(60,50,Image.SCALE_SMOOTH);
        ImageIcon iconup = new ImageIcon(imgrup);

        JButton closeBtn = new JButton(iconup);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("Arial", Font.BOLD, 16));
        closeBtn.setBackground(new Color(255, 87, 87));
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setPreferredSize(new Dimension(40, 30));
        closeBtn.addActionListener(e -> System.exit(0));
        closeBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
               // super.mouseEntered(e);

            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
            }
        });
        topBar.add(closeBtn, BorderLayout.EAST);

        //mainPanel.add(topBar, BorderLayout.NORTH);
        this.add(topBar, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setOpaque(false);

        taskField = new JTextField("Ecrire ici");
        taskField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        taskField.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        taskField.setBackground(new Color(255, 255, 255));
        taskField.setForeground(Color.DARK_GRAY);

        JButton addButton = new JButton("Ajouter");
        addButton.setBackground(new Color(50, 150, 250));
        addButton.setFont(new Font("Arial",Font.BOLD,14));
        addButton.setForeground(Color.WHITE);
       // addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
       // addButton.setPreferredSize(new Dimension(50, 40));
        addButton.addActionListener(e -> addTask());

        //inputPanel.setPreferredSize(new Dimension(600,40));
        inputPanel.add(taskField,BorderLayout.CENTER);  //Zone de texte au centre
        inputPanel.add(addButton,BorderLayout.EAST);  //Bouton a droite

        //mainPanel.setLayout(new FlowLayout());
        mainPanel.add(inputPanel,BorderLayout.NORTH);

        taskPanel = new JPanel();
        //taskPanel.setOpaque(false);
        taskPanel.setLayout(new BoxLayout(taskPanel,BoxLayout.Y_AXIS));  //taches en colonne

        JScrollPane scrollPane = new JScrollPane(taskPanel);  //Permet de defiler s'il y'a beaucoup de taches
       // scrollPane.setBorder(null);
        //scrollPane.setOpaque(false);
        //scrollPane.getViewport().setOpaque(false);
        mainPanel.add(scrollPane,BorderLayout.CENTER);

        this.add(mainPanel, BorderLayout.CENTER);

        //Bas de page: boutons sauvegarder , garder et effacer
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,10));
        bottomPanel.setBackground(Color.decode("#167c51"));
        JButton saveButton = new JButton("\uD83D\uDCBE Sauvegarder");
        saveButton.addActionListener(e->sauvegarder());
        JButton loadButton = new JButton("\uD83D\uDCC2 charger");
        loadButton.addActionListener(e->charger());
        JButton clearButton = new JButton("\uD83E\uDDF9 Tout Effacer");
        clearButton.addActionListener(e->toutEffacer());

        bottomPanel.add(loadButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(clearButton);
        this.add(bottomPanel,BorderLayout.SOUTH);
    }

    //Ajouter une nouvelle tache
    private void addTask() {
        String texte = taskField.getText().trim(); //Recupere et nettoie le texte
        if(!texte.isEmpty()) {
            TaskItem task = new TaskItem(texte); //creation d'un objet task
            tasks.add(task); //ajoute a la liste
            taskPanel.add(task.getPanel()); //Ajoute l'affichage a l'ecran
            taskField.setText(""); //Vide le champs
            refresList(); //rafraichit l'affichage
        }
    }

    //Mise a jour de l'affichage
    private void refresList() {
        taskPanel.revalidate();//Redessine les composants
        taskPanel.repaint();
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
            taskPanel.removeAll(); //vide l'ecran
            tasks.clear(); //vide la memoire
            String line;
            while ((line = br.readLine()) != null){
                TaskItem task = new TaskItem(line);
                tasks.add(task);
                taskPanel.add(task.getPanel());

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
            taskPanel.removeAll();
            refresList();
        }

    }

    private void setupButton(JButton btn, Color color) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.PLAIN, 10));
        btn.setBackground(color);
        //btn.setPreferredSize(new Dimension(40, 30));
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
            panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,3));
            panel.setMaximumSize(new Dimension( Integer.MAX_VALUE,40));
            panel.setBackground(Color.decode("#165b7c"));

            label = new JLabel(texte);
            label.setFont(new Font("segoe UI",Font.PLAIN,20));
            panel.add(label,BorderLayout.CENTER);
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,5,5));

            ImageIcon imgup = new ImageIcon("images/icon2.png");
            Image imgu = imgup.getImage();
            Image imgrup = imgu.getScaledInstance(60,50,Image.SCALE_SMOOTH);
            ImageIcon iconup = new ImageIcon(imgrup);

            JButton buttonEdit = new JButton(/*iconup*/);
            buttonEdit.setText(/*"modifier"*/"Edit");
            buttonEdit.addActionListener(e->modifier());

            ImageIcon imgdel = new ImageIcon("images/icon7.jpg");
            Image img = imgdel.getImage();
            Image imgrd = img.getScaledInstance(60,50,Image.SCALE_SMOOTH);
            ImageIcon icondel = new ImageIcon(imgrd);

            JButton buttonDelete = new JButton(/*icondel*/);
            buttonDelete.setText(/*"Supprimer"*/"Sup");
            setupButton(buttonEdit, new Color(255, 193, 7));
            setupButton(buttonDelete, new Color(244, 67, 54));
            buttonDelete.addActionListener(e->supprimer());
            buttonPanel.add(buttonDelete);
            buttonPanel.add(buttonEdit);
            panel.add(buttonPanel,BorderLayout.EAST);
        }

        public void supprimer() {
            int ans = JOptionPane.showConfirmDialog(taskPanel,"Voulez vous vraiment supprimer?","Confirmation",JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                tasks.remove(this);
                taskPanel.remove(panel);
                refresList();
            }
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
        private void setupButton(JButton btn, Color color) {
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setBackground(color);
            btn.setPreferredSize(new Dimension(70, 30));
        }
    }



  /*  private void addTask() {
        String text = taskField.getText().trim();
        if (!text.isEmpty()) {
            TaskItem item = new TaskItem(text);
            tasks.add(item);
            taskPanel.add(item);
            taskPanel.revalidate();
            taskField.setText("");
        }
    }

    class TaskItem extends JPanel {
        private JLabel label;

        public TaskItem(String task) {
            this.setLayout(new BorderLayout(10, 10));
            this.setBackground(new Color(255, 255, 255));
            this.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    new EmptyBorder(10, 10, 10, 10)
            ));

            label = new JLabel(task);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 16));

            JButton editBtn = new JButton("✏");
            JButton deleteBtn = new JButton("🗑");

            setupButton(editBtn, new Color(255, 193, 7));
            setupButton(deleteBtn, new Color(244, 67, 54));

            editBtn.addActionListener(e -> {
                String newText = JOptionPane.showInputDialog("Modifier la tâche :", label.getText());
                if (newText != null && !newText.trim().isEmpty()) {
                    label.setText(newText.trim());
                }
            });

            deleteBtn.addActionListener(e -> {
                tasks.remove(this);
                taskPanel.remove(this);
                taskPanel.revalidate();
                taskPanel.repaint();
            });

            JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
            btnPanel.setOpaque(false);
            btnPanel.add(editBtn);
            btnPanel.add(deleteBtn);

            this.add(label, BorderLayout.CENTER);
            this.add(btnPanel, BorderLayout.SOUTH);
        }

        private void setupButton(JButton btn, Color color) {
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            btn.setBackground(color);
            btn.setPreferredSize(new Dimension(40, 30));
        }
        // public JPanel getPanel() {return panel;}
    }*/




}
