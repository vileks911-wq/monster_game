//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String castle = "\ud83c\udff0";
        int sizeBoard = 5;
        Person person = new Person(sizeBoard);
        int step = 0;
        String[][] board = new String[sizeBoard][sizeBoard];

        for(int y = 0; y < sizeBoard; ++y) {
            for(int x = 0; x < sizeBoard; ++x) {
                board[y][x] = "  ";
            }
        }

        int countMonster = sizeBoard * sizeBoard - sizeBoard - 5;
        Random r = new Random();
        Monster[] arrMonster = new Monster[countMonster + 1];
        int count = 0;

        while(count <= countMonster) {
            Monster test;
            if (r.nextBoolean()) {
                test = new Monster(sizeBoard);
            } else {
                test = new BigMonster(sizeBoard);
            }

            if (board[test.getY()][test.getX()].equals("  ")) {
                board[test.getY()][test.getX()] = test.getImage();
                arrMonster[count] = test;
                ++count;
            }
        }

        int castleX = r.nextInt(sizeBoard);
        int castleY = 0;
        board[castleY][castleX] = castle;
        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");
        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();
        System.out.println("Ваш ответ:\t" + answer);
        switch (answer) {
            case "ДА":
                System.out.println("Выбери сложность игры(от 1 до 5):");
                int difficultGame = sc.nextInt();
                System.out.println("Выбранная сложность:\t" + difficultGame);

                while(true) {
                    board[person.getY() - 1][person.getX() - 1] = person.getImage();
                    outputBoard(board, person.getLive());
                    if (person.getLive() <= 0) {
                        System.out.println("Игра окончена! У вас не осталось жизней.");
                        return;
                    }

                    PrintStream var10000 = System.out;
                    int var10001 = person.getX();
                    var10000.println("Введите куда будет ходить персонаж (ход возможен только по вертикали и горизонтали на одну клетку;\nКоординаты персонажа - (x: " + var10001 + ", y: " + person.getY() + "))");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    if (person.moveCorrect(x, y)) {
                        String next = board[y - 1][x - 1];
                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  ";
                            person.move(x, y);
                            ++step;
                            var10000 = System.out;
                            var10001 = person.getX();
                            var10000.println("Ход корректный; Новые координаты: " + var10001 + ", " + person.getY() + "\nХод номер: " + step);
                        } else {
                            if (next.equals(castle)) {
                                System.out.println("Вы прошли игру!");
                                return;
                            }

                            for(Monster monster : arrMonster) {
                                if (monster.conflictPerson(x, y)) {
                                    if (monster.taskMonster(difficultGame)) {
                                        board[person.getY() - 1][person.getX() - 1] = "  ";
                                        person.move(x, y);
                                    } else {
                                        person.downLive();
                                        if (person.getLive() <= 0) {
                                            System.out.println("Вы потеряли последнюю жизнь! Игра окончена.");
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("Некорректный ход");
                    }
                }
            case "НЕТ":
                System.out.println("Жаль, приходи еще!");
                break;
            default:
                System.out.println("Данные введены некорректно");
        }

    }

    static void outputBoard(String[][] board, int live) {
        String leftBlock = "| ";
        String rightBlock = "|";
        String wall = "+ —— + —— + —— + —— + —— +";

        for(String[] raw : board) {
            System.out.println(wall);

            for(String col : raw) {
                System.out.print(leftBlock + col + " ");
            }

            System.out.println(rightBlock);
        }

        System.out.println(wall);
        System.out.println("Количество жизней:\t" + live + "\n");
    }
}
