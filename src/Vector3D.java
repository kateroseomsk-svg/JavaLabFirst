public class Vector3D {
    private double x, y, z;

    public Vector3D() {this(0, 0, 0);}

    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3D(Point3D start, Point3D end) {
        this.x = end.getX() - start.getX();
        this.y = end.getY() - start.getY();
        this.z = end.getZ() - start.getZ();
    }

    public double getX() {return x;}
    public double getY() {return y;}
    public double getZ() {return z;}

    public void setX(double x) {this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setZ(double z) { this.z = z; }

    public double length() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public boolean equalsVector(Vector3D other) {
        final double eps = 1e-9;
        return Math.abs(getX() - other.getX()) < eps
                && Math.abs(getY() - other.getY()) < eps
                && Math.abs(getZ() - other.getZ()) < eps;
    }
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", getX(), getY(), getZ());
    }

}
