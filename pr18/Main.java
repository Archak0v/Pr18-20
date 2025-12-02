public class Main {
    public static void main(String[] args) {
        System.out.println("=== Задание 1 ===");
        Exception1 ex1 = new Exception1();
        ex1.exceptionDemo();

        System.out.println("\n=== Задание 2 ===");
        Exception2 ex2 = new Exception2();


        System.out.println("\n=== Задание 5 ===");
        ThrowsDemo demo5 = new ThrowsDemo();
        demo5.getDetailsWithTryCatch("test");

        System.out.println("\n=== Задание 6 ===");
        ThrowsDemo1 demo6 = new ThrowsDemo1();
        demo6.printMessage("testKey");
        demo6.printMessage(null);

        System.out.println("\n=== Задание 8 ===");
        ThrowsDemo2 demo8 = new ThrowsDemo2();
    }
}