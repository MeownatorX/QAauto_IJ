package practice2;

public class Test2 {
    public static void main(String[] args){
        Company emp1 = new Company("Marina", 222);
        Company emp2 = new Company("Petya",888);
        Company.companyName="Sony";
        emp1.printCompanyName();
        emp2.printCompanyName();

        System.out.println(MathConstants.calculateCircumference(9));
        System.out.println(MathConstants.calculateArea(11));
        System.out.println(MathConstants.calculateExponentialGrowth(10,2,7.7));

        Library book1 = new Library("LOTR","Tolkien","fantasy",1998);

        book1.author="Ser";
        System.out.println(book1.author);

        University student1 = new University("Petya",666);
        University student2 = new University("Marina", 222);
        University student3 = new University("Kolya",111);
        University.changeUniversityName("EDEN2");
        student1.printStudentInfo();
        student2.printStudentInfo();
        student3.printStudentInfo();

        GameSettings game1 = new GameSettings("Mario",9);
        GameSettings game2 = new GameSettings("Zelda", 11);
        GameSettings.setMaxPlayers(11);
        game1.addPlayer();
        game2.addPlayer();
        game1.printGameStatus();
        game2.printGameStatus();

        Person p1 = new Person("Nastya","Ivanova","222-777");
        Person p2 = new Person("Peter","Peterson","555-999");
        Person p3 = new Person("Maria", "London","222-444");
        p3.setLastName("Ivanova");
        p1.printPersonalInfo();
        p2.printPersonalInfo();
        p3.printPersonalInfo();
    }
}
class Company{
    Company(String name, int id){
        employeeName=name;
        employeeID=id;
    }
    static String companyName;
    final int employeeID;
    String employeeName;
    static void printCompanyName(){
        System.out.println(companyName);
    }
    String getEmployeeName(){
        return employeeName;
    }
    void setEmployeeName(String name){
        employeeName=name;
    }
}
class MathConstants{
    static final double PI=3.14159;
    static final double E=2.71828;
    static double calculateArea(double r){
        return PI*r*r;
    }
    static double calculateCircumference(double r){
        return 2*PI*r;
    }
    static double calculateExponentialGrowth(double initialValue, double rate, double time){
        return initialValue*Math.pow(E,rate*time);
    }
}
class Library{
    Library(String bookTitle, String author, String category, int year){
        this.bookTitle=bookTitle;
        this.author=author;
        this.category=category;
        this.year=year;
    }
    private String bookTitle;
    protected String author;
    int year;
    public String category;
    String getAuthor(){
        return author;
    }
    String getBookTitle(){
        return bookTitle;
    }
    String getCategory(){
        return category;
    }
    int getYear(){
        return year;
    }
    void setBookTitle(String bookTitle){
        this.bookTitle=bookTitle;
    }
    void setAuthor(String author){
        this.author=author;
    }
    void setCategory(String category){
        this.category=category;
    }
    void setYear(int year){
        this.year=year;
    }
}
class University{
    University(String name, int id){
        studentName=name;
        studentID=id;
    }
    static String universityName;
    final int studentID;
    String studentName;
    static void changeUniversityName(String name){
        universityName=name;
    }
    String getStudentName(){
        return studentName;
    }
    void printStudentInfo(){
        System.out.println("Student's name: " + studentName + " ID: " + studentID + " University name: " + universityName);
    }
}
class GameSettings{
    GameSettings(String gameName, int currentPlayers){
        this.currentPlayers=currentPlayers;
        this.gameName=gameName;
    }
    static int maxPlayers;
    final String gameName;
    int currentPlayers;
    static void setMaxPlayers(int max){
        maxPlayers=max;
    }
    void addPlayer(){
        if(currentPlayers<maxPlayers)
        currentPlayers++;
    }
    void printGameStatus(){
        System.out.println("Game's title: " + gameName + ", current players: " + currentPlayers + ", maximum players: " + maxPlayers);
    }
}
class Person{
    Person(String firstName, String lastName, String ssn){
        this.firstName=firstName;
        this.lastName=lastName;
        this.ssn=ssn;
    }
    private String firstName, lastName;
    private final String ssn;
    String getFirstName(){
        return firstName;
    }
    String getLastName(){
        return lastName;
    }
    String getSsn(){
        return ssn;
    }
    void setFirstName(String name){
        firstName=name;
    }
    void setLastName(String name){
        lastName=name;
    }
    void printPersonalInfo(){
        System.out.println("First name: " + firstName + ", last name: " + lastName + ", SSN: " + ssn);
    }
}