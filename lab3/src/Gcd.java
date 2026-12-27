public class Gcd implements Operation {
    @Override public String name() { return "Наибольший общий делитель"; }
    @Override public String sign() { return "НОД"; }
    @Override public long apply(long a, long b) { return gcd(a, b); }

    /** Алгоритм Евклида. Вынесен в static, чтобы переопределение apply не влияло на рекурсию. */
    protected static long gcd(long a, long b) {
        return b == 0 ? Math.abs(a) : gcd(b, a % b);
    }
}
