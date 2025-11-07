import  java.util.Scanner;
import java.util.Random;

public class Main
{
    public static void main(String[] args)
    {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int gameRestart = 1;

        while(gameRestart == 1)
        {
            int randomNumber = random.nextInt(0, 10);
            System.out.println("Начало игры, у вас есть 3 попытки: ");

            for (int i = 1; i <= 3; i++)
            {
                int inputNumber = scanner.nextInt();
                if (randomNumber == inputNumber)
                {
                    System.out.println("Число угадано верно");
                    break;
                }

                else if (randomNumber < inputNumber)
                {
                    System.out.println("Введенное число больше загаданного");
                }

                else
                {
                    System.out.println("Введенное число меньше загаданного");
                }

            }

            System.out.print("Хотите сыграть ещё раз? (1 - Да, 0 - Нет): ");
            int restartChoice = scanner.nextInt();
            if (restartChoice != 1)
            {
                gameRestart = 0;
            }
        }
    }
}