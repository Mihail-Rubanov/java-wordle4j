package ru.yandex.practicum;

import java.util.*;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {
    private static final int MAX_STEPS = 6;

    private Random random = new Random();
    private List<String> answersStory = new LinkedList<>();
    private List<String> sameLetters = new ArrayList<>(); // массив букв для нахождения подсказки
    private List<String> containLetters = new ArrayList<>();
    private List<String> wrongLetters = new ArrayList<>();

    private int currentStep = 1;
    private WordleDictionary dictionary;
    private String targetWord;

    public WordleGame(WordleDictionary dictionary) {
        this.dictionary = dictionary;
        targetWord = dictionary.getWord(random.nextInt(dictionary.getWordsListSize()));
    }

    public int getMaxSteps() {
        return MAX_STEPS;
    }

    public int getCurrentStep() {
        return currentStep;
    }

    public String getTargetWord() {
        return targetWord;
    }

    public boolean checkAnswer(String answer) {
        if (answer.length() != targetWord.length()) {
            throw new WordNotFoundInDictionaryException("Длина слова не соответствует 5. Попытка не защитана");
        } else if (!dictionary.dictionaryContainsWord(answer)) {
            throw new WordNotFoundInDictionaryException("Слова нет в словаре. Попытка не защитана");
        } else {
            currentStep++;
            answersStory.add(answer);
            return answer.equals(targetWord);
        }
    }

    public String searchSameLetters(String answer) {
        StringBuilder sb = new StringBuilder();
        int index = 0; // индекс для поиска букв
        while (index < answer.length()) {
            String letter = answer.substring(index, index + 1);
            if (answer.charAt(index) == targetWord.charAt(index)) {
                sb.append("+");
                if (!sameLetters.contains(letter)) {
                    sameLetters.add(letter);
                }
            } else if (targetWord.contains(letter)) {
                sb.append("^");
                if (!containLetters.contains(letter)) {
                    containLetters.add(letter);
                }
            } else {
                sb.append("-");
                if (!wrongLetters.contains(letter)) {
                    wrongLetters.add(letter);
                }
            }
            index++;
        }
        return sb.toString();
    }

    public String getTipWord() {
        if (answersStory.isEmpty()) {
            return dictionary.getWord(random.nextInt(dictionary.getWordsListSize()));
        }
        List<String> words = new ArrayList<>(dictionary.getWordsList());
        for (String oldAnswer: answersStory) {
            words.remove(oldAnswer);
        }
        List<String> updateWords = new ArrayList<>(words);
        for (String letter: sameLetters) {
            for (String word : words) {
                if (word.indexOf(letter) != targetWord.indexOf(letter)) {
                    updateWords.remove(word);
                }
            }
        }
        for (String letter: containLetters) {
            for (String word : words) {
                if (!word.contains(letter)) {
                    updateWords.remove(word);
                }
            }
        }
        for (String letter: wrongLetters) {
            for (String word : words) {
                if (word.contains(letter)) {
                    updateWords.remove(word);
                }
            }
        }
        return updateWords.get(random.nextInt(updateWords.size()));
    }
}