import java.lang.*;
class MathMethods{
    public static int add(int a, int b){
        return a+b;
    }
    public static int substract(int a, int b){
        return a-b;
    }
    public static int multiply(int a, int b){
        return a*b;
    }
    public static double divide(int a, int b){
        return (double)a/b;
    }
    public static int findMax(int a,int b){
        if(a>b){
            return a;
        }
        else if(b>a){
            return b;
        }
        else return b;
    }
    public static int difference(int a, int b){
        int max=findMax(a,b);
        if(a<max){
            return b-a;
        }
        else return a-b;
    }
    public static int squareArea(int a){
        return a*a;
    }
    public static int squarePerimeter(int a){
        return a*4;
    }
    public static double convertSecondsToMinutes(int sec){
        return (double)sec/60;
    }
    public static double averageSpeed(double distance, double time){
        return distance/time;
    }
    public static double findHypothenus(int a, int b){
        return (double)Math.sqrt((a*a)+b*b);
    }
    public static double circumference(double r){
        return 2*3.14*r;
    }
    public static double percent(double whole, double part){
        return part/whole*100;
    }
    public static double fahrenheitToCelcius(double f){
        return (f-32)*5/9;
    }
    public static double celciusToFahrenheit(double c){
        return c*9/5+32;
    }
}
public class Main{
    public static void main(String[] args){
        int a=6;
        int b=12;
System.out.println(MathMethods.fahrenheitToCelcius(25.3));
    }
}