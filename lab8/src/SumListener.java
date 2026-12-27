public class SumListener extends AbstractTextMatrixListener {
    private long sum;
    @Override protected void initialization(Matrix m) { sum = 0; }
    @Override protected void nextStep(Matrix m, int i, int j) { sum += m.getValue(i, j); }
    @Override protected void finalization(Matrix m) { setText("Сумма=" + sum); }
}
