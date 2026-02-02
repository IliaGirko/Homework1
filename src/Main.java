public class Main {
    public static void main(String[] args) {
        Author levTolstoy = new Author("Lev", "Tolstoy");
        Author king = new Author("Stiven", "King");
        Book fahrenheit451 = new Book("451 Fahrenheit", levTolstoy, 1958);
        Book down = new Book("Down", levTolstoy, 1962);
        Book crazyTrain = new Book("Crazy Train", king, 1978);
        Book frog = new Book("Frog", king, 1982);
        crazyTrain.setYearOfPublication(2015);

        System.out.println(levTolstoy);
        System.out.println(frog);

    }
}