package java8Demo;

@FunctionalInterface
public interface FunctioinalInterfaceDemo {
    public void add();
    default void sub(){
        System.out.println("FROM DEFAULT");
    }
    default void mul(){
        System.out.println("FROM DEFAULT");
    }
    static void div(){
        System.out.println("FROM DEFAULT");
    }
}
