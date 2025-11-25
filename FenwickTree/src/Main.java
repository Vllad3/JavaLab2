public class Main {
    public static void main(String[] args) {
        System.out.println("Integer Test");
        Integer[] intArr = {1, 3, 5, 7, 9};
        FenwickTree<Integer> intTree = new FenwickTree<>(intArr);

        System.out.println("Префиксная сумма [0, 3]: " + intTree.prefixSum(3)); // 16
        System.out.println("Сумма на отрезке [1, 4]: " + intTree.rangeSum(1, 4)); // 24

        intTree.update(2, 10);
        System.out.println("После обновления значения на 10 по индексу 2:");
        System.out.println("Префиксная сумма [0, 3]: " + intTree.prefixSum(3)); // 26
        System.out.println("Сумма на отрезке [1, 4]: " + intTree.rangeSum(1, 4)); // 34

        System.out.println("\nDouble Test");
        Double[] doubleArr = {1.1, 2.2, 3.3, 4.4};
        FenwickTree<Double> doubleTree = new FenwickTree<>(doubleArr);

        System.out.println("Префиксная сумма [0, 2]: " + doubleTree.prefixSum(2)); // 6.6
        System.out.println("Сумма на отрезке [1, 3]: " + doubleTree.rangeSum(1, 3)); // 9.9

        System.out.println("\nLong Test");
        Long[] longArr = {100L, 200L, 300L, 400L};
        FenwickTree<Long> longTree = new FenwickTree<>(longArr);

        System.out.println("Префиксная сумма [0, 2]: " + longTree.prefixSum(2)); // 600
        System.out.println("Сумма на отрезке [1, 3]: " + longTree.rangeSum(1, 3)); // 900
    }
}