package semester1.practice06.homework;

class Vector2D {
    private double x;
    private double y;
    public void set(double x, double y) {
        this.x = x;
        this.y = y;}
    public double getX() {
        return x;}
    public double getY() {
        return y;}
    public double getLength() {
        return Math.sqrt(x * x + y * y);}
    public void multiplyByScalar(double k) {
        x = x * k;
        y = y * k;}
    public double dotProduct(double otherX, double otherY) {
        return x * otherX + y * otherY;}
    public boolean isPerpendicularTo(double otherX, double otherY) {
        double dot = dotProduct(otherX, otherY);
        return Math.abs(dot) < 1e-9;}
    public void normalize() {
        double length = getLength();
        if (length > 0) {
            x = x / length;
            y = y / length;}}
    public void printVector() {
        System.out.printf("(%.2f; %.2f), Довжина = %.2f%n", x, y, getLength());
    }
}
public class Task3Vector2D { public static void main(String[] args) {
    System.out.println("=== ВЕКТОРНИЙ АНАЛІЗАТОР (2D GEOMETRY) ===");
    Vector2D vecA = new Vector2D();
    vecA.set(3, 4);
    System.out.print("Вектор A: ");
    vecA.printVector();
    Vector2D vecB = new Vector2D();
    vecB.set(-4, 3);
    System.out.print("Вектор B: ");
    vecB.printVector();
    System.out.println();
    double dot = vecA.dotProduct(vecB.getX(), vecB.getY());
    boolean isPerp = vecA.isPerpendicularTo(vecB.getX(), vecB.getY());
    System.out.printf("Скалярний добуток A · B: %.2f%n", dot);
    System.out.println("Чи є вектори перпендикулярними (кут 90)? -> " + (isPerp ? "ТАК" : "НІ") + " (" + isPerp + ")");
    System.out.println();
    System.out.println("Нормалізація вектора A...");
    vecA.normalize();
    System.out.print("Одиничний вектор A: ");
    vecA.printVector();
    System.out.println("==========================================");
}
}