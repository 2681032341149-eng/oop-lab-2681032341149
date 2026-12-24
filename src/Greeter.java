
public class Greeter {
    private String name;
    private String language;

    public Greeter(String name, String language) {
        this.name = name;
        this.language = language;
    }

    public String greet() {
        if (language.equals("TH")) {
            return "สวัสดี ฉันชื่อ " + name;
        } else {
            return "Hello, I am " + name + ".";
        }
    }

    public String greetTo(String other) {
        return "Hello, " + other + "! I am " + name + ".";
    }

    public String getName() {
        return name;
    }
}
 