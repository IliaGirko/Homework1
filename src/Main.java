public class Main {
    public static void main(String[] args) {
        printLeapOrNotYear(1784);
    }


    public static void printLeapOrNotYear(int year) {
        boolean leapYear = checkYear((float)year);

        if (leapYear){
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
            } else if (multipleOneHundred % 1 == 0) {
                leapYear = false;
            } else if (multipleFour % 1 > 0) {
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