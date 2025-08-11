package ru.buklov.spring;

public class ClassicalMusic implements Music {
    @Override
    public void getSong() {
        System.out.println("Playing classical music");
    }
}
