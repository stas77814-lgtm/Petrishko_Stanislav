package semester1.practice08.homework;

class Vector2D {
    private double x;
    private double y;
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public Vector2D() {
        this(0.0, 0.0);
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public double getLength() {
        return Math.sqrt(x * x + y * y);
    }
    public double dotProduct(Vector2D other) {
        return this.x * other.x + this.y * other.y;
    }
    @Override
    public String toString() {
        return "Vector2D(" + x + "; " + y + ") L=" + getLength();
    }
}

class Vector3D extends Vector2D {
    private double z;
    public Vector3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }
    public double getZ() {
        return z;
    }
    public void setZ(double z) {
        this.z = z;
    }
    @Override
    public double getLength() {
        return Math.sqrt(getX() * getX() + getY() * getY() + z * z);
    }
    public double dotProduct(Vector3D other) {
        return super.dotProduct(other) + this.z * other.z;
    }
    public Vector3D crossProduct(Vector3D other) {
        double nx = getY() * other.getZ() - this.z * other.getY();
        double ny = this.z * other.getX() - getX() * other.getZ();
        double nz = getX() * other.getY() - getY() * other.getX();
        return new Vector3D(nx, ny, nz);
    }
    @Override
    public String toString() {
        return "Vector3D(" + getX() + "; " + getY() + "; " + z + ") L=" + getLength();
    }
}

class ForceVector3D extends Vector3D {
    private String forceName;
    public ForceVector3D(String forceName, double fx, double fy, double fz) {
        super(fx, fy, fz);
        this.forceName = forceName;
    }
    public String getForceName() {
        return forceName;
    }
    public double calculateWork(Vector3D displacement) {
        return super.dotProduct(displacement);
    }
    public double calculateAcceleration(double massKg) {
        if (massKg <= 0) {
            return 0.0;
        }
        return getLength() / massKg;
    }
    @Override
    public String toString() {
        return "Force[" + forceName + ", " + super.toString() + "]";
    }
}

public class Task3Vector3DHierarchy {
    public static void main(String[] args) {
        Vector2D v2 = new Vector2D(3.0, 4.0);
        System.out.println(v2);
        Vector3D v3 = new Vector3D(3.0, 4.0, 12.0);
        Vector3D s = new Vector3D(2.0, 0.0, 5.0);
        System.out.println(v3);
        System.out.println("Переміщення: " + s);
        ForceVector3D force = new ForceVector3D("Тяга ракети", 3.0, 4.0, 12.0);
        System.out.println(force);
        System.out.println("Робота: " + force.calculateWork(s));
        System.out.println("Прискорення: " + force.calculateAcceleration(2.5));
    }
}
