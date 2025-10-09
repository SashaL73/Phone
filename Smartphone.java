package ru.practicum.yandex.practic.phone;

public class Smartphone extends MobilePhone {

    public Smartphone(String number) {
        super(number);
    }

    void makeCall(String targetNumber, String appName) {
        System.out.println("Позвоним через приложение " + appName + " по номеру " + targetNumber);
        super.makeCall(targetNumber);
    }

    // объявите метод sendEmail()

    void sendEmail(String messageText, String email) {
        System.out.println("Напишем другу сообщение " + messageText + " по email " + email);
    }

}