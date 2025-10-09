package ru.practicum.yandex.practic.phone;

public abstract class Phone {
    private final String number;

    public Phone(String number) {
        this.number = number;
    }

    public void  makeCall(String targetNumber) {
        System.out.println("Звоним с номера " + number);
        System.out.println("Набираем номер " + targetNumber + " и звоним по сотовой связи");
        System.out.println("Привет!");
    }

    public String getPhone() {
        return number;
    }
}
