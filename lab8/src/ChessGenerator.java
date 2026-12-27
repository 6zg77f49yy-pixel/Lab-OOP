public class ChessGenerator implements IGenerator {
    @Override public String getName() { return "Шахматная (новая)"; }
    @Override public long getElement(int i, int j, int size) {
        return (i + j) % 2 == 0 ? IGenerator.random() : 0;
    }
}
