/** НОК наследует алгоритм НОД и переопределяет методы. */
public class Lcm extends Gcd {
    @Override public String name() { return "Наименьшее общее кратное"; }
    @Override public String sign() { return "НОК"; }
    @Override public long apply(long a, long b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a / gcd(a, b) * b);
    }
}
