package practice5;

public class AmusementPark {
    static void parkManager(RollerCoaster rollerCoaster){
        rollerCoaster.maintance();
    }
    static void parkManager(Carusel carusel){
        carusel.maintance();
    }
}
class RollerCoaster implements Amusable{
    public void maintance(){
        System.out.println("Safety check");
    }
}
class Carusel implements Amusable{
    public void maintance(){
        System.out.println("Maintance");
    }
}
interface Amusable{
    void maintance();
}
