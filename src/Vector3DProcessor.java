public class Vector3DProcessor {

    public static Vector3D sum(Vector3D v1, Vector3D v2){
        return new Vector3D(v1.getX() + v2.getX(),
                 v1.getY() + v2.getY(),
                 v1.getZ() + v2.getZ()); }

    public static Vector3D difference(Vector3D v1, Vector3D v2){
        return new Vector3D(v1.getX() - v2.getX(),
                v1.getY() - v2.getY(),
                v1.getZ() - v2.getZ()); }

    public static double scalarProduct(Vector3D v1, Vector3D v2) {
        return v1.getX() * v2.getX()
                + v1.getY() * v2.getY()
                + v1.getZ() * v2.getZ();
    }

    public static Vector3D vectorProduct(Vector3D v1, Vector3D v2) {
        double nx = v1.getY() * v2.getZ() - v1.getZ() * v2.getY();
        double ny = v1.getZ() * v2.getX() - v1.getX() * v2.getZ();
        double nz = v1.getX() * v2.getY() - v1.getY() * v2.getX();
        return new Vector3D(nx, ny, nz);
    }

    public static boolean isCollinear(Vector3D v1, Vector3D v2) {
        Vector3D cross = vectorProduct(v1, v2);
        return cross.length() < 1e-9;
    }
}
