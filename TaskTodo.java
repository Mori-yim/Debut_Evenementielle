package graphic;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TaskTodo {
    private String texte;
    private JPanel panel;
    private JLabel label;

   // TestTodo td = new TestTodo();

    public TaskTodo(String texte){
        this.texte= texte;
        init();
    }

    private void init() {
        panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(500,50));
        panel.setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6"),5));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
        //panel.setBackground(Color.pink);

        label= new JLabel(texte);
        label.setFont(new Font("Arial",Font.BOLD,15));

        JPanel panBouton = new JPanel(new FlowLayout(FlowLayout.RIGHT,5,5));
        JButton bEdit = new JButton("Edit");
        bEdit.setPreferredSize(new Dimension(90,30));
        bEdit.setBackground(Color.green);
        bEdit.setForeground(Color.white);
        bEdit.addActionListener(e->editer());
        JButton bDelete = new JButton("Delete");
        bDelete.setPreferredSize(new Dimension(90,30));
        bDelete.setBackground(Color.red);
        bDelete.setForeground(Color.white);
        bDelete.addActionListener(e->supprimer());
        panBouton.add(bEdit);
        panBouton.add(bDelete);


        panel.add(label,BorderLayout.CENTER);
        panel.add(panBouton,BorderLayout.EAST);

    }

    private void supprimer() {
       List<TaskTodo> task =  TestTodo.getTaskList();
       task.remove(this.panel);
       JPanel pan = TestTodo.getTaskPanel();
       pan.remove(panel);

       pan.revalidate();



    }

    private void editer() {
        String message = JOptionPane.showInputDialog("Modifier la tache",texte);
        if(message!=null && !message.isEmpty()){
            texte=message;
            label.setText(texte);
        }
    }

    public String getTexte() {
        return texte;
    }

    public JPanel getPanel() {
        return panel;
    }

    public JLabel getLabel() {
        return label;
    }
}
