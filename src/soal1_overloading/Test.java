package soal1_overloading;

public class Test {

    public static void foo() {
        System.out.println("Test.foo() dipanggil ");
    }

    public static void foo(int x) {
        System.out.println("Test.foo(int) dipanggil dengan nilai: " + x);
    }

    public static void main(String[] args) {
        Test.foo();
        Test.foo(42);

        main(100);
        main("Hello", "World");
    }

    public static void main(int x) {
        System.out.println("main(int) dipanggil secara manual dengan nilai: " + x);
    }

    public static void main(String a, String b) {
        System.out.println("main(String, String) dipanggil secara manual: " + a + ", " + b);
    }
}
