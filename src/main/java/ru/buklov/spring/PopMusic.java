package ru.buklov.spring;

public class PopMusic implements Music{
    @Override
    public void getSong() {
        System.out.println("Playing pop music");
    }
}
