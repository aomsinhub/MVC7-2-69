import java.awt.*;
import javax.swing.*;
import view.*;

public class Main {

    public static void main(String[] args) {
        //font ไทย
        setUIFont(new Font("Tahoma", Font.PLAIN, 14));

        SwingUtilities.invokeLater(() -> {
            Object[] options = {"Admin", "บุคคลธรรมดา"};
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "เลือกผู้ใช้งาน",
                    "Start",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                new LoginView(); 
            }else {
                new HomeView(false);
            }
        });
    }

    private static void setUIFont(Font font) {
        UIDefaults defaults = UIManager.getLookAndFeelDefaults();

        for (Object key : defaults.keySet().toArray()) {
            Object value = defaults.get(key);
            if (value instanceof Font) {
                UIManager.put(key, font);
            }
        }
    }

}
