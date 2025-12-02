public class Exception1 {
    public void exceptionDemo() {
        // Шаг 1: Исходный код (вызовет ArithmeticException)
        // System.out.println(2 / 0);

        // Шаг 2: Деление с плавающей точкой
        // System.out.println(2.0 / 0.0); // Результат: Infinity

        // Шаг 3: Обработка исключения
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        Exception1 ex = new Exception1();
        ex.exceptionDemo();
    }
}