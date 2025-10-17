public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("Задача №2");
        for (int a = 10; a > 0; a--) {
            System.out.println(a);
        }
        System.out.println("Задача №3");
        for (int b = 0; b < 17; b += 2) {
            System.out.println(b);
        }
        System.out.println("Задача №4");
        for (int c = 10; c >= -10; c--) {
            System.out.println(c);
        }
        System.out.println("Задача №5");
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " является високосным");
        }
        System.out.println("Задача №6");
        for (int d = 7; d <= 98; d += 7) {
            System.out.println(d);
        }
        System.out.println("Задача №7");
        for (int e = 1; e <= 512; e *= 2) {
            System.out.println(e);
        }
        System.out.println("Задача №8");
        int savings = 29000;
        int totalSavings = 0;
        for (int month = 1; month <= 12; month++) {
            totalSavings = totalSavings + savings;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + totalSavings + " рублей");
        }
        System.out.println("Задача №9");
        int savings2 = 29000;
        int totalSavings2 = 0;
        for (int month2 = 1; month2 <= 12; month2++) {
            totalSavings2 = totalSavings2 + totalSavings2 / 100;
            totalSavings2 = totalSavings2 + savings2;
            System.out.println("Месяц " + month2 + ", сумма накоплений равна " + totalSavings2 + " рублей");
        }
        System.out.println("Задача №10");
        int number = 2;
        int result;
        for (int f = 1; f <= 10; f++) {
            result = number * f;
            System.out.println(number + " * " + f + " = " + result);
        }
    }
}