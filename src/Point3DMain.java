public class Point3DMain {
    public static void main(String[] args) {
        System.out.println("=== Point3D ===");

        Point3D p1 = new Point3D(1, 2, 3);
        Point3D p2 = new Point3D();
        Point3D p3 = new Point3D(p1.getX(), p1.getY(), p1.getZ());


        System.out.println("p1 = (" + p1.getX() + "; " + p1.getY() + "; " + p1.getZ() + ") ");
        System.out.println("p2 = (" + p2.getX() + "; " + p2.getY() + "; " + p2.getZ() + ") ");
        System.out.println("p3 = (" + p3.getX() + "; " + p3.getY() + "; " + p3.getZ() + ") ");

        System.out.println();
        System.out.println("p1 равна p2? " + p1.equals(p2));
        System.out.println("p1 равна p3? " + p1.equals(p3));
        System.out.println("p1 равна самой себе? " + p1.equals(p1));

        p2.setX(1);
        p2.setY(2);
        p2.setZ(3);
        System.out.println();
        System.out.println("новые координаты p2 = (" + p2.getX() + "; " + p2.getY() + "; " + p2.getZ() + ") ");
        System.out.println("p1 равна p2? " + p1.equals(p2));
    }

}
