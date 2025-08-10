package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatriceBasique extends JFrame {
    JPanel container = new JPanel();
    private String[] tab_string = {"1","2","3","4","5","6","7","8","9","0",".","=","C","+","-","*","/"} ;
    private JButton[] tab_Button = new JButton[tab_string.length];
    private JLabel ecran;
    private double chiffre1;
    private boolean clicOperateur=false,update=false;
    private Dimension dim = new Dimension(50,40);
    private Dimension dim2 = new Dimension(50,31);
    private String operateur;

    public CalculatriceBasique(){
        this.setTitle("calculatrice basic");
        this.setSize(250,260);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponent();
        this.setContentPane(container);
        this.setVisible(true);
    }

    private void initComponent() {
        ecran= new  JLabel("0");
        ecran.setFont(new Font("Arial",Font.BOLD,12));
        ecran.setHorizontalAlignment(JLabel.RIGHT);
        ecran.setPreferredSize(new Dimension(220,20));
        JPanel operateur = new JPanel();
        operateur.setPreferredSize(new Dimension(55,225));
        JPanel chiffre = new JPanel();
        chiffre.setPreferredSize(new Dimension(165,225));
        JPanel panEcran = new JPanel();
        panEcran.setPreferredSize(new Dimension(220,30));
        //Parcours du tableau pour creer les boutons
        for(int i=0;i<tab_string.length;i++){
            tab_Button[i] = new JButton(tab_string[i]);
            tab_Button[i].setPreferredSize(dim);
            switch (i){
                case 11:
                    tab_Button[i].addActionListener(new EgalListener());
                    chiffre.add(tab_Button[i]);
                    break;
                case 12:
                    tab_Button[i].setForeground(Color.RED);
                    tab_Button[i].addActionListener(new ResetListener());
                    operateur.add(tab_Button[i]);
                    break;
                case 13:
                    tab_Button[i].addActionListener(new PlusListener());
                    tab_Button[i].setPreferredSize(dim2);
                    operateur.add(tab_Button[i]);
                    break;
                case 14:
                    tab_Button[i].addActionListener(new MoinsListener());
                    tab_Button[i].setPreferredSize(dim2);
                    operateur.add(tab_Button[i]);
                    break;
                case 15:
                    tab_Button[i].addActionListener(new MultiListener());
                    tab_Button[i].setPreferredSize(dim2);
                    operateur.add(tab_Button[i]);
                    break;
                case 16:
                    tab_Button[i].addActionListener(new DivListener());
                    tab_Button[i].setPreferredSize(dim2);
                    operateur.add(tab_Button[i]);
                    break;
                default:
                    chiffre.add(tab_Button[i]);
                    tab_Button[i].addActionListener(new ChiffreListener());
                    break;

            }
        }
        panEcran.add(ecran);
        panEcran.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        container.add(ecran,BorderLayout.NORTH);
        container.add(chiffre,BorderLayout.CENTER);
        container.add(operateur,BorderLayout.EAST);
    }

    private void calcul(){
        if(operateur.equals("+")){
            chiffre1 = chiffre1 + Double.valueOf(ecran.getText()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if(operateur.equals("-")){
            chiffre1 = chiffre1 - Double.valueOf(ecran.getText()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if(operateur.equals("*")){
            chiffre1 = chiffre1 * Double.valueOf(ecran.getText()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if(operateur.equals("/")){
            try{
                    chiffre1 = chiffre1 / Double.valueOf(ecran.getText()).doubleValue();
                    ecran.setText(String.valueOf(chiffre1));
            }catch (ArithmeticException e){
                ecran.setText("0");
            }
        }
    }

    public class ChiffreListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //Affichaage du chiffrenadditionnel dans le label
            String str = ((JButton)e.getSource()).getText();
            if(update){
                update = false;
            }
            else {
                if(!ecran.getText().equals("0")){
                    str = ecran.getText() + str;
                }
                ecran.setText(str);
            }
        }
    }

    public class EgalListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
             calcul();
             update=true;
             clicOperateur=false;
        }
    }

    class PlusListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            if (clicOperateur){
                calcul();
                ecran.setText(String.valueOf(chiffre1));
            }
            else {
                chiffre1 = Double.valueOf(ecran.getText()).doubleValue();
                clicOperateur=true;
            }
            operateur="+";
            update=true;
        }
    }

    public class MoinsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (clicOperateur){
                calcul();
                ecran.setText(String.valueOf(chiffre1));
            }
            else {
                chiffre1 = Double.valueOf(ecran.getText()).doubleValue();
                clicOperateur=true;
            }
            operateur="-";
            update=true;

        }
    }

    public class MultiListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            if (clicOperateur){
                calcul();
                ecran.setText(String.valueOf(chiffre1));
            }
            else {
                chiffre1 = Double.valueOf(ecran.getText()).doubleValue();
                clicOperateur=true;
            }
            operateur="*";
            update=true;
        }
    }

    public class DivListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (clicOperateur){
                calcul();
                ecran.setText(String.valueOf(chiffre1));
            }
            else {
                chiffre1 = Double.valueOf(ecran.getText()).doubleValue();
                clicOperateur=true;
            }
            operateur="/";
            update=true;
        }
    }

    public class ResetListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
           clicOperateur = false;
           update= true;
           chiffre1 = 0;
           operateur= "";
           ecran.setText("");
        }
    }



}




