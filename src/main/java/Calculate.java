public class Calculate {
    public static void main(String[] args) {
        System.out.println("Hello from Calculator");

        showInfo(summ(50.5, 60.85));
    }

    public static void showInfo(double result) {
        System.out.printf("Результат вычислений: %.2f", result);
    }

    public static double summ(double num1, double num2) {
        return num1 + num2;
    }
}
