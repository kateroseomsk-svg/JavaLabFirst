public class Vector3DArrayMain {
    public static void main(String[] args) {
        System.out.println("=== Vector3DArray ===");

        Vector3DArray array = new Vector3DArray(3);
        array.setVector(0, new Vector3D(3, -4, 5));
        array.setVector(1, new Vector3D(-2, 7, 1));
        array.setVector(2, new Vector3D(6, 0, -8));

        System.out.println();
        System.out.println("Размер массива: " + array.length());
        System.out.println("Максимальная длина вектора в массиве: " + array.maxLength());

        Vector3D searchVec = new Vector3D(6, 0, -8);
        System.out.println("Индекс вектора " + searchVec + ": " + array.findVector(searchVec));

        System.out.println("Сумма всех векторов: " + array.sumAll());

        //лин комб: 2*v0 + 3*v1 + 4*v2
        double[] coeffs = {2.0, 3.0, 4.0};
        System.out.println("Линейная комбинация: " + array.linearCombination(coeffs));

        Point3D p = new Point3D(-5, 10, 2);
        Point3D[] shifted = array.shiftPoint(p);
        System.out.println("Сдвиг точки " + p + " на векторы массива:");
        for (int i = 0; i < shifted.length; i++) {
            System.out.println("  вектор " + i + " -> " + shifted[i]);
        }
    }
}
