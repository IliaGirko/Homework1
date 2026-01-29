import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        int auditedLeapYear = 1784;
        printLeapOrNotYear(auditedLeapYear);
        System.out.println('\n');

        int currentYear = LocalDate.now().getYear();
        int clientOS = 0;
        updateMobileApp(clientOS, currentYear);
        System.out.println('\n');

        short deliveryDistance = 1;
        int deliveryDays = deliveryDays(deliveryDistance);
    }

    public static int deliveryDays(short deliveryDistance){
        if (deliveryDistance < 20) {
            System.out.println("\nПотребуется дней: 1");
            return 1;
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("\nПотребуется дней: 2");
            return 2;
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            System.out.println("\nПотребуется дней: 3");
            return 3;
        } else {
            System.out.println("\nДоставки нет");
            return 0;
        }
    }

    public static void updateMobileApp(int typeOS, int year) {
        if (typeOS == 0 && year >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (typeOS == 0 && year < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (typeOS == 1 && year >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }
    }

    public static void printLeapOrNotYear(int year) {
        boolean leapYear = checkYear((float) year);

        if (leapYear) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }

    public static boolean checkYear(float year) {
        float firstLeapYear = 1584f;
        float todayYear = year;
        boolean leapYear = false;
        float multipleFourHundred = (todayYear - firstLeapYear) / 400;
        float multipleOneHundred = (todayYear - firstLeapYear) / 100;
        float multipleFour = (todayYear - firstLeapYear) / 4;

        if (todayYear > 1584) {
            if (multipleFourHundred % 1 == 0) {
                leapYear = true;
            } else if (multipleOneHundred % 1 == 0 || multipleFour % 1 > 0) {
                leapYear = false;
            } else {
                leapYear = true;
            }
        } else {
            System.out.println("Год должен быть более 1584");
        }
        return leapYear;
    }
}