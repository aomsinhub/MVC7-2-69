package view;

import data.CSVDatabase;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import model.Promise;

public class PromiseListView extends JFrame {

    public PromiseListView(boolean isAdmin) {
        setTitle("รวมคำสัญญา");
        setSize(500,400);

        setLayout(new BorderLayout());

        DefaultListModel<Promise> model = new DefaultListModel<>();
        List<Promise> promises = CSVDatabase.loadPromises();
        for (Promise p : promises) {
            model.addElement(p);
        }

        JList<Promise> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Promise p = list.getSelectedValue();
                if (p != null) {
                    new PromiseDetailView(p, isAdmin);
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