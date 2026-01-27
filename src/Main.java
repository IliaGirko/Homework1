public class Main {
    public static void main(String[] args) {
        float total = 0;
        short pay = 15000;
        byte i = 0;
        while (total < 2_459_000) {
            total *= 1.01;
            total += pay;
            i += 1;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println("\n");

        byte j = 1;
        while (j < 11) {
            System.out.print(j + " ");
            j += 1;
        }
        System.out.println("\n");
        for (byte z = 10; z > 0; z--) {
            System.out.print(z + " ");
        }
        System.out.println("\n");

        int countPeopleOfTheCountryY = 12_000_000;
        byte birthRate = 17;
        byte mortality = 8;
        short rate = 1000;
        int newCountPeopleOfTheCountryY = countPeopleOfTheCountryY;
        for (byte x = 1; x <= 10; x++) {
            newCountPeopleOfTheCountryY += (birthRate - mortality) * (newCountPeopleOfTheCountryY / rate);
            System.out.println("Год " + x + ", численность населения составляет " + newCountPeopleOfTheCountryY);
        }

        System.out.println("\n");
        float totalNew = 0;
        short payOneMonth = 15000;
        byte q = 0;
        while (totalNew < 12_000_000) {
            totalNew *= 1.07;
            totalNew += payOneMonth;
            q += 1;
            System.out.println("Месяц " + q + ", сумма накоплений равна " + (int) totalNew + " рублей");
        }

        System.out.println("\n");
        float totalNew1 = 0;
        short payOneMonth1 = 15000;
        byte w = 0;
        while (totalNew1 < 12_000_000) {
            totalNew1 *= 1.07;
            totalNew1 += payOneMonth1;
            w += 1;
            if (w % 6 == 0) {
                System.out.println("Месяц " + w + ", сумма накоплений равна " + (int) totalNew1 + " рублей");
            }
        }

        System.out.println("\n");
        float totalNew2 = 0;
        short payOneMonth2 = 15000;
        byte r = 0;
        while (r <= (12 * 9)) {
            totalNew2 *= 1.07;
            totalNew2 += payOneMonth2;
            r += 1;
            if (r % 6 == 0) {
                System.out.println("Месяц " + r + ", сумма накоплений равна " + (int) totalNew2 + " рублей");
            }
        }

        System.out.println("\n");
        byte day = 1;
        if (day >= 1 && day <= 7) {
            for (byte a = day, s = 0; a <= 31; a++, s++) {
                if (a == day || s % 7 == 0) {
                    System.out.println("Сегодня пятница, " + a + "-е число. Необходимо подготовить отчет");
                }
            }
        } else {
            System.out.println("Выберите число от 1 до 7 включительно");
        }

        System.out.println("\n");
        char year = 2021;
        if (year - 200 > 0) {
            for (int d = year - 200; d <= year + 100; d++) {
                if (d % 79 == 0) {
                    System.out.println(d);
                }
            }
        } else {
            System.out.println("Выберите год не менее 200");
        }
    }
}