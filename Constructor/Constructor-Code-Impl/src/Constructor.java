import constructorchaining.ConstructorChaining;
import constructorcopymechanism.DeepCopy;
import constructorcopymechanism.ShallowCopy;

public class Constructor
{
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("===========COPY CONSTRUCTOR==============");
        System.out.println("===========DEEP COPY==============");
        DeepCopy deepCopy = new DeepCopy();
        deepCopy.getDeepCopyAction();
        System.out.println("===========SHALLOW COPY==============");
        ShallowCopy shallowCopy = new ShallowCopy();
        shallowCopy.getShallowCopyAction();

        System.out.println("===========CONSTRUCTOR CHAINING==============");
        ConstructorChaining chaining = new ConstructorChaining();
        chaining.getConstructorChainingAction();

    }
}