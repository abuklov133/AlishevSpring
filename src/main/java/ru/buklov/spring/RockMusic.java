package ru.buklov.spring;

public class RockMusic implements Music{
    @Override
    public void getSong() {
        System.out.println("Playing rock music");
    }
}
