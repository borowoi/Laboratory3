import javax.swing.*;

/**
 * Главный класс приложения с выбором режима запуска
 */
public class Main {
    /**
     * Основной метод приложения
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Если есть аргументы командной строки, запускаем консольную версию
        if (args.length > 0 && args[0].equals("--console")) {
            runConsoleVersion();
        } else {
            runGUIversion();
        }
    }

    private static void runConsoleVersion() {
        HotDogShop shop = new HotDogShop();

        System.out.println("=== Uchet pokupok hot-dogov ===\n");

        // 1. Продать каждый вид хот-дога
        System.out.println("1. Prodaja hot-dogov:");
        shop.sellHotDog(HotDogVariant.HUNTER_DOG, 50);
        shop.sellHotDog(HotDogVariant.MASTER_DOG, 60);
        shop.sellHotDog(HotDogVariant.BERLINKA, 70);

        // 2. Продажа компонентов отдельно
        System.out.println("\n2. Prodaja komponentov otdelno:");
        shop.sellComponent(new Bun("Pshenichnaya", 30));
        shop.sellComponent(new Sausage("Ohotnichaya", 80));
        shop.sellComponent(new Sauce("Gorchichniy", 10));

        // 3. Демонстрация работы с репозиторием компонентов
        System.out.println("\n3. Rabota s repozitoriem komponentov:");
        ComponentRepository repository = shop.getComponentRepository();
        
        System.out.println("Vsego komponentov v repozitorii: " + repository.size());
        
        // Добавление нового компонента
        Component newSauce = new Sauce("Cheese", 15);
        repository.add(newSauce);
        System.out.println("Dobavlen noviy komponent: " + newSauce);
        
        // Получение компонента по индексу
        Component firstComponent = repository.get(0);
        System.out.println("Perviy komponent v repozitorii: " + firstComponent);
        
        // Удаление компонента
        boolean removed = repository.remove(2);
        System.out.println("Komponent s indeksom 2 udalen: " + removed);
        System.out.println("Komponentov v repozitorii posle udaleniya: " + repository.size());

        // Вывод результатов
        System.out.println("\n4. Resultati ucheta:");
        System.out.printf("Obshaya summa vseh zakazov: %.2f rub.%n", shop.getTotalSum());
        System.out.printf("Kolichestvo polnyh zakazov (s hot-dogami): %d%n", shop.getFullOrderCount());
        System.out.printf("Srednyaya stoimost zakazov: %.2f rub.%n", shop.getAverageOrder());

        // Дополнительная информация
        System.out.println("\n5. Detalizaciya zakazov:");
        java.util.List<Order> orders = shop.getOrders();
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.printf("Zakaz #%d: %.2f rub. (%s)%n", 
                i + 1, 
                order.getTotal(),
                order.isFullOrder() ? "Polniy" : "Komponenty");
        }

        // Демонстрация поиска компонентов по типу
        System.out.println("\n6. Komponenty po tipam:");
        java.util.List<Component> buns = shop.findComponentsByType(Bun.class);
        System.out.println("Bulki (" + buns.size() + "):");
        buns.forEach(bun -> System.out.println("  " + bun));

        java.util.List<Component> sausages = shop.findComponentsByType(Sausage.class);
        System.out.println("Sosiski (" + sausages.size() + "):");
        sausages.forEach(sausage -> System.out.println("  " + sausage));

        java.util.List<Component> sauces = shop.findComponentsByType(Sauce.class);
        System.out.println("Sousy (" + sauces.size() + "):");
        sauces.forEach(sauce -> System.out.println("  " + sauce));
    }

    private static void runGUIversion() {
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