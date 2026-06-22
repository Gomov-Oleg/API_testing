package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Класс уже созданного курьера с полями: логин и пароль
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourierLogin {

    private String login;
    private String password;
}
