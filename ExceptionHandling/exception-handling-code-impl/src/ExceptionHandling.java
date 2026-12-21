
import customexception.CustomException;
import exceptionpropagation.ExceptionPropagation;
import genericexception.GenericException;

public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("==============GENERIC EXCEPTION==============");
        GenericException genericException = new GenericException();
        genericException.handleGenericException();

        System.out.println("==============CUSTOM-EXCEPTION=============");
        CustomException customException = new CustomException();
        customException.customExceptionAction();


        System.out.println("==============EXCEPTION PROPAGATION=============");
        ExceptionPropagation exceptionPropagation = new ExceptionPropagation();
        exceptionPropagation.exceptionPropagationAction();

    }
}