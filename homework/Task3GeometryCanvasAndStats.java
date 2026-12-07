package semester1.practice12.homework;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
abstract class Shape {
    private final String id;
    private final String color;
    public Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }
    public String getId() {
        return id;
    }
    public String getColor() {
        return color;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return Objects.equals(id, shape.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return id + " (" + color + ")";
    }
}
class Circle extends Shape {
    private double radius;
    public Circle(String id, String color, double radius) {
        super(id, color);
        this.radius = (radius > 0) ? radius : 1.0;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        this.width = (width > 0) ? width : 1.0;
        this.height = (height > 0) ? height : 1.0;
    }
    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
class RightTriangle extends Shape {
    private double legA;
    private double legB;
    public RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        this.legA = (legA > 0) ? legA : 1.0;
        this.legB = (legB > 0) ? legB : 1.0;
    }
    @Override
    public double getArea() {
        return 0.5 * legA * legB;
    }
    @Override
    public double getPerimeter() {
        return legA + legB + Math.sqrt(legA * legA + legB * legB);
    }
}
class GeometryCanvas {
    private String title;
    private ArrayList<Shape> shapes = new ArrayList<>();
    private HashSet<String> usedIds = new HashSet<>();
    public GeometryCanvas(String title) {
        this.title = title;
    }
    public boolean addShape(Shape s) {
        if (s == null || !usedIds.add(s.getId())) {
            System.out.println("Відхилено дублікат: " + (s != null ? s.getId() : "null"));
            return false;
        }
        shapes.add(s);
        System.out.println("Додано: " + s);
        return true;
    }
    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> it = shapes.iterator();
        while (it.hasNext()) {
            Shape s = it.next();
            if (s.getArea() < minArea) {
                it.remove();
                usedIds.remove(s.getId());
                removed++;
            }
        }
        return removed;
    }
    public double getTotalArea() {
        double sum = 0;
        for (int i = 0; i < shapes.size(); i++) {
            sum += shapes.get(i).getArea();
        }
        return sum;
    }
    public double getTotalPerimeter() {
        double sum = 0;
        for (int i = 0; i < shapes.size(); i++) {
            sum += shapes.get(i).getPerimeter();
        }
        return sum;
    }
    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new HashSet<>();
        for (int i = 0; i < shapes.size(); i++) {
            colors.add(shapes.get(i).getColor());
        }
        return colors;
    }
    public ArrayList<Shape> getShapesCopy() {
        return new ArrayList<>(shapes);
    }
    public int getCount() {
        return shapes.size();
    }
}
public class Task3GeometryCanvasAndStats {
    public static void main(String[] args) {
        GeometryCanvas canvas1 = new GeometryCanvas("Головне полотно");
        canvas1.addShape(new Circle("C-1", "Red", 3.0));
        canvas1.addShape(new Circle("C-1", "Blue", 5.0));
        canvas1.addShape(new Rectangle("R-1", "Blue", 4.0, 5.0));
        canvas1.addShape(new Rectangle("R-2", "Green", 2.0, 3.0));
        canvas1.addShape(new RightTriangle("T-1", "Red", 3.0, 4.0));
        canvas1.addShape(new RightTriangle("T-2", "Yellow", 6.0, 8.0));
        System.out.println("До очищення: фігур=" + canvas1.getCount() + ", площа=" + Math.round(canvas1.getTotalArea() * 100.0) / 100.0);
        System.out.println("Кольори полотна 1: " + canvas1.getUniqueColors());
        int del = canvas1.removeSmallShapes(10.0);
        System.out.println("Видалено дрібних фігур: " + del);
        System.out.println("Після очищення: фігур=" + canvas1.getCount() + ", площа=" + Math.round(canvas1.getTotalArea() * 100.0) / 100.0);
        HashSet<String> c1 = canvas1.getUniqueColors();
        HashSet<String> c2 = new HashSet<>();
        c2.add("Blue");
        c2.add("Yellow");
        c2.add("Purple");
        HashSet<String> common = new HashSet<>(c1);
        common.retainAll(c2);
        HashSet<String> diff = new HashSet<>(c1);
        diff.removeAll(c2);
        HashSet<String> all = new HashSet<>(c1);
        all.addAll(c2);
        System.out.println("Спільні кольори: " + common);
        System.out.println("Тільки на полотні 1: " + diff);
        System.out.println("Усі кольори разом: " + all);
    }
}
