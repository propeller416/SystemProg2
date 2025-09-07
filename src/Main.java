import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int a = scanner.nextInt();

        System.out.print("Введите второе число: ");
        int b = scanner.nextInt();

        System.out.println("\nВыберите метод умножения:");
        System.out.println("1. Метод сложения с циклом");
        System.out.println("2. Русский крестьянский метод");
        System.out.println("3. Рекурсивное сложение");
        System.out.println("4. Метод двоичного разложения");
        System.out.println("5. Метод логарифмов");
        System.out.println("6. Рекурсивное деление пополам");
        System.out.println("7. Метод с использованием Stream API");
        System.out.println("8. Метод с использованием формулы суммы квадратов");
        System.out.println("9. Метод с использованием битовых операций и маски");

        System.out.print("Введите номер метода (1-9): ");
        int choice = scanner.nextInt();

        int result = 0;

        switch (choice) {
            case 1:
                result = multiplyWithLoop(a, b);
                break;
            case 2:
                result = russianPeasant(a, b);
                break;
            case 3:
                result = recursiveAddition(a, b);
                break;
            case 4:
                result = binaryDecomposition(a, b);
                break;
            case 5:
                result = logMethod(a, b);
                break;
            case 6:
                result = recursiveHalving(a, b);
                break;
            case 7:
                result = streamMethod(a, b);
                break;
            case 8:
                result = squareSumMethod(a, b);
                break;
            case 9:
                result = bitMaskMethod(a, b);
                break;
            default:
                System.out.println("Неверный выбор метода!");
                scanner.close();
                return;
        }

        System.out.println("\nРезультат: " + result);
    }

    // Метод сложения с циклом (O(n))
    public static int multiplyWithLoop(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = 0;
        for (int i = 0; i < absB; i++) {
            result += absA;
        }
        return (a > 0) == (b > 0) ? result : -result;
    }

    // Русский крестьянский метод (O(log n))
    public static int russianPeasant(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = 0;
        while (absB > 0) {
            if ((absB & 1) != 0) {
                result += absA;
            }
            absA <<= 1;
            absB >>= 1;
        }
        return (a > 0) == (b > 0) ? result : -result;
    }

    // Рекурсивное сложение (O(n))
    public static int recursiveAddition(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (b == 1) return a;
        if (b == -1) return -a;
        return a + recursiveAddition(a, b > 0 ? b - 1 : b + 1);
    }

    // Метод двоичного разложения (O(log n))
    public static int binaryDecomposition(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = 0;
        while (absB != 0) {
            int shift = Integer.numberOfTrailingZeros(absB);
            result += absA << shift;
            absB -= 1 << shift;
        }
        return (a > 0) == (b > 0) ? result : -result;
    }

    // Использование логарифмов (O(1))
    public static int logMethod(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int sign = (a > 0) == (b > 0) ? 1 : -1;
        double logA = Math.log(Math.abs(a));
        double logB = Math.log(Math.abs(b));
        double result = Math.exp(logA + logB);
        return sign * (int) Math.round(result);
    }

    // Рекурсивное деление пополам (O(log n))
    public static int recursiveHalving(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (b == 1) return a;
        if (b == -1) return -a;

        int halfB = b / 2;
        int halfProduct = recursiveHalving(a, halfB);
        return halfProduct + halfProduct + (b % 2 != 0 ? a : 0);
    }

    // Метод с использованием Stream API (O(n))
    public static int streamMethod(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = IntStream.range(0, absB)
                .map(i -> absA)
                .sum();
        return (a > 0) == (b > 0) ? result : -result;
    }

    // Метод с использованием формулы суммы квадратов (O(1))
    public static int squareSumMethod(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int sum = a + b;
        int diff = a - b;
        return (sum * sum - diff * diff) / 4;
    }

    // Метод с использованием битовых операций и маски (O(log n))
    public static int bitMaskMethod(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = 0;
        int mask = 1;

        while (mask <= absB) {
            if ((absB & mask) != 0) {
                result += absA << Integer.numberOfTrailingZeros(mask);
            }
            mask <<= 1;
        }

        return (a > 0) == (b > 0) ? result : -result;
    }
}