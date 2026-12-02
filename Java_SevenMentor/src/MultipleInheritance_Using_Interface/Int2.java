package MultipleInheritance_Using_Interface;

public interface Int2 {

	default void Demo() {
        System.out.println("Int2 Demo");
    }
    
    static void Test() {
        System.out.println("Int2 Tests");
    }
}
