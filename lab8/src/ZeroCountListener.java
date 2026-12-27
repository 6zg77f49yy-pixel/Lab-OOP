public class ZeroCountListener extends AbstractTextMatrixListener {
    private int zeros;
    @Override protected void initialization(Matrix m) { zeros = 0; }
    @Override protected void nextStep(Matrix m, int i, int j) { if (m.getValue(i, j) == 0) zeros++; }
    @Override protected void finalization(Matrix m) { setText("Нулей=" + zeros); }
}
