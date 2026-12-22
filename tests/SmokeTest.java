public final class SmokeTest {
    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();
        registry.add("S1", "Taylor");
        assert registry.find("S1").orElseThrow().name().equals("Taylor");
        assert registry.remove("S1") && registry.size() == 0;
        try { registry.add(" ", "Name"); throw new AssertionError("expected validation"); }
        catch (IllegalArgumentException expected) { }
    }
}
