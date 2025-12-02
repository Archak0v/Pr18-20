import java.io.Serializable;

class Animal implements Serializable {
    private String name;
    public Animal(String name) { this.name = name; }
    public String getName() { return name; }
}

public class ConstrainedTriple<T extends Comparable<T>, V extends Animal, K> {
    private T first;
    private V second;
    private K third;

    public ConstrainedTriple(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() { return first; }
    public V getSecond() { return second; }
    public K getThird() { return third; }

    public void printClassNames() {
        System.out.println("T: " + first.getClass().getSimpleName());
        System.out.println("V: " + second.getClass().getSimpleName());
        System.out.println("K: " + third.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        ConstrainedTriple<String, Animal, Double> triple =
                new ConstrainedTriple<>("Test", new Animal("Cat"), 123.45);
        triple.printClassNames();
    }
}