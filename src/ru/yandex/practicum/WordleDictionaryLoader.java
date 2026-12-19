package ru.yandex.practicum;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.ArrayList;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {

    public WordleDictionary loadWordsFromFile(String fileName) throws IOException {
        WordleDictionary dictionary = new WordleDictionary();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            while (br.ready()) {
                dictionary.setWord(br.readLine());
            }
            return dictionary;
        } catch (IOException e) {
            throw new IOException("Ошибка: Загрузка файла не удалась");
        }
    }

    public void writeLog(String log, String message) throws IOException {
        try (FileWriter fw = new FileWriter(log, StandardCharsets.UTF_8, true)) {
            fw.write(message);
            fw.write("\n");
        } catch (IOException e) {
            throw new IOException("Ошибка: Запись данных в журнал не удалась");
        }
    }
}
