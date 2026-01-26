public class Main {
    public static void main(String[] args) {
        System.out.println("Привет, мир.");

        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);
        dog += 4;
        cat += 4;
        paper += 4;
        System.out.println("\ndog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);
        dog -= 3.5;
        cat -= 1.6;
        paper -= 7639;
        System.out.println("\ndog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);

        var friend = 19;
        System.out.println("\nfriend = " + friend);
        friend += 2;
        System.out.println("friend = " + friend);
        friend /= 7;
        System.out.println("friend = " + friend);

        var frog = 3.5;
        System.out.println("\nfrog = " + frog);
        frog *= 10;
        System.out.println("frog = " + frog);
        frog /= 3.5;
        System.out.println("frog = " + frog);
        frog += 4;
        System.out.println("frog = " + frog);

        var weightFirstBoxer = 78.2;
        var weightSecondBoxer = 82.7;
        System.out.println("\nTotal weight boxers = " + (weightFirstBoxer + weightSecondBoxer));
        System.out.println("The difference in weight between boxers = " + (weightSecondBoxer - weightFirstBoxer));

        if (weightFirstBoxer > weightSecondBoxer) {
            System.out.println("\nThe difference in weight between boxers = " + (weightFirstBoxer - weightSecondBoxer));
            System.out.println("The difference in weight between boxers = " + (weightFirstBoxer % weightSecondBoxer));
        }
        else {
            System.out.println("\nThe difference in weight between boxers = " + (weightSecondBoxer - weightFirstBoxer));
            System.out.println("The difference in weight between boxers = " + (weightSecondBoxer % weightFirstBoxer));
        }

        var totalTime = 640;
        var workTime = 8;
        var quantityEmployee = totalTime / workTime;
        System.out.println("\nВсего работников в компании - " + quantityEmployee + " человек");
        quantityEmployee += 94;
        var newWorkTime = totalTime / quantityEmployee;
        System.out.println("\nЕсли в компании работает " + quantityEmployee +" человек, то всего " +
                newWorkTime + " часов работы может быть поделено между сотрудниками");
    }
}
