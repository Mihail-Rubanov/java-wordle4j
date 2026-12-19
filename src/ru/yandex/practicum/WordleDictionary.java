package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.List;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {
    private List<String> words = new ArrayList<>();

    public WordleDictionary() {

    }

    public void setWord(String word) {
        if (word.trim().length() == 5) {
            word = word.toLowerCase().trim();
            if (word.contains("ё")) {
                word = word.replace("ё", "е");
            }
            words.add(word);
        }
    }

    public String getWord(int index) {
        return words.get(index);
    }

    public int getWordsListSize() {
        return words.size();
    }

    public List<String> getWordsList() {
        return words;
    }

    public void clearWordsWithLetter(String letter) {
        List<String> newWords = new ArrayList<>(words);
        for (String word: words) {
            if (word.contains(letter)) {
                newWords.remove(word);
            }
        }
        words = newWords;
    }

    public boolean dictionaryContainsWord(String answer) {
        return words.contains(answer);
    }
}
