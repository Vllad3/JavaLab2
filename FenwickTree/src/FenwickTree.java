interface Tree<T> {
    void build(T[] arr);
    void update(int index, T delta);
    T prefixSum(int index);
    T rangeSum(int left, int right);
}

public class FenwickTree<T extends Number> implements Tree<T> {
    private T[] tree;
    private final int size;
    private final Class<T> type;

    public FenwickTree(int size, Class<T> type) {
        this.size = size;
        this.type = type;
        this.tree = (T[]) java.lang.reflect.Array.newInstance(type, size + 1);
        initializeWithZeros();
    }

    public FenwickTree(T[] arr) {
        this.size = arr.length;
        this.type = (Class<T>) arr.getClass().getComponentType();
        this.tree = (T[]) java.lang.reflect.Array.newInstance(type, size + 1);
        build(arr);
    }

    private void initializeWithZeros() {
        for (int i = 0; i <= size; i++) {
            tree[i] = getZeroValue();
        }
    }

    private T getZeroValue() {
        String typeName = type.getSimpleName();
        switch (typeName) {
            case "Integer":
                return (T) Integer.valueOf(0);
            case "Long":
                return (T) Long.valueOf(0L);
            case "Double":
                return (T) Double.valueOf(0.0);
            case "Float":
                return (T) Float.valueOf(0.0f);
            case "Short":
                return (T) Short.valueOf((short) 0);
            case "Byte":
                return (T) Byte.valueOf((byte) 0);
            default:
                throw new UnsupportedOperationException("Неподдерживаемый тип данных: " + typeName);
        }
    }

    private T add(T a, T b) {
        String typeName = type.getSimpleName();
        switch (typeName) {
            case "Integer":
                Integer intResult = (Integer) a + (Integer) b;
                return (T) intResult;
            case "Long":
                Long longResult = (Long) a + (Long) b;
                return (T) longResult;
            case "Double":
                Double doubleResult = (Double) a + (Double) b;
                return (T) doubleResult;
            case "Float":
                Float floatResult = (Float) a + (Float) b;
                return (T) floatResult;
            case "Short":
                Short shortResult = (short) ((Short) a + (Short) b);
                return (T) shortResult;
            case "Byte":
                Byte byteResult = (byte) ((Byte) a + (Byte) b);
                return (T) byteResult;
            default:
                throw new UnsupportedOperationException("Неподдерживаемый тип данных: " + typeName);
        }
    }

    private T subtract(T a, T b) {
        String typeName = type.getSimpleName();
        switch (typeName) {
            case "Integer":
                Integer intResult = (Integer) a - (Integer) b;
                return (T) intResult;
            case "Long":
                Long longResult = (Long) a - (Long) b;
                return (T) longResult;
            case "Double":
                Double doubleResult = (Double) a - (Double) b;
                return (T) doubleResult;
            case "Float":
                Float floatResult = (Float) a - (Float) b;
                return (T) floatResult;
            case "Short":
                Short shortResult = (short) ((Short) a - (Short) b);
                return (T) shortResult;
            case "Byte":
                Byte byteResult = (byte) ((Byte) a - (Byte) b);
                return (T) byteResult;
            default:
                throw new UnsupportedOperationException("Неподдерживаемый тип данных: " + typeName);
        }
    }

    public void build(T[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Массив не может равняться null");
        }
        if (arr.length != size) {
            throw new IllegalArgumentException("Длина массива должна совпадать с размером дерева");
        }

        initializeWithZeros();

        for (int i = 0; i < size; i++) {
            update(i, arr[i]);
        }
    }

    public void update(int index, T delta) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Индекс вышел за пределы массива: " + index);
        }

        int pos = index + 1;
        while (pos <= size) {
            tree[pos] = add(tree[pos], delta);
            pos += pos & -pos;
        }
    }

    public T prefixSum(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Индекс вышел за пределы массива: " + index);
        }

        T sum = getZeroValue();
        int pos = index + 1;

        while (pos > 0) {
            sum = add(sum, tree[pos]);
            pos -= pos & -pos;
        }

        return sum;
    }

    public T rangeSum(int left, int right) {
        if (left < 0 || right >= size || left > right) {
            throw new IllegalArgumentException("Неверный отрезок: [" + left + ", " + right + "]");
        }

        if (left == 0) {
            return prefixSum(right);
        }
        else {
            T rightSum = prefixSum(right);
            T leftSum = prefixSum(left - 1);
            return subtract(rightSum, leftSum);
        }
    }
}