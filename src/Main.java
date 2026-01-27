public class Main {
    public static void main(String[] args) {
        byte alpha = 1;
        System.out.println("Значение переменной alpha с типом byte равно " + alpha);
        short beta = 1;
        System.out.println("Значение переменной beta с типом short равно " + beta);
        int delta = 1;
        System.out.println("Значение переменной delta с типом int равно " + delta);
        long omega = 1;
        System.out.println("Значение переменной omega с типом long равно " + omega);
        float egg = 1;
        System.out.println("Значение переменной egg с типом float равно " + egg);
        double eggs = 1;
        System.out.println("Значение переменной eggs с типом double равно " + eggs);

        float first = 27.12f;
        long first1 = 987678965549L;
        float first2 = 2.786f;
        short first3 = 569;
        int first4 = -159;
        short first5 = 27897;
        byte first6 = 67;

        byte quantityStudentsFirstTeacher = 23;
        byte quantityStudentsSecondTeacher = 27;
        byte quantityStudentsThirdTeacher = 30;
        short totalPaper = 480;
        int enoughEachStudent = totalPaper /
                (quantityStudentsFirstTeacher + quantityStudentsSecondTeacher + quantityStudentsThirdTeacher);
        System.out.println("\nНа каждого ученика рассчитано " + enoughEachStudent + " листов бумаги");

        byte performanceMachineToTwoMinute = 16;
        byte timeLimit1 = 2;
        int performanceMachine = performanceMachineToTwoMinute / timeLimit1;
        byte timeLimit2 = 20;
        int performanceMachine2 = performanceMachine * timeLimit2;
        System.out.println("\nЗа 20 минут машина произвела " + performanceMachine2 + " штук бутылок");
        short timeLimit3 = 60 * 24;
        int performanceMachine3 = performanceMachine * timeLimit3;
        System.out.println("За сутки машина произвела " + performanceMachine3 + " штук бутылок");
        short timeLimit4 = 60 * 24 * 3;
        int performanceMachine4 = performanceMachine * timeLimit4;
        System.out.println("За 3 дня машина произвела " + performanceMachine4 + " штук бутылок");
        int timeLimit5 = 60 * 24 * 30;
        int performanceMachine5 = performanceMachine * timeLimit5;
        System.out.println("За 1 месяц машина произвела " + performanceMachine5 + " штук бутылок");

        byte allCountForSchool = 120;
        byte rateWhitePaint = 2;
        byte rateBrownPaint = 4;
        int countClassRoom = allCountForSchool / (rateWhitePaint + rateBrownPaint);
        int allWhitePaint = countClassRoom * rateWhitePaint;
        int allBrownPaint = countClassRoom * rateBrownPaint;
        System.out.println("\nВ школе, где " + countClassRoom + " классов, нужно " + allWhitePaint +
                " банок белой краски и " + allBrownPaint + " банок коричневой краски");

        byte weightBanan = 80;
        byte countBananas = 5;
        float weightMilk = 1.05f;
        short countMilk = 200;
        byte weightIceCream = 100;
        byte countIceCream = 2;
        byte weightEgg = 70;
        byte countEggs = 4;
        float totalWeight =
                (weightBanan * countBananas + weightMilk * countMilk + weightIceCream * countIceCream +
                        weightEgg * countEggs);
        System.out.println("\nОбщий вес по рецепту = " + totalWeight + " грамм. (" + totalWeight / 1000 + " кг.)");

        short resultWeight = 7000;
        short firstPlan = 250;
        short secondPlan = 500;
        int daysToFirstPlan = resultWeight / firstPlan;
        int daysToSecondPlan = resultWeight / secondPlan;
        System.out.println("\nПо плану похудения со сбросом веса по " + firstPlan + " грамм ежедневно, " +
                "может потребоваться " + daysToFirstPlan + " дней в среднем, чтобы добиться результата похудения.");
        System.out.println("По плану похудения со сбросом веса по " + secondPlan + " грамм ежедневно, " +
                "может потребоваться " + daysToSecondPlan + " дней в среднем, чтобы добиться результата похудения.");

        int salaryMasha = 67760;
        int salaryDenis = 83690;
        int salaryKristina = 76230;
        float increase = 1.1f;
        float newSalaryMasha = salaryMasha * increase;
        float newSalaryDenis = salaryDenis * increase;
        float newSalaryKristina = salaryKristina * increase;
        float oddsMasha = newSalaryMasha - salaryMasha;
        float oddsDenis = newSalaryDenis - salaryDenis;
        float oddsKristina = newSalaryKristina - salaryKristina;
        System.out.println("\nМаша теперь получает " + newSalaryMasha + " рублей. " +
                "Годовой доход вырос на " + oddsMasha + " рублей");
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. " +
                "Годовой доход вырос на " + oddsDenis + " рублей");
        System.out.println("Кристина теперь получает " + newSalaryKristina + " рублей. " +
                "Годовой доход вырос на " + oddsKristina + " рублей");
    }
}