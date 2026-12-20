import functional.FunctionalInterfaceAction;
import marker.MarkerInterface;
import simple.SimpleInterface;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        System.out.println("============SIMPLE INTERFACE===============");
        SimpleInterface simpleInterface = new SimpleInterface();
        simpleInterface.simpleInterfaceAction();

        System.out.println("============FUNCTIONAL INTERFACE===============");
        FunctionalInterfaceAction functionalInterface = new FunctionalInterfaceAction();
        functionalInterface.functionalInterfaceAction();

        System.out.println("============MARKER INTERFACE===============");
        MarkerInterface markerInterface = new MarkerInterface();
        markerInterface.markerInterfaceAction();
    }
}