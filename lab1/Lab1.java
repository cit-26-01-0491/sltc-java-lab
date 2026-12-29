public class Lab1 {
    public static void main(String[] args) {
        double length = 10;
        double pi = 3.14; 
        
        double perimeter = 4 * length;

        double radius = perimeter / (2 * pi);

        System.out.println("Perimeter of the square (rope length): " + perimeter);
        System.out.println("Radius of the circular fence: " + radius);
    }
}