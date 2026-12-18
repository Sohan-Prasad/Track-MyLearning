import hierarchicalinheritance.HierarchicalInheritance;
import hybridinheritance.HybridInheritance;
import multiLevelinheritance.MultiLevelInheritance;
import multipleinheritance.MultipleInheritance;
import singleinheritance.SingleInheritance;

public class Main {
    public static void main(String[] args) {

        System.out.println("=========Single Level Inheritance==========");
        SingleInheritance singleInheritance = new SingleInheritance();
        singleInheritance.getSingleInheritanceAction();

        System.out.println("=========Multi-Level Inheritance==========");
        MultiLevelInheritance multiLevelInheritance = new MultiLevelInheritance();
        multiLevelInheritance.getMultipleInheritanceAction();

        System.out.println("=========HybridLevel Inheritance==========");
        HybridInheritance hybridInheritance = new HybridInheritance();
        hybridInheritance.getHybridInheritanceAction();

        System.out.println("=========HierarchicalLevel Inheritance==========");
        HierarchicalInheritance hierarchicalInheritance = new HierarchicalInheritance();
        hierarchicalInheritance.HierarchicalInheritanceAction();

        System.out.println("==========Multiple Inheritance==========");
        MultipleInheritance multipleInheritance = new MultipleInheritance();
        multipleInheritance.multipleInheritanceAction();
    }
}