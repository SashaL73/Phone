package ru.practicum.yandex.practic.phone;

public class Smartphone extends MobilePhone {
    String email;
    String appName;

    public Smartphone(String number) {
        super(number);
        this.appName = "appName";
        this.email = "email";
    }

    // объявите метод sendEmail()
    public void sendEmail(String email, String messageText) {
        System.out.println("Напишем другу сообщение " + messageText + " по email " + email);
    }


    public void makeCall(String targetNumber){
        System.out.println("Звоним с номера " + getPhone());
        System.out.println("Набираем номер " + targetNumber + " и звоним по сотовой связи");
        System.out.println("Привет!");
        System.out.println("Позвоним через приложение" + appName + " по номеру " + targetNumber);
        sendEmail(email,messageText);
    }


}
