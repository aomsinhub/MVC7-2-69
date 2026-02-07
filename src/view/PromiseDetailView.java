package view;

import data.CSVDatabase;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import model.*;

public class PromiseDetailView extends JFrame {

    public PromiseDetailView(Promise p, boolean isAdmin) {
        setTitle("รายละเอียดคำสัญญา");
        setSize(600, 500);
        setLayout(null);

        JLabel lblDesc = new JLabel("คำสัญญา: " + p.description);
        lblDesc.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblDesc.setBounds(20, 20, 550, 30);
        add(lblDesc);

        JLabel lblStatus = new JLabel("สถานะ: " + p.status);
        lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblStatus.setForeground(Color.BLUE);
        lblStatus.setBounds(20, 50, 200, 30);
        add(lblStatus);

        JLabel lblDate = new JLabel("วันที่ประกาศ: " + p.date);
        lblDate.setBounds(250, 50, 200, 30);
        add(lblDate);

        JLabel lblHistory = new JLabel("ประวัติความคืบหน้า:");
        lblHistory.setBounds(20, 90, 200, 20);
        add(lblHistory);

        DefaultListModel<String> model = new DefaultListModel<>();
        List<PromiseUpdate> updates = CSVDatabase.loadUpdates(p.id);
        if (updates.isEmpty()) {
            model.addElement("-- ยังไม่มีความคืบหน้า --");
        } else {
            for (PromiseUpdate u : updates) {
                model.addElement("[" + u.date + "] " + u.detail);
            }
        }

        JList<String> list = new JList<>(model);
        JScrollPane sp = new JScrollPane(list);
        sp.setBounds(20, 120, 540, 250);
        add(sp);

        int btnY = 400;

        JButton btnHome = new JButton("กลับหน้าหลัก");
        btnHome.setBounds(20, btnY, 120, 30);
        btnHome.addActionListener(e -> {
            new HomeView(isAdmin);
            dispose();
        });
        add(btnHome);

        if (isAdmin && !p.status.equals("เงียบหาย")) {
            JButton update = new JButton("อัปเดตความคืบหน้า");
            update.setBounds(380, btnY, 180, 30);
            update.addActionListener(e -> {
                new UpdatePromiseView(p, isAdmin);
                dispose();
            });
            add(update);
        }

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
