public class Mod implements Operation {
    @Override public String name() { return "Остаток от деления"; }
    @Override public String sign() { return "MOD"; }
    @Override public long apply(long a, long b) { return a % b; }
}
