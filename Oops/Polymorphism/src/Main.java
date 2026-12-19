import compiletime.CompileTimePolymorphism;
import runtime.RuntimePolymorphism;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=============COMPILE-TIME POLYMORPHISM==========");
        CompileTimePolymorphism compileTimePolymorphism = new CompileTimePolymorphism();
        compileTimePolymorphism.compileTimePolymorphism();

        System.out.println("=============RUN-TIME POLYMORPHISM==========");
        RuntimePolymorphism runtimePolymorphism = new RuntimePolymorphism();
        runtimePolymorphism.runtimePolymorphism();
    }
}