import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Графический интерфейс для управления магазином хот-догов
 * Реализован с использованием Java Swing
 */
public class HotDogShopGUI extends JFrame {
    private HotDogShop shop;
    private JTable componentsTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> componentTypeCombo;
    private JTextField nameField;
    private JTextField priceField;
    private JLabel totalSumLabel;
    private JLabel orderCountLabel;
    private JLabel averageOrderLabel;

    public HotDogShopGUI() {
        shop = new HotDogShop();
        initializeUI();
        loadComponentsData();
        updateStatistics();
    }

    private void initializeUI() {
        setTitle("Hot Dog Shop Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Создание панелей
        JPanel inputPanel = createInputPanel();
        JPanel tablePanel = createTablePanel();
        JPanel statsPanel = createStatsPanel();
        JPanel hotDogPanel = createHotDogPanel();

        // Компоновка интерфейса
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.add(inputPanel);
        topPanel.add(hotDogPanel);

        add(topPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(statsPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setSize(800, 600);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Управление компонентами"));

        // Поля ввода
        panel.add(new JLabel("Тип компонента:"));
        componentTypeCombo = new JComboBox<>(new String[]{"Булка", "Сосиска", "Соус"});
        panel.add(componentTypeCombo);

        panel.add(new JLabel("Название:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Цена:"));
        priceField = new JTextField();
        panel.add(priceField);

        // Кнопки управления
        JButton addButton = new JButton("Добавить");
        JButton updateButton = new JButton("Обновить");
        JButton deleteButton = new JButton("Удалить");
        JButton clearButton = new JButton("Очистить");

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);

        // Обработчики событий
        addButton.addActionListener(new AddComponentListener());
        updateButton.addActionListener(new UpdateComponentListener());
        deleteButton.addActionListener(new DeleteComponentListener());
        clearButton.addActionListener(new ClearComponentsListener());

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Список компонентов"));

        // Модель таблицы
        String[] columns = {"ID", "Тип", "Название", "Цена"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        componentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(componentsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Статистика магазина"));

        totalSumLabel = new JLabel("Общая сумма: 0.00 руб.");
        orderCountLabel = new JLabel("Полных заказов: 0");
        averageOrderLabel = new JLabel("Средний заказ: 0.00 руб.");

        panel.add(totalSumLabel);
        panel.add(orderCountLabel);
        panel.add(averageOrderLabel);

        return panel;
    }

    private JPanel createHotDogPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Продажа хот-догов"));

        JComboBox<String> hotDogCombo = new JComboBox<>(new String[]{
            "Охотничий", "Мастер Дог", "Берлинка"
        });
        JTextField priceField = new JTextField(10);
        JButton sellButton = new JButton("Продать хот-дог");

        panel.add(new JLabel("Тип хот-дога:"));
        panel.add(hotDogCombo);
        panel.add(new JLabel("Базовая цена:"));
        panel.add(priceField);
        panel.add(sellButton);

        sellButton.addActionListener(e -> {
            try {
                String selected = (String) hotDogCombo.getSelectedItem();
                HotDogVariant variant;
                switch (selected) {
                    case "Охотничий": variant = HotDogVariant.HUNTER_DOG; break;
                    case "Мастер Дог": variant = HotDogVariant.MASTER_DOG; break;
                    case "Берлинка": variant = HotDogVariant.BERLINKA; break;
                    default: variant = HotDogVariant.HUNTER_DOG;
                }
                
                double price = Double.parseDouble(priceField.getText());
                shop.sellHotDog(variant, price);
                loadComponentsData();
                updateStatistics();
                JOptionPane.showMessageDialog(this, 
                    "Хот-дог " + variant.getName() + " продан!", 
                    "Успех", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Введите корректную цену!", 
                    "Ошибка", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private void loadComponentsData() {
        tableModel.setRowCount(0);
        List<Component> components = shop.getAllComponents();
        
        for (int i = 0; i < components.size(); i++) {
            Component component = components.get(i);
            String type = getComponentType(component);
            String name = component.getName();
            double price = component.getPrice();
            
            tableModel.addRow(new Object[]{i, type, name, String.format("%.2f руб.", price)});
        }
    }

    private String getComponentType(Component component) {
        if (component instanceof Bun) return "Булка";
        if (component instanceof Sausage) return "Сосиска";
        if (component instanceof Sauce) return "Соус";
        return "Неизвестно";
    }

    private void updateStatistics() {
        totalSumLabel.setText(String.format("Общая сумма: %.2f руб.", shop.getTotalSum()));
        orderCountLabel.setText(String.format("Полных заказов: %d", shop.getFullOrderCount()));
        averageOrderLabel.setText(String.format("Средний заказ: %.2f руб.", shop.getAverageOrder()));
    }

    // Классы-обработчики событий
    private class AddComponentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String type = (String) componentTypeCombo.getSelectedItem();
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                        "Введите название компонента!", 
                        "Ошибка", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Component component = createComponent(type, name, price);
                shop.sellComponent(component);
                
                loadComponentsData();
                updateStatistics();
                clearInputFields();
                
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Компонент добавлен!", 
                    "Успех", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Введите корректную цену!", 
                    "Ошибка", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }

        private Component createComponent(String type, String name, double price) {
            switch (type) {
                case "Булка": return new Bun(name, price);
                case "Сосиска": return new Sausage(name, price);
                case "Соус": return new Sauce(name, price);
                default: throw new IllegalArgumentException("Неизвестный тип компонента");
            }
        }
    }

    private class UpdateComponentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = componentsTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Выберите компонент для обновления!", 
                    "Ошибка", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                String type = (String) componentTypeCombo.getSelectedItem();
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                        "Введите название компонента!", 
                        "Ошибка", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Component newComponent = createComponent(type, name, price);
                ComponentRepository repository = shop.getComponentRepository();
                
                if (repository.update(selectedRow, newComponent)) {
                    loadComponentsData();
                    updateStatistics();
                    clearInputFields();
                    
                    JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                        "Компонент обновлен!", 
                        "Успех", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
                    
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Введите корректную цену!", 
                    "Ошибка", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }

        private Component createComponent(String type, String name, double price) {
            switch (type) {
                case "Булка": return new Bun(name, price);
                case "Сосиска": return new Sausage(name, price);
                case "Соус": return new Sauce(name, price);
                default: throw new IllegalArgumentException("Неизвестный тип компонента");
            }
        }
    }

    private class DeleteComponentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = componentsTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Выберите компонент для удаления!", 
                    "Ошибка", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            int result = JOptionPane.showConfirmDialog(HotDogShopGUI.this, 
                "Вы уверены, что хотите удалить выбранный компонент?", 
                "Подтверждение удаления", 
                JOptionPane.YES_NO_OPTION);

            if (result == JOptionPane.YES_OPTION) {
                ComponentRepository repository = shop.getComponentRepository();
                if (repository.remove(selectedRow)) {
                    loadComponentsData();
                    updateStatistics();
                    JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                        "Компонент удален!", 
                        "Успех", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }

    private class ClearComponentsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int result = JOptionPane.showConfirmDialog(HotDogShopGUI.this, 
                "Вы уверены, что хотите очистить все компоненты?", 
                "Подтверждение очистки", 
                JOptionPane.YES_NO_OPTION);

            if (result == JOptionPane.YES_OPTION) {
                ComponentRepository repository = shop.getComponentRepository();
                repository.clear();
                loadComponentsData();
                updateStatistics();
                JOptionPane.showMessageDialog(HotDogShopGUI.this, 
                    "Все компоненты очищены!", 
                    "Успех", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void clearInputFields() {
        nameField.setText("");
        priceField.setText("");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new HotDogShopGUI().setVisible(true);
        });
    }
}