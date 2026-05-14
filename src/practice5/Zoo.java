package practice5;

public class Zoo {
    static void zooManager(Animal animal){
        animal.sound();
        animal.move();
    }
}
abstract class Animal{
    abstract void move();
    abstract void sound();
}
class Elephant extends Animal{
    public void move(){
        System.out.println("The elephants walks");
    }
    public void sound(){
        System.out.println("The elephant sounds");
    }
}
class Bird extends Animal{
    public void move(){
        System.out.println("The bird flies");
    }
    public void sound(){
        System.out.println("The bird sings");
    }
}
