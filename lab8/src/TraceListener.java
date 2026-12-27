public class TraceListener extends AbstractTextMatrixListener {
    private long trace;
    @Override protected void initialization(Matrix m) { trace = 0; }
    @Override protected void nextStep(Matrix m, int i, int j) { if (i == j) trace += m.getValue(i, j); }
    @Override protected void finalization(Matrix m) { setText("След=" + trace); }
}
