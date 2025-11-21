import java.util.List;

/**
 * Демонстрационное консольное приложение для учета покупок хот-догов
 */
public class Main {
    /**
     * Основной метод приложения
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        HotDogShop shop = new HotDogShop();

        System.out.println("=== Uchet pokupok hot-dogov ===\n");

        // 3. Продать каждый вид хот-дога
        System.out.println("1. Perodaja hot-dogov:");
        shop.sellHotDog(HotDogVariant.HUNTER_DOG, 50);
        shop.sellHotDog(HotDogVariant.MASTER_DOG, 60);
        shop.sellHotDog(HotDogVariant.BERLINKA, 70);

        // 2. Продажа компонентов отдельно
        System.out.println("\n2. Prodaja komponentiv otdelno:");
        shop.sellComponent(new Bun("Pshenichnaya", 30));
        shop.sellComponent(new Sausage("Ohotnichnaya", 80));
        shop.sellComponent(new Sauce("Gorhichniy", 10));

        // Вывод результатов
        System.out.println("\n3.Resultati ucheta:");
        // 4. Подсчитать общую сумму всех заказов
        System.out.printf("Obchaya cumma vsex zakazov: %.2f rub.%n", shop.getTotalSum());
        
        // 5. Подсчитать количество полных заказов
        System.out.printf("Kolichestvo polnih zakazov (s hot-dogami): %d%n", shop.getFullOrderCount());
        
        // 6. Подсчитать среднюю стоимость заказов
        System.out.printf("Crednaya stoimost zakazov: %.2f rub.%n", shop.getAverageOrder());

        // Дополнительная информация
        System.out.println("\n4. Detalizaziy zakazov:");
        List<Order> orders = shop.getOrders();
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.printf("Zakaz #%d: %.2f rub. (%s)%n", 
                i + 1, 
                order.getTotal(),
                order.isFullOrder() ? "Polniy" : "Komponenti");
        }
    }
}