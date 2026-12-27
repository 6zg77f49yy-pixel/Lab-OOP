import java.util.ArrayList;
import java.util.List;

/** Модель: клиент «Стратегии» и источник событий для «Наблюдателей». */
public class Matrix {
    private final int size = 10;
    private final long[][] contents = new long[size][size];
    private final List<IMatrixListener> listeners = new ArrayList<>();
    private IGenerator generator;

    public int getSize() { return size; }
    public long getValue(int i, int j) { return contents[i][j]; }
    public void setGenerator(IGenerator generator) { this.generator = generator; }
    public void addListener(IMatrixListener listener) { listeners.add(listener); }

    public void update() {
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++) contents[i][j] = generator.getElement(i, j, size);
        for (IMatrixListener listener : listeners) listener.matrixUpdated(this);
    }
}
