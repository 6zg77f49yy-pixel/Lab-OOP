/** Паттерн «Стратегия»: заменяемый способ заполнения матрицы. */
public interface IGenerator {
    String getName();
    long getElement(int i, int j, int size);

    static long random() { return (long) (Math.random() * 100); }
}
