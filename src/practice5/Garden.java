package practice5;

public class Garden {
    static void gardenManager(Plant plant){
        plant.humidity();
        plant.sun();
    }
}
abstract class Plant{
    abstract void sun();
    abstract void humidity();
}
class Orchid extends Plant{
    public void sun(){
        System.out.println("The orchid needs shadow");
    }
    public void humidity(){
        System.out.println("The orchid needs lots of water");
    }
}
class Cactus extends Plant{
    public void sun(){
        System.out.println("The cactus needs sun");
    }
    public void humidity(){
        System.out.println("The cactus does not need a lot of water");
    }
}
