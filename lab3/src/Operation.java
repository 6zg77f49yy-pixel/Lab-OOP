/** Интерфейс операции: название, знак и вычисление. */
public interface Operation {
    String name();
    String sign();
    long apply(long a, long b);
}
