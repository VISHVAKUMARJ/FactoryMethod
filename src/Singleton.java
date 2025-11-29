public class Singleton {
    private Singleton(){}
    static Singleton instance = new Singleton();

    public static Singleton getInstance(){
        return instance;
    }
}
