public class Main {
    public static void main(String[] args) {
        task1();
    }

    public static int[] generateRandomArray() {
        java.util.Random random = new java.util.Random();
        int[] arr = new int[30];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100_000) + 100_000;
        }
        return arr;
    }

    public static void task1() {
        int[] arr = generateRandomArray();
        int total = 0;
        int minimal = 1_000_000;
        int maximum = -1;
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i : arr) {
            total += i;
            if (i > maximum) {
                maximum = i;
            }
            if (i < minimal) {
                minimal = i;
            }
        }
        for (int i = reverseFullName.length - 1; i >= 0; i--) {
            System.out.print(reverseFullName[i]);
        }
        float average = (float)total / arr.length;
        System.out.println("\n");
        System.out.println("Сумма трат за месяц составила " + total + " рублей");
        System.out.println("Минимальная сумма трат за день составила " + minimal + " рублей. " +
                "Максимальная сумма трат за день составила " + maximum + " рублей");
        System.out.println("Средняя сумма трат за месяц составила " + average + " рублей");
    }
}