package view;

import controller.PoliticianController;
import java.awt.Font;
import javax.swing.*;
import model.Politician; 
import model.Promise; 

public class PoliticianDetailView extends JFrame {

    public PoliticianDetailView(Politician p, boolean isAdmin) {
        setTitle("รายละเอียดนักการเมือง");
        setSize(500, 450);
        setLayout(null);

        JLabel name = new JLabel(p.name + " - " + p.party);
        name.setFont(new Font("Tahoma", Font.BOLD, 16));
        name.setBounds(20, 20, 450, 30);
        add(name);

        DefaultListModel<Promise> model = new DefaultListModel<>();
        for (Promise pr : PoliticianController.getPromisesByPolitician(p.id)) {
            model.addElement(pr);
        }

        JList<Promise> list = new JList<>(model);
    
        
        JScrollPane sp = new JScrollPane(list);
        sp.setBounds(20, 60, 440, 250);
        add(sp);

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Promise pr = list.getSelectedValue();
                if (pr != null) {
                    new PromiseDetailView(pr, isAdmin);
                    dispose();
                }
            }
        });


        JButton btnHome = new JButton("กลับหน้าหลัก");
        btnHome.setBounds(20, 330, 150, 40); 
        btnHome.addActionListener(e -> {
            new HomeView(isAdmin); 
            dispose();             
        });
        add(btnHome);


        setLocationRelativeTo(null); 
        setVisible(true);
    }
}