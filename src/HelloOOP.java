
public class HelloOOP {
    public static void main(String[] args) {
        Greeter g1 = new Greeter("Somchai", "EN");
        Greeter g2 = new Greeter("Somying", "TH");

        System.out.println(g1.greet());
        System.out.println(g2.greet());
        System.out.println(g1.greetTo(g2.getName()));
    }
}
 