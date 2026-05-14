package practice5;

public class Farm {
    static void farmManager(Chicken chicken){
        chicken.care();
        chicken.produce();
    }
    static void farmManager(Cow cow){
        cow.care();
        cow.produce();
    }
}
class Chicken implements Farmable{
    @Override
    public void produce(){
        System.out.println("The chicken gives eggs");
    }

    @Override
    public void care() {
        System.out.println("The chicken eats corn");
    }
}
class Cow implements Farmable{
    @Override
    public void produce(){
        System.out.println("The cow gives milk");
    }

    @Override
    public void care() {
        System.out.println("The cow is walking");
    }
}
interface Farmable{
    void produce();
    void care();
}
