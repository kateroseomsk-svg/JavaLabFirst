import java.util.Scanner;

public class Main {
    public static void printHello() {
        System.out.println(" Hello World!");
    }

    public static void Function_2() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print first double num: ");
        double a = scanner.nextDouble();
        System.out.println("Print second double  num: ");
        double b = scanner.nextDouble();
        System.out.println("Print third double num: ");
        double c = scanner.nextDouble();

        double min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        double max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        double middle = a + b + c - min - max;
        System.out.println("a * b * c = " + a * b * c);
        System.out.println(" (a + b + c) / 3 = " + (a + b + c) / 3.0);
        System.out.println("Nums in progress: " + min + " " + middle + " " + max);
    }

    public static void Function_3() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print first int num: ");
        int a = scanner.nextInt();
        System.out.println("Print second int num: ");
        int b = scanner.nextInt();
        System.out.println("Print third int num: ");
        int c = scanner.nextInt();

        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        int middle = a + b + c - min - max;
        System.out.println("a * b * c = " + a * b * c);
        System.out.println(" (a + b + c) / 3 = " + Math.round((a + b + c) / 3.0));
        System.out.println("Nums in progress: " + max + " " + middle + " " + min);
    }

    public static void Function_4() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print first double num: ");
        double a = scanner.nextDouble();
        System.out.println("Print second double num: ");
        double b = scanner.nextDouble();
        System.out.println("Print third double num: ");
        double c = scanner.nextDouble();

        double x;

        if (a == 0) {
            System.out.println("It's not the square yravnenie");
            return;
        }

        double D = b * b - (4 * a * c);
        double sqrtD = Math.sqrt(D);
        if (D == 0) {
            System.out.println("Yravnenie has 1 root");
            x = (-b) / (2 * a);
            System.out.println("x = " + x);
        } else if (D > 0) {
            System.out.println("Yravnenie has 2 roots");
            double x1 = (-b + sqrtD) / (2 * a);
            double x2 = (-b - sqrtD) / (2 * a);
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        } else {  //D < 0
            System.out.println("Yravnenie has no roots");
        }
    }

    public static void tabulateSin() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите начало отрезка: ");
        double beg = scanner.nextDouble();
        System.out.println("Введите конец отрезка: ");
        double end = scanner.nextDouble();
        System.out.println("Введите шаг: ");
        double shag = scanner.nextDouble();
        if (beg > end) {
            System.out.println("Ошибка! Начало не может быть больше конца");
            return;
        }
        if (shag <= 0) {
            System.out.println("Ошибка! Шаг должен быть >= 0");
            return;
        }

        for (double i = beg; i <= end; i += shag) {
            System.out.println("Sin(" + i + ") = " + Math.sin(i) + " ");
        }
    }

    public static void Function_6() {
        //a1x + b1y = c1;
        //a2x + b2y = c2;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первый коэфицент 1 ур-я: ");
        double a1 = scanner.nextDouble();
        System.out.println("Введите второй коэфицент 1 ур-я: ");
        double b1 = scanner.nextDouble();
        System.out.println("Введите третий коэфицент 1 ур-я: ");
        double c1 = scanner.nextDouble();
        System.out.println("Введите первый коэфицент 2 ур-я: ");
        double a2 = scanner.nextDouble();
        System.out.println("Введите второй коэфицент 2 ур-я: ");
        double b2 = scanner.nextDouble();
        System.out.println("Введите третий коэфицент 1 ур-я: ");
        double c2 = scanner.nextDouble();
        double D = a1 * b2 - a2 * b1;
        double Dx = c1 * b2 - c2 * b1;
        double Dy = a1 * c2 - a2 * c1;
        double x, y;
        if (D != 0) {
            x = Dx / D;
            y = Dy / D;
            System.out.println("x = " + x);
            System.out.println("y = " + y);
        } else if (Dx != 0 || Dy != 0) {
            System.out.println("System has no solution");
            return;
        } else {
            System.out.println("System has infinity solutions");
            return;
        }
    }

    //camelCase
    public static void Function_7() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите x: ");
        double x = scanner.nextDouble();
        System.out.print("Введите точность: ");
        double epsilon = scanner.nextDouble();
        if (epsilon <= 0) {
            System.out.println("Ошибка! Точность должна быть >= 0");
            return;
        }
        double sum = 0;
        double term = 1;     //первый член ряда
        int n = 0;          //номер текущего члена
        int maxIterations = 1000; //защита от бесконечного цикла
        while (Math.abs(term) >= epsilon && n < maxIterations) {
            sum += term;
            n++;
            term = term * x / n;
        }
        if (n >= maxIterations) {
            System.out.println(" Достигнут лимит итераций!");
        }
        System.out.printf("exp(%.2f) = %.10f\n", x, sum);
    }

    public static void main(String[] args) {
        printHello();
        Function_2();
        Function_3();
        Function_4();
        tabulateSin();
        Function_6();
        Function_7();
    }
}