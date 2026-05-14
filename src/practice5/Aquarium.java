package practice5;

public class Aquarium {
    static void AquaManager(SeaAnimal seaAnimal){
        seaAnimal.behaviour();
        seaAnimal.move();
    }
}
abstract class SeaAnimal{
    abstract void move();
    abstract void behaviour();
}
class Shark extends SeaAnimal{
    public void move(){
        System.out.println("The shark is fast");
    }
    public void behaviour(){
        System.out.println("The shark is aggressive");
    }
}
class SeaStar extends SeaAnimal{
    public void move(){
        System.out.println("The sea star crawls slowly");
    }
    public void behaviour(){
        System.out.println("THe sea star is peaceful");
    }
}
