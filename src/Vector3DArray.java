public class Vector3DArray {
    private Vector3D[] vectors;

    public Vector3DArray(int size) {
        vectors = new Vector3D[size];
        for (int i = 0; i < size; i++) {
            vectors[i] = new Vector3D();
        }
    }

    public int length() {
        return vectors.length;
    }

    public void setVector(int index, Vector3D vec) {
        if (index >= 0 && index < vectors.length) {
            vectors[index] = vec;
        } else {
            System.out.println("Ошибка: индекс вне границ массива.");
        }
    }

    public Vector3D getVector(int index) {
        if (index >= 0 && index < vectors.length) {
            return vectors[index];
        }
        System.out.println("Ошибка: индекс вне границ массива.");
        return new Vector3D();
    }


    public double maxLength() {
        double max = 0;
        for (Vector3D vec : vectors) {
            if (vec.length() > max) max = vec.length();
        }
        return max;
    }

    public int findVector(Vector3D target) {
        for (int i = 0; i < vectors.length; i++) {
            if (vectors[i].equalsVector(target)) {
                return i;
            }
        }
        return -1;
    }

    public Vector3D sumAll() {
        Vector3D sum = new Vector3D();
        for (Vector3D vec : vectors) {
            sum = Vector3DProcessor.sum(sum, vec);
        }
        return sum;
    }

    public Vector3D linearCombination(double[] coefficients) {
        if (coefficients == null || coefficients.length != vectors.length) {
            System.out.println("Ошибка! Длина массива коэффициентов не совпадает с длиной массива векторов.");
            return new Vector3D();
        }
        Vector3D result = new Vector3D();
        for (int i = 0; i < vectors.length; i++) {
            Vector3D temp = new Vector3D(
                    vectors[i].getX() * coefficients[i],
                    vectors[i].getY() * coefficients[i],
                    vectors[i].getZ() * coefficients[i]
            );
            result = Vector3DProcessor.sum(result, temp);
        }
        return result;
    }

    public Point3D[] shiftPoint(Point3D point) {
        Point3D[] shift = new Point3D[vectors.length];
        for (int i = 0; i < vectors.length; i++) {
            shift[i] = new Point3D(
                    point.getX() + vectors[i].getX(),
                    point.getY() + vectors[i].getY(),
                    point.getZ() + vectors[i].getZ()
            );
        }
        return shift;
    }
}
