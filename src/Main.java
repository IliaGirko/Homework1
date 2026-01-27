public class Main {
    public static void main(String[] args) {
        for (byte i = 1; i < 10; i += 1) {
            System.out.println(i);
        }
        System.out.println("\n");

        for (byte i = 10; i > 1; i -= 1) {
            System.out.println(i);
        }
        System.out.println("\n");

        for (byte i = 0; i < 17; i += 2) {
            System.out.println(i);
        }
        System.out.println("\n");

        for (byte i = 10; i > -10; i -= 1) {
            System.out.println(i);
        }
        System.out.println("\n");

        for (short i = 1904; i < 2096; i += 4) {
            System.out.println(i + "год является високосным");
        }
        System.out.println("\n");

        for (byte i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }
        System.out.println("\n");

        for (short i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }
        System.out.println("\n");

        short amount = 29000;
        int total = 0;
        for (byte i = 1; i <= 12; i += 1) {
            total += amount;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println("\n");

        short amountNew = 29000;
        float totalNew = 0;
        for (byte i = 1; i <= 12; i += 1) {
            totalNew *= 1.01;
            totalNew += amountNew;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + totalNew + " рублей");
        }
        System.out.println("\n");

        for (byte i = 1; i <= 10; i += 1) {
            System.out.println("2*" + i + "=" + (i * 2));
        }
    }
}