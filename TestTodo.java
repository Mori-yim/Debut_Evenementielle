package graphic;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class

TestTodo extends JFrame {

    private static JPanel taskPanel;
    JLabel lblMinimize,lblClose;
    private JTextField tTache;
    private JPanel container = new JPanel();
    private static List<TaskTodo> taskList = new ArrayList<TaskTodo>();

    public TestTodo(){
        this.setTitle("TodoList");
        this.setUndecorated(true);
        this.setSize(600,600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);


        this.setContentPane(container);
        initComponent();
        this.setVisible(true);
    }

        private void initComponent() {
        container.setLayout(new BorderLayout());
        //container.setBorder(BorderFactory.createLineBorder(Color.RED,2));

            JPanel topbar = new JPanel();
            topbar.setLayout(null);
            topbar.setPreferredSize(new Dimension(600,30));
            // Ajout de boutons custom de fermeture et réduction
            lblClose = new JLabel("✕");
            lblClose.setBounds(580, 5, 20, 20);
            lblClose.setForeground(Color.RED);
            lblClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
            topbar.add(lblClose);

            lblMinimize = new JLabel("—");
            lblMinimize.setBounds(550, 5, 20, 20);
            lblMinimize.setForeground(Color.GRAY);
            lblMinimize.setCursor(new Cursor(Cursor.HAND_CURSOR));
            topbar.add(lblMinimize);

        JPanel mainPanel = new JPanel();
        mainPanel.setPreferredSize(new Dimension(550,500));
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        JPanel inputPanel = new JPanel();
        inputPanel.setPreferredSize(new Dimension(500,100));
        //inputPanel.setLayout(new BorderLayout());
            JLabel title = new JLabel("To Do List");
            title.setPreferredSize(new Dimension(500,30));
            title.setFont(new Font("Arial",Font.BOLD,25));
        tTache = new JTextField();
        tTache.setPreferredSize(new Dimension(400,40));
        tTache.setBackground(Color.white);

        JButton addButton = new JButton("Ajouter");
        addButton.setPreferredSize(new Dimension(90,30));
        addButton.setBackground(Color.decode("#148253"));
        addButton.setForeground(Color.white);
        addButton.setBorder(new LineBorder(Color.decode("#148253"),2,true));
        //addButton.setBorder((Border) new RoundedButton("Add"));
           // new RoundedButton(addButton);
        //addButton.setBorder((Border) new Round("Ajouter"));
        addButton.addActionListener(e->ajouterTache());
        inputPanel.add(title);
        inputPanel.add(tTache);
        inputPanel.add(addButton);
        mainPanel.add(inputPanel,BorderLayout.NORTH);

        taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel,BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(taskPanel);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setPreferredSize(new Dimension(500,400));
        scrollPane.setBackground(Color.red);
        mainPanel.add(scrollPane);


        // Actions custom boutons
            lblClose.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    System.exit(0);
                }
            });
            lblMinimize.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    setState(Frame.ICONIFIED);
                }
            });


        container.add(topbar,BorderLayout.NORTH);
        container.add(mainPanel,BorderLayout.CENTER);

    }

    private void ajouterTache() {
        String line = tTache.getText();
        if (line.isEmpty())
            JOptionPane.showMessageDialog(this, "Veuillez entrer une tache");
        if(!line.isEmpty()){
            TaskTodo task = new  TaskTodo(line);
           taskList.add(task);
           taskPanel.add(task.getPanel());
           tTache.setText("");
           taskPanel.revalidate();
           //taskPanel.repaint();


        }
    }

    public static JPanel getTaskPanel() {
        return taskPanel;
    }

    public static List<TaskTodo> getTaskList() {
        return taskList;
    }

    private void supp(){
        taskList.remove(this);
    }

}
