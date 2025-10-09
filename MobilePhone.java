package ru.practicum.yandex.practic.phone;

public class MobilePhone extends Phone{

    public MobilePhone(String number) {
        super(number);
    }

    //объявите метод sendSms()
    public void sendSms(String targetNumber, String messageText) {
        System.out.println("Отправляем сообщение " + messageText + " по номеру " + targetNumber);
    }


}

