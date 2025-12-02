//19.1
class InvalidINNException extends Exception {
    public InvalidINNException(String message) {
        super(message);
    }
}


class INNValidator {
    private static final String[] VALID_INNS = {
            "123456789012", "987654321098", "111222333444"
    };

    private static final String[] VALID_NAMES = {
            "Иванов Иван Иванович", "Петров Петр Петрович", "Сидорова Анна Владимировна"
    };

    public static void validateINN(String inn, String fullName) throws InvalidINNException {
        // Проверка формата
        if (inn == null || !inn.matches("\\d{12}")) {
            throw new InvalidINNException("Неверный формат ИНН: " + inn);
        }

        // Поиск ИНН в базе
        boolean found = false;
        for (int i = 0; i < VALID_INNS.length; i++) {
            if (VALID_INNS[i].equals(inn)) {
                found = true;
                // Проверка соответствия ФИО
                if (!VALID_NAMES[i].equals(fullName)) {
                    throw new InvalidINNException("ИНН " + inn + " не соответствует ФИО");
                }
                break;
            }
        }

        if (!found) {
            throw new InvalidINNException("ИНН не найден: " + inn);
        }
    }
}

// Класс заказа
class OnlineOrder {
    private String fullName;
    private String inn;

    public OnlineOrder(String fullName, String inn) {
        this.fullName = fullName;
        this.inn = inn;
    }

    public void processOrder() {
        try {
            System.out.println("Оформление заказа для: " + fullName);
            INNValidator.validateINN(inn, fullName);
            System.out.println("✓ Заказ успешно оформлен!");
        } catch (InvalidINNException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }
}

// Главный класс
public class Main {
    public static void main(String[] args) {
        // Тестовые случаи
        new OnlineOrder("Иванов Иван Иванович", "123456789012").processOrder();
        new OnlineOrder("Петров Петр Петрович", "987654321098").processOrder();
        new OnlineOrder("Неверный Клиент", "123456789012").processOrder();
        new OnlineOrder("Тестов Тест", "000000000000").processOrder();
        new OnlineOrder("Сидорова Анна Владимировна", "111222333444").processOrder();
    }
}