package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.*;
import java.io.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

class WordleTest {
    static WordleDictionaryLoader loader = new WordleDictionaryLoader();
    static WordleDictionary dictionary;

    @BeforeAll
    static void BeforeAll() throws IOException {
    }

    @BeforeEach
    void BeforeEach() throws IOException {

    }

    @Test
    void badDictionaryThrowsIOException() throws IOException {
        boolean thrown = false;
        try {
            WordleDictionary badDictionary = loader.loadWordsFromFile("word_ru.txt");
        } catch (IOException e) {
            thrown = true;
            assertEquals("Ошибка: Загрузка файла не удалась", e.getMessage());
        }

        assertTrue(thrown);
    }

    @Test
    void goodDictionaryLoadsGood() throws IOException {
        dictionary = loader.loadWordsFromFile("words_ru.txt");
        assertNotNull(dictionary);
        System.out.println(dictionary.getWordsListSize());
    }

    @Test
    void allWordsLengthIsFive() throws IOException {
        dictionary = loader.loadWordsFromFile("words_ru.txt");
        boolean notFive = false;
        List<String> words = dictionary.getWordsList();
        for (String word : words) {
            if (word.length() != 5) {
                notFive = true;
            }
        }

        assertFalse(notFive);
    }

    @Test
    void wordleLogExists() {
        assertTrue(Files.exists(Paths.get("log.txt")));
    }

    @Test
    void onlyFiveLengthWordsChangeStep() throws IOException, WordNotFoundInDictionaryException {
        dictionary = loader.loadWordsFromFile("words_ru.txt");
        WordleGame game = new WordleGame(dictionary);
        List<String> testAnswers = new ArrayList<>();
        String badAnswer1 = "кот";
        String badAnswer2 = "проекция";
        String badAnswer3 = "VOVKA";
        String badAnswer4 = "шг7ри";
        String goodAnswer = "парус";

        testAnswers.add(badAnswer1);
        testAnswers.add(badAnswer2);
        testAnswers.add(badAnswer3);
        testAnswers.add(badAnswer4);
        testAnswers.add(goodAnswer);

        assertEquals(1, game.getCurrentStep());

        for (String answer : testAnswers) {
            try {
                game.checkAnswer(answer);
            } catch (WordNotFoundInDictionaryException e) {
                if (e.getMessage().equals("Длина слова не соответствует 5. Попытка не защитана")) {
                    assertEquals("Длина слова не соответствует 5. Попытка не защитана", e.getMessage());
                } else {
                    assertEquals("Слова нет в словаре. Попытка не защитана", e.getMessage());
                }
            }
        }
        assertEquals(2, game.getCurrentStep());
    }

    @Test
    void gameCanGiveTip() throws IOException, WordNotFoundInDictionaryException {
        dictionary = loader.loadWordsFromFile("words_ru.txt");
        WordleGame game = new WordleGame(dictionary);
        String goodAnswer = "парус";
        game.checkAnswer(goodAnswer);
        assertEquals(2, game.getCurrentStep());

        System.out.println(game.searchSameLetters("парус"));
        String tip = game.getTipWord();
        assertNotNull(tip);
        System.out.println(tip);
        System.out.println(game.getTargetWord());
    }
}
