import java.util.Random;
import java.util.Scanner;

public class BigMonster extends Monster {
    private String image = "\uD83D\uDC79";
    private final Random r = new Random();

    public BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return this.image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean taskMonster(int difficulty) {
        System.out.println(this.image + " бросает вам вызов!");

        int min = 1;
        int max = 5 + (difficulty - 1) * 2;

        int secretNumber = r.nextInt(max - min + 1) + min;
        Scanner sc = new Scanner(System.in);

        System.out.println("У вас 2 попытки, чтобы угадать число от " + min + " до " + max + ".");

        for (int attempt = 1; attempt <= 2; attempt++) {
            System.out.print("Попытка " + attempt + ": ");
            int userGuess = sc.nextInt();

            if (userGuess == secretNumber) {
                System.out.println("Правильно! Монстр восхищён и пропускает вас.");
                return true;
            } else {
                int diff = userGuess - secretNumber;
                if (diff > 0) {
                    System.out.println("Слишком много! Попробуйте меньше.");
                } else {
                    System.out.println("Слишком мало! Попробуйте больше.");
                }

                if (attempt == 2) {
                    System.out.println("Неверно! Загаданное число было " + secretNumber + ". Монстр атакует!");
                }
            }
        }

        return false;
    }
}
