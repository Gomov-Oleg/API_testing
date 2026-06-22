package model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// Класс создания заказа
@Data
@NoArgsConstructor
public class OrderCreate {

    private String firstName = "Вася";
    private String lastName = "Иванов";
    private String address = "г. Москва, ул. Ленина, д. 25, кв. 81";
    private int metroStation = 4;
    private String phone = "+7 999 000 01 01";
    private int rentTime = 5;
    private String deliveryDate = "2026-02-28";
    private String comment = "Позвоните, пожалуйста, за 15 минут до приезда";
    private List<String> color;

    // Конструктор с параметром цвет самоката
    public OrderCreate(List<String> color) {
        this.color = color;
    }
}
