package ru.practicum.yandex.practic.phone;

public class MobilePhone extends Phone{
    String messageText;

    public MobilePhone(String number) {
        super(number);
        this.messageText = "messageText";
    }

    //объявите метод sendSms()
    public void sendSms(String targetNumber, String messageText) {
        System.out.println("Отправляем сообщение " + messageText + " по номеру " + targetNumber);
    }
    @Override
    public void makeCall(String targetNumber){
        System.out.println("Звоним с номера " + getPhone());
        System.out.println("Набираем номер " + targetNumber + " и звоним по сотовой связи");
        System.out.println("Привет!");
        sendSms(targetNumber,messageText);

    }



}

