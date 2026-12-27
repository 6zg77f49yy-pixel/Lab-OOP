public class DisplayMatrixListener extends AbstractTextMatrixListener {
    private StringBuilder text;
    @Override protected void initialization(Matrix m) { text = new StringBuilder(); }
    @Override protected void nextStep(Matrix m, int i, int j) { text.append(String.format("%3d", m.getValue(i, j))); if (j == m.getSize() - 1) text.append('\n'); }
    @Override protected void finalization(Matrix m) { setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13)); setText(text.toString()); }
}
