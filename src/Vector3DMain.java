public class Vector3DMain {
    public static void main(String[] args) {
        System.out.println("=== Vector3D ===");
        Vector3D v0 = new Vector3D();                    // нулевой вектор
        Vector3D v1 = new Vector3D(3, 4, 0);   // по координатам
        Point3D a = new Point3D(1, 1, 1);
        Point3D b = new Point3D(4, 5, 1);
        Vector3D v2 = new Vector3D(a, b);              // по двум точкам

        System.out.println();
        System.out.println("v0 = (" + v0.getX() + "; " + v0.getY() + "; " + v0.getZ() + "), длина = " + v0.length());
        System.out.println("v1 = (" + v1.getX() + "; " + v1.getY() + "; " + v1.getZ() + "), длина = " + v1.length());
        System.out.println("v2 (из a=" + a + " в  b=" + b + ") = (" + v2.getX() + "; " + v2.getY() + "; " + v2.getZ()
                + "), длина = " + v2.length());

        System.out.println("v1 равен v2? " + v1.equalsVector(v2));

        v1.setX(5);
        v1.setY(12);
        v1.setZ(0);
        System.out.println();
        System.out.println("Новый v1 = (" + v1.getX() + "; " + v1.getY() + "; " + v1.getZ() + "), длина = "
                + v1.length());
        System.out.println("v1 равен v2? " + v1.equalsVector(v2));
        System.out.println();

    }
}
