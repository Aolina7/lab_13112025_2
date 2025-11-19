package service;

import model.User;

/**
 * Описываем основной сценарий развития программы
 * В зависимости от роли
 */
public class Program {
    public void doProgram(User user) {
        if (user.getRole() == "ADMIN") {
            System.out.println("Добро пожаловать, администратор!");
        } else {
            System.out.println("Добро пожаловать, пользователь!");
        }
        // если роль "ADMIN" - показываем "Добро пожаловать, администратор!"
        // если роль "USER" - показываем "Добро пожаловать, пользователь!"

    }
}
