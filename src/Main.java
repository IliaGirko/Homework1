public class Main {
    public static void main(String[] args) {
        byte clientOS = 0;
        short clientDeviceYear = 2010;
        if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear >= 2015){
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }

        float firstLeapYear = 1584f;
        float todayYear = 1988f;
        if (todayYear > 1584) {
            float multipleFourHundred = (todayYear - firstLeapYear) / 400;
            float multipleOneHundred = (todayYear - firstLeapYear) / 100;
            float multipleFour = (todayYear - firstLeapYear) / 4;

            if (multipleFourHundred % 1 == 0) {
                System.out.println("\n" + (int)todayYear + " год является високосным");
            } else if (multipleOneHundred % 1 == 0) {
                System.out.println("\n" + (int)todayYear + " год не является високосным");
            } else if (multipleFour % 1 > 0) {
                System.out.println("\n" + (int)todayYear + " год не является високосным");
            } else {
                System.out.println("\n" + (int)todayYear + " год является високосным");
            }
        } else {
            System.out.println("\nГод должен быть более 1584");
        }

        short deliveryDistance = 95;
        if (deliveryDistance < 20) {
            System.out.println("\nПотребуется дней: 1");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("\nПотребуется дней: 2");
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            System.out.println("\nПотребуется дней: 3");
        } else {
            System.out.println("\nДоставки нет");
        }

        byte monthNumber = 12;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println("\nЗима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("\nВесна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("\nЛето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("\nОсень");
                break;
            default:
                System.out.println("\nТакого месяца нет))");
        }
    }
}