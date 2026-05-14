package practice5;

public class PetOwner {
    static void petManager(Cat cat){
        cat.eat();
        cat.interact();
    }
    static void petManager(Dog dog){
        dog.eat();
        dog.interact();
    }
}
class Cat implements PetActions{
    public void eat(){
        System.out.println("Wet food");
    }
    public void interact(){
        System.out.println("The cat is playing");
    }
}
class Dog implements PetActions{
    public void eat(){
        System.out.println("Dry food");
    }
    public void interact(){
        System.out.println("The dog is out for a walk");
    }
}
interface PetActions{
    void eat();
    void interact();
}
