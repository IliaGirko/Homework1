import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array1 = new int[3];
        array1[0] = 1;
        array1[1] = 2;
        array1[2] = 3;
        for (int i = 0; i < array1.length; i++) {
            if (i == array1.length - 1) {
                System.out.print(array1[i] + "");
                break;
            }
            System.out.print(array1[i] + ", ");
        }
        System.out.println("\n");

        float[] array2 = {1.57f, 7.654f, 9.986f};
        for (int i = 0; i < array2.length; i++) {
            if (i == array2.length - 1) {
                System.out.print(array2[i] + "");
                break;
            }
            System.out.print(array2[i] + ", ");
        }
        System.out.println("\n");

        byte[] array3 = new byte[3];
        for (byte i = 0; i < array3.length; i++) {
            array3[i] = i;
            if (i == array3.length - 1) {
                System.out.print(array3[i] + "");
                break;
            }
            System.out.print(array3[i] + ", ");
        }
        System.out.println("\n");


        for (int i = array1.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(array1[i] + "");
                break;
            }
            System.out.print(array1[i] + ", ");
        }
        System.out.println("\n");


        for (int i = array2.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(array2[i] + "");
                break;
            }
            System.out.print(array2[i] + ", ");
        }
        System.out.println("\n");


        for (int i = array3.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(array3[i] + "");
                break;
            }
            System.out.print(array3[i] + ", ");
        }
        System.out.println("\n");


        for (int i = 0; i < array1.length; i++) {
            if (array1[i] % 2 != 0) {
                array1[i]++;
            }
        }
        System.out.print(Arrays.toString(array1));
    }
}