import java.util.ArrayList;
import java.util.List;

/**
 * Репозиторий для управления коллекцией компонентов хот-догов
 * Реализует паттерн Repository для работы с данными компонентов
 */
public class ComponentRepository {
    private final List<Component> components;

    /**
     * Конструктор репозитория
     */
    public ComponentRepository() {
        this.components = new ArrayList<>();
    }

    /**
     * Добавить компонент в коллекцию
     * @param component компонент для добавления
     */
    public void add(Component component) {
        components.add(component);
        // Рефакторинг: добавлена валидация при добавлении
        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null");
        }
    }

    /**
     * Удалить компонент из коллекции по индексу
     * @param index индекс компонента для удаления
     * @return true если удаление успешно, false если индекс неверный
     */
    public boolean remove(int index) {
        // Рефакторинг: добавлена проверка валидности индекса
        if (index >= 0 && index < components.size()) {
            components.remove(index);
            return true;
        }
        return false;
    }

    /**
     * Удалить компонент из коллекции по объекту
     * @param component компонент для удаления
     * @return true если удаление успешно
     */
    public boolean remove(Component component) {
        return components.remove(component);
    }

    /**
     * Обновить компонент в коллекции
     * @param index индекс компонента для обновления
     * @param newComponent новый компонент
     * @return true если обновление успешно, false если индекс неверный
     */
    public boolean update(int index, Component newComponent) {
        // Рефакторинг: добавлена проверка валидности индекса и компонента
        if (index >= 0 && index < components.size() && newComponent != null) {
            components.set(index, newComponent);
            return true;
        }
        return false;
    }

    /**
     * Получить компонент по индексу
     * @param index индекс компонента
     * @return компонент или null если индекс неверный
     */
    public Component get(int index) {
        // Рефакторинг: добавлена проверка границ
        if (index >= 0 && index < components.size()) {
            return components.get(index);
        }
        return null;
    }

    /**
     * Получить все компоненты
     * @return список всех компонентов
     */
    public List<Component> getAll() {
        // Рефакторинг: возвращаем копию для защиты исходной коллекции
        return new ArrayList<>(components);
    }

    /**
     * Получить количество компонентов в репозитории
     * @return количество компонентов
     */
    public int size() {
        return components.size();
    }

    /**
     * Проверить пуст ли репозиторий
     * @return true если репозиторий пуст
     */
    public boolean isEmpty() {
        return components.isEmpty();
    }

    /**
     * Очистить репозиторий
     */
    public void clear() {
        components.clear();
    }
}