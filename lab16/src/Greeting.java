import java.util.function.Consumer;

// For compiler
// can only have one method

// if you want to this it needs to extend
@FunctionalInterface
public interface Greeting  extends Consumer<String> {
    // default it will add abstract if there is one
    void sayHello(String name);

    // In case you want to show inside forEach...
    @Override
    default void accept(String s) {
        sayHello(s);
    }
}
