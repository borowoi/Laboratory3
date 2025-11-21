import java.util.ArrayList;
import java.util.List;

/**
 * Класс заказа, содержащий продукты и компоненты
 * Рефакторинг: улучшена типобезопасность и добавлена валидация
 */
public class Order {
    private final List<Object> items;

    /**
     * Конструктор заказа
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    /**
     * Добавить хот-дог в заказ
     * @param hotDog хот-дог для добавления
     */
    public void addHotDog(HotDog hotDog) {
        // Рефакторинг: добавлена проверка null
        if (hotDog == null) {
            throw new IllegalArgumentException("HotDog cannot be null");
        }
        items.add(hotDog);
    }

    /**
     * Добавить компонент в заказ
     * @param component компонент для добавления
     */
    public void addComponent(Component component) {
        // Рефакторинг: добавлена проверка null
        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null");
        }
        items.add(component);
    }

    /**
     * Получить общую сумму заказа
     * @return общая сумма
     */
    public double getTotal() {
        return items.stream()
                .mapToDouble(item -> {
                    if (item instanceof HotDog) {
                        return ((HotDog) item).getTotalPrice();
                    } else if (item instanceof Component) {
                        return ((Component) item).getPrice();
                    }
                    return 0;
                })
                .sum();
    }

    /**
     * Получить количество позиций в заказе
     * @return количество позиций
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Проверить, является ли заказ полным (содержит хот-доги)
     * @return true если заказ содержит хот-доги
     */
    public boolean isFullOrder() {
        return items.stream().anyMatch(item -> item instanceof HotDog);
    }

    /**
     * Получить список элементов заказа
     * @return список элементов
     */
    public List<Object> getItems() {
        return new ArrayList<>(items);
    }

    // Рефакторинг: добавлены вспомогательные методы
    
    /**
     * Получить только хот-доги из заказа
     * @return список хот-догов
     */
    public List<HotDog> getHotDogs() {
        List<HotDog> hotDogs = new ArrayList<>();
        for (Object item : items) {
            if (item instanceof HotDog) {
                hotDogs.add((HotDog) item);
            }
        }
        return hotDogs;
    }

    /**
     * Получить только компоненты из заказа
     * @return список компонентов
     */
    public List<Component> getComponents() {
        List<Component> components = new ArrayList<>();
        for (Object item : items) {
            if (item instanceof Component) {
                components.add((Component) item);
            }
        }
        return components;
    }
}