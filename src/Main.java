public final class Main {
    private Main() { }
    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();
        registry.add("S1", "Example Student");
        System.out.println(registry.find("S1").orElseThrow());
    }
}
