package ru.buklov.spring;

public class JazzMusic implements Music{
    @Override
    public void getSong() {
        System.out.println("Playing jazz music");
    }
}
