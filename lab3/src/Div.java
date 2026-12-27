public class Div implements Operation {
    @Override public String name() { return "Целая часть от деления"; }
    @Override public String sign() { return "DIV"; }
    @Override public long apply(long a, long b) { return a / b; }
}
