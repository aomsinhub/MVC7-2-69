package view;

import controller.AuthController;
import javax.swing.*;

public class LoginView extends JFrame {

    public LoginView() {
        setTitle("Login");
        setSize(300,200);
        setLayout(null);

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton login = new JButton("Login");

        user.setBounds(80,30,140,25);
        pass.setBounds(80,70,140,25);
        login.setBounds(100,110,100,30);

        add(user); add(pass); add(login);

        login.addActionListener(e -> {
            if (AuthController.login(user.getText(), new String(pass.getPassword()))) {
                new HomeView(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Login failed");
            }
        });

        setVisible(true);
    }
}
