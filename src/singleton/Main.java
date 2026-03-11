package singleton;

public class Main {

    public static void main(String[] args) {

//        Singleton s1 = Singleton.getInstance();
//        Singleton s2 = Singleton.getInstance();
        SingletonLazy s1 = SingletonLazy.getInstance();
        SingletonLazy s2 = SingletonLazy.getInstance();


        if (s1 == s2) {
//            System.out.println("Only one instance created!");
            System.out.println("Lazy Singleton works!");
        }

    }

}