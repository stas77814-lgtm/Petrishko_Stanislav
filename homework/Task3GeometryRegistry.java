package semester1.practice13.homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
abstract class Shape {
    private final String id;
    private final String color;
    public Shape(String id, String color) {
        this.id = id;
        this.color = color;}
    public String getId() {
        return id;}
    public String getColor() {
        return color;}
    public abstract String getType();
    public abstract double getArea();
    @Override
    public String toString() {
        return getType() + " [" + color + ", площа = " + Math.round(getArea() * 100.0) / 100.0 + "]";}}
class Circle extends Shape {
    private double radius;
    public Circle(String id, String color, double radius) {
        super(id, color);
        this.radius = (radius > 0) ? radius : 1.0;
    }
    @Override
    public String getType() {
        return "Коло";
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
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
    public String getType() {
        return "Прямокутник";
    }
    @Override
    public double getArea() {
        return width * height;
    }}
class ShapeRegistry {
    private HashMap<String, Shape> shapesById = new HashMap<>();
    public boolean addShape(Shape s) {
        if (s == null || shapesById.containsKey(s.getId())) {
            System.out.println("Дублікат ID: " + (s != null ? s.getId() : "null"));
            return false;
        }
        shapesById.put(s.getId(), s);
        return true;
    }
    public Shape findById(String id) {
        return shapesById.get(id);
    }
    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Map.Entry<String, Shape>> it = shapesById.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < minArea) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public double getTotalArea() {
        double sum = 0;
        for (Shape s : shapesById.values()) {
            sum += s.getArea();
        }
        return sum;
    }
    public HashMap<String, Double> getAreaByType() {
        HashMap<String, Double> map = new HashMap<>();
        for (Shape s : shapesById.values()) {
            String type = s.getType();
            double current = map.getOrDefault(type, 0.0);
            map.put(type, current + Math.round(s.getArea() * 100.0) / 100.0);
        }
        return map;
    }
    public HashMap<String, Integer> countByColor() {
        HashMap<String, Integer> map = new HashMap<>();
        for (Shape s : shapesById.values()) {
            String color = s.getColor();
            map.put(color, map.getOrDefault(color, 0) + 1);
        }
        return map;
    }
    public HashMap<String, Shape> getShapesCopy() {
        return new HashMap<>(shapesById);
    }
    public int getCount() {
        return shapesById.size();
    }
}
public class Task3GeometryRegistry {
    public static void main(String[] args) {
        ShapeRegistry reg = new ShapeRegistry();
        reg.addShape(new Circle("C-1", "Синій", 3.0));
        reg.addShape(new Circle("C-2", "Червоний", 1.5));
        reg.addShape(new Rectangle("R-1", "Синій", 5.0, 4.0));
        reg.addShape(new Rectangle("R-2", "Зелений", 2.0, 3.0));
        reg.addShape(new Rectangle("R-3", "Червоний", 6.0, 3.0));
        reg.addShape(new Circle("C-1", "Жовтий", 10.0));
        System.out.println("До очищення: фігур=" + reg.getCount() + ", площа=" + Math.round(reg.getTotalArea() * 100.0) / 100.0);
        System.out.println("Пошук R-1: " + reg.findById("R-1"));
        int del = reg.removeSmallShapes(10.0);
        System.out.println("Видалено малих фігур: " + del);
        System.out.println("Після очищення: фігур=" + reg.getCount() + ", площа=" + Math.round(reg.getTotalArea() * 100.0) / 100.0);
        System.out.println("Площа за типом: " + reg.getAreaByType());
        System.out.println("Кількість кольорів: " + reg.countByColor());
    }
}