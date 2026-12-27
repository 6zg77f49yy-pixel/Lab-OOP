public class MaxListener extends AbstractTextMatrixListener {
    private long max;
    @Override protected void initialization(Matrix m) { max = m.getValue(0, 0); }
    @Override protected void nextStep(Matrix m, int i, int j) { max = Math.max(max, m.getValue(i, j)); }
    @Override protected void finalization(Matrix m) { setText("Макс=" + max); }
}
