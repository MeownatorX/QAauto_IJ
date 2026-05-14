package practice5;

public class Menu {
    static void menuCall(Beverage beverage){
        beverage.serve();
    }
    static void menuCall(hotDish hotDish){
        hotDish.serve();
    }
}
class hotDish implements Servable{
    hotDish(int temperature){
        this.temperature=temperature;
    }
    private int temperature;
    void setTemperature(int temperature){
        this.temperature=temperature;
    }
    public void serve(){
        System.out.println("The temperature is " + temperature);
    }
}
class Beverage implements Servable{
    Beverage(int volume){
        this.volume=volume;
    }
    private int volume;
    void setVolume(int volume){
        this.volume=volume;
    }
    public void serve(){
        System.out.println("The volume is " + volume);
    }
}
interface Servable{
    void serve();
}
