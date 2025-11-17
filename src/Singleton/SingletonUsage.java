package Singleton;
import Singleton.Singleton;

public class SingletonUsage {
    public static void main(String[] args) {
        Singleton TestSingleton = Singleton.getInstance();
        Singleton TestSingleton2 = Singleton.getInstance();
        Singleton TestSingleton3 = Singleton.getInstance();

    }
}
