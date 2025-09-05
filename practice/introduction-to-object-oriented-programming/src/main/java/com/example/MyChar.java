package com.example;

public class MyChar {
    private char ch;
    private char[] vowels = { 'a', 'i', 'e', 'o', 'u', 'A', 'I', 'E', 'O', 'U' };

    MyChar(char ch) {
        this.ch = ch;
    }

    public boolean isVowel() {
        for (char vowel : vowels) {
            if (ch == vowel) {
                return true;
            }
        }
        return false;
    }

    public boolean isNumber() {
        if ('0' <= ch && ch <= '9') {
            return true;
        }
        return false;
    }

    public boolean isConsonant() {
        return (isAlphabet() && !isVowel());
    }

    public boolean isAlphabet() {
        if (('A' <= ch && ch <= 'Z') || ('a' <= ch && ch <= 'z')) {
            return true;
        }
        return false;
    }

    public static void printLowerCaseAlphabets() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.printf("%c ", c);
        }
        System.out.println();
    }
}
