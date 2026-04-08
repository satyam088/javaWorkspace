package java8Demo;

public class Demo {
    // @Override
    // public void m1(){
    //     System.out.println("FORM DEMO");
    // }
    public static void main(String[] args) {
        
        DemoNoLambda dm = ()-> System.out.println("FROM M1");
        dm.m1();
    }
}
