public class BorderGenerator implements IGenerator {
    @Override public String getName() { return "Случайные числа по краям"; }
    @Override public long getElement(int i, int j, int size) {
        return i == 0 || j == 0 || i == size - 1 || j == size - 1 ? IGenerator.random() : 0;
    }
}
