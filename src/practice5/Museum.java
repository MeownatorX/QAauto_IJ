package practice5;

public class Museum {
    static void museumManager(Manuscript manuscript){
        manuscript.maintance();
        manuscript.background();
    }
    static void museumManager(Sculpture sculpture){
        sculpture.maintance();
        sculpture.background();
    }
}
class Manuscript implements PieceOfArtable{
    private String history;
    void setHistory(String s){
        history = s;
    }
    @Override
    public void background() {
        System.out.println("The manuscript's background: " + history);
    }

    @Override
    public void maintance() {
        System.out.println("Humidity control");
    }
}
class Sculpture implements PieceOfArtable{
    private String history;
    void setHistory(String s){
        history = s;
    }
    @Override
    public void background() {
        System.out.println("The sculpture's background: " + history);
    }

    @Override
    public void maintance() {
        System.out.println("Repairing");
    }
}
interface PieceOfArtable{
    void background();
    void maintance();
}
