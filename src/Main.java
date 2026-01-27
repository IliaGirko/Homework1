public class Main {
    public static void main(String[] args) {
        byte age = 15;
        if (age < 18) {
            System.out.println("Если возраст человека равен " + age + " то он не достиг совершеннолетия, нужно немного подождать");
        } else {
            System.out.println("Если возраст человека равен " + age + " то он совершеннолетний");
        }

        byte temperature = 0;
        if (temperature > 5) {
            System.out.println("\nСегодня тепло, можно идти без шапки");
        } else {
            System.out.println("\nНа улице холодно, нужно надеть шапку");
        }

        byte speed = 60;
        if (speed > 60) {
            System.out.println("\nЕсли скорость " + speed + " км/ч, то придется заплатить штраф");
        } else {
            System.out.println("\nЕсли скорость " + speed + " км/ч, то можно ездить спокойно");
        }

        byte ageMan = 1;
        if (ageMan >= 2 && ageMan < 6) {
            System.out.println("\nЕсли возраст человека равен " + ageMan + ", то ему нужно ходить в детский сад");
        } else if (ageMan >= 7 && ageMan < 17) {
            System.out.println("\nЕсли возраст человека равен " + ageMan + ", то ему нужно ходить в школу");
        } else if (ageMan >= 18 && ageMan <= 24) {
            System.out.println("\nЕсли возраст человека равен " + ageMan + ", то ему нужно ходить в университет");
        } else if (ageMan > 24) {
            System.out.println("\nЕсли возраст человека равен " + ageMan + ", то ему нужно ходить на работу");
        } else {
            System.out.println("\nЕсли возраст человека равен " + ageMan + ", " +
                    "то по условиям задачи место его хождения не определено");
        }

        byte ageKid = 12;
        boolean presenceOfAnAccompanyingPerson = false;
        if (ageKid < 5) {
            System.out.println("\nЕсли возраст ребенка равен " + ageKid + ", то ему нельзя кататься на аттракционе");
        } else if (ageKid >= 5 && ageKid < 14) {
            if (presenceOfAnAccompanyingPerson) {
                System.out.println("\nЕсли возраст ребенка равен " + ageKid + ", то ему можно кататься на аттракционе");
            } else {
                System.out.println("\nЕсли возраст ребенка равен " + ageKid + ", то ему нельзя кататься на аттракционе");
            }
        } else {
            System.out.println("\nЕсли возраст ребенка равен " + ageKid + ", то ему можно кататься на аттракционе");
        }

        byte capacityOfOneTrainCar = 102;
        byte seats = 60;
        short numberOfPassengers = 200;
        if (numberOfPassengers < seats) {
            System.out.println("\nВ вагоне есть сидячие места");
        } else if (numberOfPassengers < capacityOfOneTrainCar) {
            System.out.println("\nВ вагоне есть стоячие места");
        } else {
            System.out.println("\nВагон полностью забит");
        }

        int one = 100000;
        int two = 10000;
        int three = 1000;
        if (one > two && one > three) {
            System.out.println("\nЧисло one больше остальных, его значение = " + one);
        } else if (two > one && two > three) {
            System.out.println("\nЧисло two больше остальных, его значение = " + two);
        } else if (three > one && three > two) {
            System.out.println("\nЧисло three больше остальных, его значение = " + three);
        } else if (three > one || two > one) {
            if (three == two) {
                System.out.println("\nНаибольших чисел два, это three и two их значение = " + three);
            }
        } else if (one > three || two > three) {
            if (one == two) {
                System.out.println("\nНаибольших чисел два, это one и two их значение = " + one);
            }
        } else if (one > two || three > two) {
            if (one == three) {
                System.out.println("\nНаибольших чисел два, это one и three их значение = " + one);
            }
        } else {
            System.out.println("\nВсе три числа равны друг другу, " + one + " = " + two + " = " + three);
        }
    }
}