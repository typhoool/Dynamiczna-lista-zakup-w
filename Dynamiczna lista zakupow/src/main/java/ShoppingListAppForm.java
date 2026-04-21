import javax.swing.*;

public class ShoppingListAppForm {
    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;

    private DefaultListModel<String> listModel;

    public ShoppingListAppForm() {
// Inicjalizacja modelu
        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

// Dodawanie elementu
        addButton.addActionListener(e -> {
            String text = itemInput.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });

// Usuwanie zaznaczonego elementu
        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Nie zaznaczono elementu!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Lista zakupów");
            ShoppingListAppForm app = new ShoppingListAppForm();
            frame.setContentPane(app.mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}