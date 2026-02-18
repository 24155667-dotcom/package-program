interface Greeting {
    void sayHello();
}

public class lab6inner3 {
    public static void main(String[] args) {

        Greeting g = new Greeting() {
            public void sayHello() {
                System.out.println("Hello Utkarsh! Welcome to Java 🚀");
            }
        };

        g.sayHello();
    }
}
