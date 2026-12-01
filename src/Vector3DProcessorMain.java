public class Vector3DProcessorMain {
    public static void main(String[] args) {
        System.out.println("=== Vector3DProcessor ===");

        Vector3D v1 = new Vector3D(1, 2, 3);
        Vector3D v2 = new Vector3D(4, 5, 6);

        Vector3D vSum = Vector3DProcessor.sum(v1, v2);
        Vector3D vDif = Vector3DProcessor.difference(v1, v2);
        double dot = Vector3DProcessor.scalarProduct(v1, v2);
        Vector3D cross = Vector3DProcessor.vectorProduct(v1, v2);
        boolean collinear = Vector3DProcessor.isCollinear(v1, v2);

        System.out.println("v1 = (" + v1.getX() + "; " + v1.getY() + "; " + v1.getZ() + ")");
        System.out.println("v2 = (" + v2.getX() + "; " + v2.getY() + "; " + v2.getZ() + ")");

        System.out.println();
        System.out.println("Сумма v1 и v2: " + vSum);
        System.out.println("Разность v1 и v2: " + vDif);
        System.out.println("Скалярное произведение: " + dot);
        System.out.println("Векторное произведение: " + cross);
        System.out.println("v1 и v2 коллинеарны? " + collinear);
        System.out.println();
    }
}
