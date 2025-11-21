import java.util.ArrayList;
import java.util.List;

/**
 * Класс магазина хот-догов для учета покупок
 * Рефакторинг: добавлено использование репозитория компонентов
 */
public class HotDogShop {
    private final List<Order> orders;
    private final ComponentRepository componentRepository; // Рефакторинг: добавлен репозиторий

    /**
     * Конструктор магазина
     */
    public HotDogShop() {
        this.orders = new ArrayList<>();
        this.componentRepository = new ComponentRepository(); // Рефакторинг: инициализация репозитория
    }

    /**
     * Продажа хот-дога
     * @param variant вариант хот-дога
     * @param price базовая цена
     */
    public void sellHotDog(HotDogVariant variant, double price) {
        HotDog hotDog = new HotDog(variant, price);
        Order order = new Order();
        order.addHotDog(hotDog);
        orders.add(order);
        System.out.println("Prodan: " + hotDog);
        
        // Рефакторинг: добавляем компоненты хот-дога в репозиторий
        for (Component component : hotDog.getComponents()) {
            componentRepository.add(component);
        }
    }

    /**
     * Продажа отдельного компонента
     * @param component компонент для продажи
     */
    public void sellComponent(Component component) {
        Order order = new Order();
        order.addComponent(component);
        orders.add(order);
        componentRepository.add(component); // Рефакторинг: добавляем в репозиторий
        System.out.println("Prodan komponent: " + component);
    }

    /**
     * Получить общую сумму всех заказов
     * @return общая сумма
     */
    public double getTotalSum() {
        return orders.stream().mapToDouble(Order::getTotal).sum();
    }

    /**
     * Получить количество полных заказов (с хот-догами)
     * @return количество полных заказов
     */
    public int getFullOrderCount() {
        return (int) orders.stream().filter(Order::isFullOrder).count();
    }

    /**
     * Получить среднюю стоимость заказов
     * @return средняя стоимость
     */
    public double getAverageOrder() {
        if (orders.isEmpty()) {
            return 0;
        }
        return getTotalSum() / orders.size();
    }

    /**
     * Получить список всех заказов
     * @return список заказов
     */
    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    // Рефакторинг: добавлены методы для работы с репозиторием компонентов
    
    /**
     * Получить репозиторий компонентов
     * @return репозиторий компонентов
     */
    public ComponentRepository getComponentRepository() {
        return componentRepository;
    }

    /**
     * Получить все компоненты из репозитория
     * @return список всех компонентов
     */
    public List<Component> getAllComponents() {
        return componentRepository.getAll();
    }

    /**
     * Найти компоненты по типу (булки, сосиски, соусы)
     * @param clazz класс компонента для поиска
     * @return список компонентов указанного типа
     */
    public List<Component> findComponentsByType(Class<? extends Component> clazz) {
        List<Component> result = new ArrayList<>();
        for (Component component : componentRepository.getAll()) {
            if (clazz.isInstance(component)) {
                result.add(component);
            }
        }
        return result;
    }
}