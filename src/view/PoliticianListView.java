package view;

import data.CSVDatabase;
import java.awt.BorderLayout;
import javax.swing.*;
import model.Politician;

public class PoliticianListView extends JFrame {

    public PoliticianListView(boolean isAdmin) {
        setTitle("นักการเมือง");
        setSize(400, 350);
        setLayout(new BorderLayout());

        DefaultListModel<Politician> model = new DefaultListModel<>();
        for (Politician p : CSVDatabase.loadPoliticians()) {
            model.addElement(p);
        }

        JList<Politician> list = new JList<>(model);
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Politician p = list.getSelectedValue();
                if (p != null) {
                    new PoliticianDetailView(p, isAdmin);
                    dispose();
                }
            }
        });

        add(new JScrollPane(list), BorderLayout.CENTER);

        JButton btnHome = new JButton("กลับหน้าหลัก");
        btnHome.addActionListener(e -> {
            new HomeView(isAdmin);
            dispose();
        });
        add(btnHome, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
