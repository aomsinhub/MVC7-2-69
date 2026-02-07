package view;

import javax.swing.*;

public class HomeView extends JFrame {

    public HomeView(boolean isAdmin) {
        setTitle("Home");
        setSize(400,200);
        setLayout(null);

        JButton promises = new JButton("รวมคำสัญญา");
        JButton politicians = new JButton("นักการเมือง");

        promises.setBounds(50,60,130,40);
        politicians.setBounds(210,60,130,40);

        promises.addActionListener(e -> {
            new PromiseListView(isAdmin);
            dispose();
        });

        politicians.addActionListener(e -> {
            new PoliticianListView(isAdmin);
            dispose();
        });

        add(promises); add(politicians);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
