package view;

import controller.PromiseController;
import javax.swing.*;
import model.Promise;

public class UpdatePromiseView extends JFrame {

    public UpdatePromiseView(Promise p, boolean isAdmin) {
        setTitle("อัปเดตความคืบหน้า");
        setSize(400,250);
        setLayout(null);

        JLabel dateLabel = new JLabel("วันที่:");
        JTextField dateField = new JTextField();
        JLabel detailLabel = new JLabel("รายละเอียด:");
        JTextArea detailArea = new JTextArea();

        JButton save = new JButton("บันทึก");

        dateLabel.setBounds(20,20,80,25);
        dateField.setBounds(100,20,200,25);
        detailLabel.setBounds(20,60,80,25);
        detailArea.setBounds(100,60,200,80);
        save.setBounds(140,160,100,30);

        save.addActionListener(e -> {
            PromiseController.addUpdate(p, dateField.getText(), detailArea.getText());
            new PromiseDetailView(p, isAdmin);
            dispose();
        });

        add(dateLabel);
        add(dateField);
        add(detailLabel);
        add(detailArea);
        add(save);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
