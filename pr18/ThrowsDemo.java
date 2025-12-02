public class ThrowsDemo {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }

        System.out.println("Key processed: " + key);
    }

    public void getDetailsWithTryCatch(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("Key processed: " + key);
        } catch (NullPointerException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();


        try {
            demo.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Исключение перехвачено в main: " + e.getMessage());
        }


        demo.getDetailsWithTryCatch(null);
        demo.getDetailsWithTryCatch("validKey");
    }
}