package ru.yandex.practicum;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) throws IOException, WordNotFoundInDictionaryException {
        String log = "log.txt";
        Path path = Paths.get(log);
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
        WordleDictionaryLoader loader = new WordleDictionaryLoader();
        try {
            WordleDictionary dictionary = loader.loadWordsFromFile("words_ru.txt");
            WordleGame game = new WordleGame(dictionary);
            Scanner scanner = new Scanner(System.in);
            String answer = "";

            System.out.println("Добро пожаловать в игру Wordle!");
            System.out.println("Отгадайте загаданное слово из 5 букв!");

            while (game.getCurrentStep() <= game.getMaxSteps()) {
                System.out.println("Попытка №" + game.getCurrentStep() + ". Введите слово:");
                try {
                    answer = scanner.nextLine();
                    answer = answer.trim().toLowerCase();
                    if (answer.isEmpty()) {
                        System.out.println("Подсказка: " + game.getTipWord());
                    } else if (game.checkAnswer(answer)) {
                        System.out.println("Победа");
                        break;
                    } else {
                        System.out.println(game.searchSameLetters(answer));
                    }
                } catch (WordNotFoundInDictionaryException e) {
                    System.out.println(e.getMessage());
                    loader.writeLog(log, e.getMessage());
                }
            }

            if (game.getCurrentStep() > game.getMaxSteps()) {
                System.out.println("Поражение. Попыток больше нет. Загаданное слово: " + game.getTargetWord());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
            loader.writeLog(log, e.getMessage());
        }
    }
}
